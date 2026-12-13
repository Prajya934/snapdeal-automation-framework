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

public class ProductPriceTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();
            driver.get("https://www.snapdeal.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Search for Laptop
            wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys("Laptop", Keys.ENTER);

            System.out.println("Searching for: Laptop");
            System.out.println("----------------------------------------");

            // Locate all products using CSS Selector
            By productLocator = By.cssSelector("div.product-tuple-listing");

            wait.until(ExpectedConditions.visibilityOfElementLocated(productLocator));

            List<WebElement> products = driver.findElements(productLocator);

            int count = 0;
            int validPrices = 0;
            int invalidPrices = 0;

            // Retrieve product names and prices
            for (WebElement product : products) {

                if (!product.isDisplayed()) {
                    continue;
                }

                String productName = product.findElement(By.xpath(".//img[contains(@class,'product-image')]")).getDomAttribute("title");

                WebElement priceElement = product.findElement(By.cssSelector("span.product-price"));

                String priceText = priceElement.getText();

                String priceValue = priceElement.getDomAttribute("data-price");

                double price = Double.parseDouble(priceValue);

                count++;

                System.out.println("Product " + count + ": " + productName);
                System.out.println("Price: " + priceText);

                // Validate product price
                if (price > 0 && priceElement.isDisplayed()) {

                    validPrices++;
                    System.out.println("Price Status: VALID");

                } else {

                    invalidPrices++;
                    System.out.println("Price Status: INVALID");
                }

                System.out.println("----------------------------------------");
            }

            // Final test summary
            System.out.println("Total Products: " + count);
            System.out.println("Valid Prices: " + validPrices);
            System.out.println("Invalid Prices: " + invalidPrices);

            if (count > 0 && invalidPrices == 0) {

                System.out.println("TEST PASSED");

            } else {

                System.out.println("TEST FAILED");
            }

        } catch (Exception e) {

            System.out.println("TEST FAILED");
            System.out.println("Reason: " + e.getMessage());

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
