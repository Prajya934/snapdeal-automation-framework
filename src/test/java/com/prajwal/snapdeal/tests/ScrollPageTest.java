
package com.prajwal.snapdeal.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ScrollPageTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            // Open Snapdeal
            driver.manage().window().maximize();
            driver.get("https://www.snapdeal.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Search Laptop
            wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys("Laptop", Keys.ENTER);

            // Wait for products
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-tuple-listing")));

            // Initial product count
            int before = driver.findElements(By.className("product-tuple-listing")).size();

            System.out.println("Initial Products: " + before);

            // JavaScript Executor
            JavascriptExecutor js = (JavascriptExecutor) driver;

            Thread.sleep(5000);

            // Scroll down
            js.executeScript("window.scrollBy(0,500)");

            System.out.println("Scrolled down successfully");

            Thread.sleep(5000);

            // Scroll to bottom
            js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

            System.out.println("Scrolled to bottom");

            // Wait for additional products
            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.className("product-tuple-listing"), before));

            // Updated product count
            int after = driver.findElements(By.className("product-tuple-listing")).size();

            System.out.println("Products After Scrolling: " + after);
            System.out.println("New Products Loaded: " + (after - before));

            Thread.sleep(5000);

            // Scroll back to top
            js.executeScript("window.scrollTo(0,0)");

            System.out.println("Scrolled back to top");

            // Validate dynamic product loading
            if (after > before) {

                System.out.println("Dynamic product loading successful!");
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
