
package com.prajwal.snapdeal.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CategoryNavigationTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            // Open Snapdeal
            driver.manage().window().maximize();
            driver.get("https://www.snapdeal.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Create Actions object
            Actions action = new Actions(driver);

            // Locate Men's Fashion
            WebElement mensFashion = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tab-category-0")));

            Thread.sleep(5000);

            // Hover over Men's Fashion
            action.moveToElement(mensFashion).perform();

            System.out.println("Hovered over Men's Fashion");

            // Locate Shirts
            WebElement shirts = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='tab-category-0']/div[2]/div[1]/div[1]/div[3]")));

            Thread.sleep(5000);

            String oldURL = driver.getCurrentUrl();

            // Click Shirts
            shirts.click();

            System.out.println("Shirts category clicked");

            // Wait for page navigation
            wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(oldURL)));

            Thread.sleep(5000);

            // Get page details
            String title = driver.getTitle();
            String url = driver.getCurrentUrl();

            System.out.println("Page Title: " + title);
            System.out.println("Page URL: " + url);

            // Verify category navigation
            if (title.toLowerCase().contains("shirts") || url.toLowerCase().contains("shirts")) {

                System.out.println("Category navigation successful!");
                System.out.println("TEST PASSED");

            } else {

                System.out.println("TEST FAILED");
            }

        } catch (Exception e) {

            System.out.println("TEST FAILED: " + e.getMessage());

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
