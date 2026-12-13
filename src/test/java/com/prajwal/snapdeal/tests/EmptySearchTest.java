
package com.prajwal.snapdeal.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EmptySearchTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            // Open Snapdeal
            driver.manage().window().maximize();
            driver.get("https://www.snapdeal.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-box-input")));

            String homeURL = driver.getCurrentUrl();

            // Test 1 - Empty search
            System.out.println("Testing Empty Search");

            driver.findElement(By.id("search-box-input")).clear();
            driver.findElement(By.id("search-box-input")).sendKeys(Keys.ENTER);

            Thread.sleep(5000);

            boolean emptyPassed = driver.getCurrentUrl().equals(homeURL);

            if (emptyPassed) {
                System.out.println("Empty search prevented");
                System.out.println("Empty Search Test: PASSED");
            } else {
                System.out.println("Empty Search Test: FAILED");
            }

            System.out.println("--------------------------------");

            // Return to homepage
            driver.navigate().to(homeURL);

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-box-input")));

            Thread.sleep(5000);

            // Test 2 - Whitespace search
            System.out.println("Testing Whitespace Search");

            driver.findElement(By.id("search-box-input")).clear();
            driver.findElement(By.id("search-box-input")).sendKeys("   ", Keys.ENTER);

            Thread.sleep(5000);

            boolean spacePassed = driver.getCurrentUrl().equals(homeURL);

            if (spacePassed) {
                System.out.println("Whitespace search prevented");
                System.out.println("Whitespace Search Test: PASSED");
            } else {
                System.out.println("Whitespace Search Test: FAILED");
            }

            System.out.println("--------------------------------");

            // Final result
            if (emptyPassed && spacePassed) {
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
