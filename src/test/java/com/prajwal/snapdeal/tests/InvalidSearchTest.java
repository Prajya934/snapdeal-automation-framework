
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

public class InvalidSearchTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            // Open Snapdeal
            driver.manage().window().maximize();
            driver.get("https://www.snapdeal.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Invalid search keyword
            String keyword = "xyzabc987654321";

            wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys(keyword, Keys.ENTER);

            System.out.println("Searching for: " + keyword);

            // Wait for search navigation
            wait.until(ExpectedConditions.urlContains(keyword));

            // Product and no-result locators
            By productLocator = By.className("product-tuple-listing");
            By noResults = By.xpath("//*[contains(text(),'No results') or contains(text(),'No products found') or contains(text(),'got 0 results')]");

            // Wait for either search outcome
            wait.until(ExpectedConditions.or(ExpectedConditions.visibilityOfElementLocated(productLocator), ExpectedConditions.visibilityOfElementLocated(noResults)));

            // Find products
            List<WebElement> products = driver.findElements(productLocator);

            int count = 0;

            for (WebElement product : products) {
                if (product.isDisplayed()) {
                    count++;
                }
            }

            System.out.println("Loaded Products: " + count);

            // Check no-results message
            boolean noMatch = false;

            for (WebElement message : driver.findElements(noResults)) {
                if (message.isDisplayed()) {
                    noMatch = true;
                    System.out.println(message.getText());
                    break;
                }
            }

            // Validate search results
            if (noMatch) {

                System.out.println("No matching products found");
                System.out.println("TEST PASSED");

            } else {

                System.out.println("Expected: No matching products");
                System.out.println("Actual: " + count + " products displayed without a no-match message");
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
