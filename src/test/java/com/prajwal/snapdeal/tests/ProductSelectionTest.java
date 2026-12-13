
package com.prajwal.snapdeal.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductSelectionTest {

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

            // Click first product
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@class,'product-tuple-listing')]//a[@target='_blank'])[1]"))).click();

            // Wait for new window
            wait.until(ExpectedConditions.numberOfWindowsToBe(2));

            // Switch to child window
            for (String window : driver.getWindowHandles()) {

                if (!window.equals(parentWindow)) {
                    driver.switchTo().window(window);
                    break;
                }
            }

            // Wait for product page
            wait.until(ExpectedConditions.urlContains("/product/"));

            // Print product details
            System.out.println("Product Title: " + driver.getTitle());
            System.out.println("Product URL: " + driver.getCurrentUrl());

            System.out.println("TEST PASSED");
            System.out.println("Product opened successfully!");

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
