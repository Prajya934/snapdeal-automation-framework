
package com.prajwal.snapdeal.tests;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPopupTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            // Open Snapdeal
            driver.manage().window().maximize();
            driver.get("https://www.snapdeal.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

            Actions action = new Actions(driver);

            Thread.sleep(5000);

            // Locate Login user icon
            By loginIcon = By.xpath("//span[normalize-space()='Login']/parent::div/*[local-name()='svg']");

            WebElement icon = wait.until(ExpectedConditions.visibilityOfElementLocated(loginIcon));

            // Hover over user icon
            action.moveToElement(icon).perform();

            System.out.println("Hovered over Login icon");

            // Locate Login button
            By loginButton = By.xpath("//button[normalize-space()='LOGIN']");

            try {

                shortWait.until(ExpectedConditions.elementToBeClickable(loginButton));

            } catch (TimeoutException e) {

                // Try clicking Login icon
                action.moveToElement(icon).click().perform();

                System.out.println("Clicked Login icon");
            }

            // Click LOGIN button
            wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

            System.out.println("Login button clicked successfully!");

            Thread.sleep(5000);

            // Count iframes
            int frames = driver.findElements(By.tagName("iframe")).size();

            System.out.println("Total Iframes Found: " + frames);

            // Locate login input
            By input = By.xpath("//input[contains(@placeholder,'Mobile') or contains(@placeholder,'Email') or contains(@placeholder,'mobile') or contains(@placeholder,'email')]");

            try {

                shortWait.until(ExpectedConditions.visibilityOfElementLocated(input));

                System.out.println("Login form found on main page");

            } catch (TimeoutException e) {

                if (frames == 1) {

                    Thread.sleep(5000);

                    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(0));

                    System.out.println("Switched to iframe");

                } else {

                    throw new Exception("Login form not found");
                }
            }

            // Verify input field
            WebElement inputField = wait.until(ExpectedConditions.visibilityOfElementLocated(input));

            // Verify Continue button
            WebElement continueButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='CONTINUE' or normalize-space()='Continue']")));

            if (inputField.isDisplayed() && inputField.isEnabled() && continueButton.isDisplayed()) {

                System.out.println("Login form verified successfully!");
                System.out.println("TEST PASSED");

            } else {

                System.out.println("TEST FAILED");
            }

            driver.switchTo().defaultContent();

        } catch (Exception e) {

            System.out.println("TEST FAILED: " + e.getMessage());

            // Capture failure screenshot
            try {

                File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

                File destination = new File("login-failure.png");

                Files.copy(source.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);

                System.out.println("Screenshot saved: " + destination.getAbsolutePath());

            } catch (Exception screenshotError) {

                System.out.println("Screenshot could not be saved");
            }

        } finally {

            System.out.println("Closing browser in 5 seconds...");

            try {
                Thread.sleep(5000);
            } finally {
                driver.quit();
            }

            System.out.println("Browser closed successfully!");
        }
    }
}
