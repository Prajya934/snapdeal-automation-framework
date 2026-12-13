
package com.prajwal.snapdeal.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartTotalPriceTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            // Open Snapdeal
            driver.manage().window().maximize();
            driver.get("https://www.snapdeal.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Search Laptop
            wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys("Laptop", Keys.ENTER);

            // Store parent window
            String parentWindow = driver.getWindowHandle();

            // Locate first product
            By product = By.xpath("(//div[contains(@class,'product-tuple-listing')]//a[@target='_blank'])[1]");

            wait.until(ExpectedConditions.elementToBeClickable(product));

            Thread.sleep(5000);

            driver.findElement(product).click();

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

            // Add product to cart
            wait.until(ExpectedConditions.elementToBeClickable(By.id("add-cart-button-id"))).click();

            wait.until(ExpectedConditions.textToBe(By.className("cartQuantity"), "1"));

            Thread.sleep(5000);

            // Dynamic quantity dropdown locator
            By quantityBox = By.xpath("//li[contains(@class,'cart-item')]//div[contains(@class,'styledSelect') and contains(@class,'item-quantity')]");

            // Open cart if required
            if (driver.findElements(quantityBox).isEmpty() || !driver.findElement(quantityBox).isDisplayed()) {
                wait.until(ExpectedConditions.elementToBeClickable(By.className("cartInner"))).click();
            }

            wait.until(ExpectedConditions.textToBe(quantityBox, "1"));

            // Get unit price
            By unitPriceLocator = By.xpath("//li[contains(@class,'cart-item')]//div[contains(@class,'unit-price-block')]");

            String priceText = wait.until(ExpectedConditions.visibilityOfElementLocated(unitPriceLocator)).getText();

            double unitPrice = Double.parseDouble(priceText.replace("Rs.", "").replace(",", "").trim());

            System.out.println("Unit Price: Rs. " + unitPrice);

            // Get initial subtotal
            By subtotalLocator = By.xpath("//li[contains(@class,'cart-item')]//div[contains(@class,'cart-collapsed')]");

            String oldSubtotal = wait.until(ExpectedConditions.visibilityOfElementLocated(subtotalLocator)).getText();

            // Open quantity dropdown
            wait.until(ExpectedConditions.elementToBeClickable(quantityBox)).click();

            // Select quantity 2
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'cart-dropdown')]//li[@rel='2']"))).click();

            // Verify updated quantity
            wait.until(ExpectedConditions.textToBe(quantityBox, "2"));

            // Wait for updated subtotal
            wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(subtotalLocator, oldSubtotal)));

            Thread.sleep(5000);

            // Retrieve quantity
            int quantity = Integer.parseInt(wait.until(ExpectedConditions.visibilityOfElementLocated(quantityBox)).getText());

            // Calculate expected total
            double expectedTotal = unitPrice * quantity;

            // Retrieve actual total
            String totalText = wait.until(ExpectedConditions.visibilityOfElementLocated(subtotalLocator)).getText();

            double actualTotal = Double.parseDouble(totalText.replace("Rs.", "").replace(",", "").trim());

            System.out.println("Quantity: " + quantity);
            System.out.println("Expected Total: Rs. " + expectedTotal);
            System.out.println("Actual Total: Rs. " + actualTotal);

            // Validate total price
            if (Math.abs(expectedTotal - actualTotal) < 0.005) {

                System.out.println("Cart total calculated correctly!");
                System.out.println("TEST PASSED");

            } else {

                System.out.println("Incorrect cart total!");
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
