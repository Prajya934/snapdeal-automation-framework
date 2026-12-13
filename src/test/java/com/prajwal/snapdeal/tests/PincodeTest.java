
package com.prajwal.snapdeal.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PincodeTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            // Open Snapdeal
            driver.manage().window().maximize();
            driver.get("https://www.snapdeal.com/");

            // Implicit Wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Search Laptop
            driver.findElement(By.id("search-box-input")).sendKeys("Laptop", Keys.ENTER);

            // Disable Implicit Wait
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);

            // Explicit Wait
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Store parent window
            String parentWindow = driver.getWindowHandle();

            By product = By.xpath("(//div[contains(@class,'product-tuple-listing')]//a[@target='_blank'])[1]");

            wait.until(ExpectedConditions.elementToBeClickable(product));

            Thread.sleep(5000);

            // Select product
            wait.until(ExpectedConditions.elementToBeClickable(product)).click();

            // Wait for product navigation
            wait.until(ExpectedConditions.or(ExpectedConditions.numberOfWindowsToBe(2), ExpectedConditions.urlContains("/product/")));

            Thread.sleep(5000);

            // Switch window if required
            if (!driver.getCurrentUrl().contains("/product/")) {

                for (String window : driver.getWindowHandles()) {

                    if (!window.equals(parentWindow)) {
                        driver.switchTo().window(window);
                        break;
                    }
                }
            }

            wait.until(ExpectedConditions.urlContains("/product/"));

            System.out.println("Product: " + driver.getTitle());

            Thread.sleep(5000);

            // Add product to cart
            wait.until(ExpectedConditions.elementToBeClickable(By.id("add-cart-button-id"))).click();

            wait.until(ExpectedConditions.textToBe(By.className("cartQuantity"), "1"));

            Thread.sleep(5000);

            // Pincode and Check button locators
            By pincode = By.xpath("//*[@id='cartModal']//input[@id='pincode-value']");
            By check = By.xpath("//*[@id='cartModal']//a[@id='send-pincode']");

            // Open cart if required
            if (driver.findElements(pincode).isEmpty() || !driver.findElement(pincode).isDisplayed()) {
                wait.until(ExpectedConditions.elementToBeClickable(By.className("cartInner"))).click();
            }

            wait.until(ExpectedConditions.visibilityOfElementLocated(pincode));

            // Negative Testing
            System.out.println("--------------------------------");
            System.out.println("Testing Invalid Pincode: 411");

            driver.findElement(pincode).clear();
            driver.findElement(pincode).sendKeys("411");

            Thread.sleep(5000);

            wait.until(ExpectedConditions.elementToBeClickable(check)).click();

            Thread.sleep(5000);

            // Verify red border
            String border = driver.findElement(pincode).getCssValue("border-top-color");

            System.out.println("Border Color: " + border);

            boolean negativePassed = border.contains("255, 0, 0");

            if (negativePassed) {
                System.out.println("Invalid pincode highlighted");
                System.out.println("Negative Test: PASSED");
            } else {
                System.out.println("Negative Test: FAILED");
            }

            Thread.sleep(5000);

            // Store previous delivery information
            String before = driver.findElement(By.className("delivery-container")).getText();

            // Positive Testing
            System.out.println("--------------------------------");
            System.out.println("Testing Pincode: 412412");

            driver.findElement(pincode).clear();
            driver.findElement(pincode).sendKeys("412412");

            Thread.sleep(5000);

            wait.until(ExpectedConditions.elementToBeClickable(check)).click();

            // Wait for delivery response to change
            wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(By.className("delivery-container"), before)));

            // Retrieve delivery information
            String delivery = driver.findElement(By.className("delivery-container")).getText();

            System.out.println("Delivery Information: " + delivery);

            boolean positivePassed = !delivery.isEmpty() && !delivery.equals(before);

            if (positivePassed) {
                System.out.println("Delivery response updated");
                System.out.println("Positive Test: PASSED");
            } else {
                System.out.println("Positive Test: FAILED");
            }

            // Final result
            System.out.println("--------------------------------");

            if (negativePassed && positivePassed) {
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
