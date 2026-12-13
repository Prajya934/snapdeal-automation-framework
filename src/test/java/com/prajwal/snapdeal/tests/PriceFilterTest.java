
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

public class PriceFilterTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();
            driver.get("https://www.snapdeal.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Search product
            wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys("Laptop", Keys.ENTER);

            // Wait for products
            WebElement oldProduct = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-tuple-listing")));

            // Minimum price
            driver.findElement(By.name("fromVal")).clear();
            driver.findElement(By.name("fromVal")).sendKeys("300");

            // Maximum price
            driver.findElement(By.name("toVal")).clear();
            driver.findElement(By.name("toVal")).sendKeys("700");

            // Click GO button
            driver.findElement(By.className("price-go-arrow")).click();

            // Wait for updated results
            wait.until(ExpectedConditions.stalenessOf(oldProduct));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-price")));

            // Find all product prices
            List<WebElement> prices = driver.findElements(By.className("product-price"));

            System.out.println("Selected Range: Rs. 300 - Rs. 700");
            System.out.println("Total Products: " + prices.size());

            for (WebElement element : prices) {

                String text = element.getText();

                double price = Double.parseDouble(text.replace("Rs.", "").replace(",", "").trim());

                System.out.println("Product Price: Rs. " + price);

                if (price < 300 || price > 700) {
                    throw new Exception("Price outside selected range");
                }
            }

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
