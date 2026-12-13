
package com.prajwal.snapdeal.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PriceHighToLowTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();
            driver.get("https://www.snapdeal.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Search Laptop
            wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys("Laptop", Keys.ENTER);

            // Wait for products
            WebElement oldProduct = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-tuple-listing")));

            // Open sorting dropdown
            wait.until(ExpectedConditions.elementToBeClickable(By.className("sort-selected"))).click();

            // Select Price High To Low
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[@data-sorttype='phtl']"))).click();

            // Wait for updated results
            wait.until(ExpectedConditions.stalenessOf(oldProduct));

            // Verify selected sorting option
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//li[@data-sorttype='phtl' and contains(@class,'sort-active')]")));

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-price")));

            // Find all prices
            List<WebElement> prices = driver.findElements(By.className("product-price"));

            double previousPrice = Double.MAX_VALUE;
            boolean sorted = true;
            int count = 0;

            System.out.println("Sorting: Price High To Low");
            System.out.println("--------------------------------");

            for (WebElement element : prices) {

                if (!element.isDisplayed()) {
                    continue;
                }

                String text = element.getText();

                double price = Double.parseDouble(text.replace("Rs.", "").replace(",", "").trim());

                System.out.println("Rs. " + price);
                count++;

                if (price > previousPrice) {

                    System.out.println("Incorrect Order: " + previousPrice + " < " + price);
                    sorted = false;
                }

                previousPrice = price;
            }

            System.out.println("--------------------------------");
            System.out.println("Total Products Checked: " + count);

            if (sorted && count >= 2) {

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
