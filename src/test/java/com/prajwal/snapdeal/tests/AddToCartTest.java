
package com.prajwal.snapdeal.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddToCartTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            // Maximize window and open Snapdeal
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

            // Click first product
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

            // Read page text before adding product
            String before = driver.findElement(By.tagName("body")).getText().toLowerCase();

            // Click Add to Cart
            wait.until(ExpectedConditions.elementToBeClickable(By.id("add-cart-button-id"))).click();

            Thread.sleep(5000);

            // Retrieve page text after adding product
            String after = driver.findElement(By.tagName("body")).getText().toLowerCase();

            // Verify cart confirmation
            if ((after.contains("added to cart") && !before.contains("added to cart")) ||
                (after.contains("added to your cart") && !before.contains("added to your cart"))) {

                System.out.println("Product added to cart successfully!");
                System.out.println("TEST PASSED");

            } else {

                System.out.println("TEST FAILED: Cart confirmation not verified");
                System.out.println(after);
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
