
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

public class ProductResultsTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();

            driver.get("https://www.snapdeal.com/");

            WebDriverWait wait = new WebDriverWait( driver, Duration.ofSeconds(20));

            // Search for Laptop
            wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys("Laptop", Keys.ENTER);

            System.out.println("Searching for: Laptop");

            // Wait for products to appear
            By productLocator = By.xpath("//div[contains(@class,'product-tuple-listing')]");
                    

            wait.until(ExpectedConditions .visibilityOfElementLocated(productLocator));

            // Store all loaded products
            List<WebElement> products =driver.findElements(productLocator);

            System.out.println("Loaded products: "+ products.size());

            // Print product names
            int count = 0;

            for (WebElement product : products) {

                if (!product.isDisplayed()) {
                    continue;
                }

                WebElement image = product.findElement(
                        By.xpath(".//img[contains(@class,'product-image')]"));

                String productName =
                        image.getDomAttribute("title");

                count++;

                System.out.println(count + ". " + productName);
            }

            // Validate product results
            if (count > 0) {

                System.out.println("TEST PASSED");
                System.out.println("Products displayed successfully!");

            } else {

                System.out.println("TEST FAILED");
                System.out.println("No products displayed!");

            }

        } catch (Exception e) {

            System.out.println("TEST FAILED");
            System.out.println(e.getMessage());

        } finally {

            System.out.println("Closing browser in 5 seconds...");

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            driver.quit();

            System.out.println("Browser closed successfully!");
        }
    }
}
