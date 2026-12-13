
package com.prajwal.snapdeal.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartQuantityTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            // Open Snapdeal
            driver.manage().window().maximize();
            driver.get("https://www.snapdeal.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Search Laptop
            wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys("Laptop", Keys.ENTER);

            // Store parent window
            String parentWindow = driver.getWindowHandle();

            // Wait for first product
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@class,'product-tuple-listing')]//a[@target='_blank'])[1]")));

            Thread.sleep(5000);

            // Select product
            driver.findElement(By.xpath("(//div[contains(@class,'product-tuple-listing')]//a[@target='_blank'])[1]")).click();

            // Wait for new window
            wait.until(ExpectedConditions.numberOfWindowsToBe(2));

            Thread.sleep(5000);

            // Switch to child window
            for (String window : driver.getWindowHandles()) {

                if (!window.equals(parentWindow)) {
                    driver.switchTo().window(window);
                    break;
                }
            }

            wait.until(ExpectedConditions.urlContains("/product/"));

            System.out.println("Product: " + driver.getTitle());

            Thread.sleep(5000);

            // Add product to cart
            wait.until(ExpectedConditions.elementToBeClickable(By.id("add-cart-button-id"))).click();

            wait.until(ExpectedConditions.textToBe(By.className("cartQuantity"), "1"));

            System.out.println("Product added to cart");

            Thread.sleep(5000);

            // Open cart if required
            if (driver.findElements(By.id("CS1")).isEmpty() || !driver.findElement(By.id("CS1")).isDisplayed()) {
                wait.until(ExpectedConditions.elementToBeClickable(By.className("cartInner"))).click();
            }

            // Get initial quantity
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("CS1")));

            System.out.println("Initial Quantity: " + driver.findElement(By.id("CS1")).getText());

            Thread.sleep(5000);

            // Open quantity dropdown
            driver.findElement(By.id("CS1")).click();

            // Select quantity 2
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'cart-dropdown')]//li[@rel='2']"))).click();

            // Verify updated quantity
            wait.until(ExpectedConditions.textToBe(By.id("CS1"), "2"));

            String quantity = driver.findElement(By.id("CS1")).getText();

            System.out.println("Updated Quantity: " + quantity);
            System.out.println("Quantity updated successfully!");
            System.out.println("TEST PASSED");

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
