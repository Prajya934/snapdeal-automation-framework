
package com.prajwal.snapdeal.tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductSearchTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            // Maximize browser
            driver.manage().window().maximize();

            // Open Snapdeal
            driver.get("https://www.snapdeal.com/");

            // Explicit Wait
            WebDriverWait wait = new WebDriverWait( driver, Duration.ofSeconds(15));
                   

            // Wait for search box
            wait.until(ExpectedConditions.elementToBeClickable( By.id("search-box-input")));

                   
            // Search product
            driver.findElement(By.id("search-box-input"))  .sendKeys("Laptop", Keys.ENTER);

                

            // Wait for search navigation
            wait.until(d -> d.getCurrentUrl().toLowerCase().contains("laptop"));

            // Print result
            System.out.println("TEST PASSED");
            System.out.println("Product search successful!");
            System.out.println("URL: " + driver.getCurrentUrl());

        } 
        catch (Exception e)
        {

            System.out.println("TEST FAILED");
            System.out.println("Reason: " + e.getMessage());
        }

            finally {

                // Wait for 5 seconds before closing
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                // Close browser
                driver.quit();

                System.out.println("Browser closed successfully!");
            }
    }
}