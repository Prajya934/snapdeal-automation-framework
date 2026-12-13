
package com.prajwal.snapdeal.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RemoveFromCartTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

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

            // Select first product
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

            // Locate Remove button
            By removeButton = By.xpath("//*[@id='cartModal']//span[contains(@class,'remove-item-shortlist')]");

            // Open cart if required
            if (driver.findElements(removeButton).isEmpty() || !driver.findElement(removeButton).isDisplayed()) {
                wait.until(ExpectedConditions.elementToBeClickable(By.className("cartInner"))).click();
            }

            Thread.sleep(5000);

            // Remove product
            wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();

            // Verify empty cart message
            wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("cartModal"), "Shopping Cart is empty!"));

            System.out.println("Product removed successfully!");
            System.out.println("Shopping Cart is empty!");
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
