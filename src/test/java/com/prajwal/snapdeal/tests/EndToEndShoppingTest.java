
package com.prajwal.snapdeal.tests;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EndToEndShoppingTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();
            driver.get("https://www.snapdeal.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            System.out.println("END-TO-END SHOPPING TEST");
            System.out.println("--------------------------------");

            // Step 1: Open Snapdeal
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-box-input")));

            System.out.println("Step 1: Homepage opened - PASSED");

            // Step 2: Search Laptop
            wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys("Laptop", Keys.ENTER);

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-tuple-listing")));

            System.out.println("Step 2: Product search - PASSED");

            // Step 3: Verify product results
            int products = driver.findElements(By.className("product-tuple-listing")).size();

            System.out.println("Products Found: " + products);

            if (products == 0) {

                throw new Exception("No products found");
            }

            System.out.println("Step 3: Product results - PASSED");

            // Step 4: Select product
            String parentWindow = driver.getWindowHandle();

            WebElement product = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@class,'product-tuple-listing')]//a[@target='_blank'])[1]")));

            Thread.sleep(5000);

            product.click();

            wait.until(ExpectedConditions.or(ExpectedConditions.numberOfWindowsToBe(2), ExpectedConditions.urlContains("/product/")));

            Thread.sleep(5000);

            // Step 5: Window handling
            if (!driver.getCurrentUrl().contains("/product/")) {

                for (String window : driver.getWindowHandles()) {

                    if (!window.equals(parentWindow)) {

                        driver.switchTo().window(window);

                        break;
                    }
                }
            }

            wait.until(ExpectedConditions.urlContains("/product/"));

            System.out.println("Step 4: Product selected - PASSED");
            System.out.println("Step 5: Product page opened - PASSED");

            System.out.println("Product: " + driver.getTitle());

            // Step 6: Add product to cart
            wait.until(ExpectedConditions.elementToBeClickable(By.id("add-cart-button-id"))).click();

            System.out.println("Add to Cart button clicked");

            // Verify add-to-cart confirmation
            wait.until(d -> d.findElement(By.tagName("body")).getText().toLowerCase().contains("added to your cart"));

            System.out.println("Step 6: Product added to cart - PASSED");

            Thread.sleep(5000);

            // Step 7: Click VIEW CART
            By viewCart = By.xpath("//*[normalize-space(text())='VIEW CART' or normalize-space(text())='View Cart' or @value='VIEW CART']");

            wait.until(ExpectedConditions.elementToBeClickable(viewCart)).click();

            System.out.println("VIEW CART clicked successfully");

            // Verify cart item
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(@class,'cart-item')]")));

            System.out.println("Step 7: Shopping cart opened - PASSED");

            Thread.sleep(5000);

            // Retrieve unit price
            WebElement unitPriceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(@class,'cart-item')]//div[contains(@class,'unit-price-block')]")));

            String unitPriceText = unitPriceElement.getText();

            double unitPrice = Double.parseDouble(unitPriceText.replace("Rs.", "").replace("₹", "").replace(",", "").trim());

            System.out.println("Unit Price: Rs. " + unitPrice);

            // Step 8: Change quantity to 2
            By quantity = By.xpath("//li[contains(@class,'cart-item')]//div[contains(@class,'styledSelect') and contains(@class,'item-quantity')]");

            wait.until(ExpectedConditions.elementToBeClickable(quantity)).click();

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'cart-dropdown')]//li[@rel='2']"))).click();

            wait.until(d -> d.findElement(quantity).getText().trim().equals("2"));

            System.out.println("Step 8: Quantity updated to 2 - PASSED");

            // Step 9: Calculate expected total
            double expectedTotal = unitPrice * 2;

            By subtotal = By.xpath("//li[contains(@class,'cart-item')]//div[contains(@class,'cart-collapsed')]");

            wait.until(d -> {

                try {

                    String text = d.findElement(subtotal).getText();

                    double value = Double.parseDouble(text.replace("Rs.", "").replace("₹", "").replace(",", "").trim());

                    return Math.abs(expectedTotal - value) < 0.005;

                } catch (Exception e) {

                    return false;
                }
            });

            String totalText = driver.findElement(subtotal).getText();

            double actualTotal = Double.parseDouble(totalText.replace("Rs.", "").replace("₹", "").replace(",", "").trim());

            System.out.println("Expected Total: Rs. " + expectedTotal);
            System.out.println("Actual Total: Rs. " + actualTotal);

            if (Math.abs(expectedTotal - actualTotal) < 0.005) {

                System.out.println("Step 9: Total price validation - PASSED");

            } else {

                throw new Exception("Total price mismatch");
            }

            // Step 10: Delivery pincode validation
            WebElement pincode = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='cartModal']//input[@id='pincode-value']")));

            pincode.clear();
            pincode.sendKeys("412412");

            System.out.println("Testing Pincode: 412412");

            By delivery = By.xpath("//*[@id='cartModal']//*[contains(@class,'delivery-container')]");

            String previousDelivery = "";

            if (!driver.findElements(delivery).isEmpty()) {

                previousDelivery = driver.findElement(delivery).getText();
            }

            final String oldDelivery = previousDelivery;

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='cartModal']//a[@id='send-pincode']"))).click();

            wait.until(d -> {

                String text = d.findElement(delivery).getText();

                return !text.isEmpty() && !text.equals(oldDelivery) && text.contains("Delivery By");
            });

            System.out.println("Delivery Information: " + driver.findElement(delivery).getText());

            System.out.println("Step 10: Delivery pincode validation - PASSED");

            Thread.sleep(5000);

            // Step 11: Remove product from cart
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='cartModal']//span[contains(@class,'remove-item-shortlist')]"))).click();

            // Step 12: Verify empty cart
            wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("cartModal"), "Shopping Cart is empty!"));

            System.out.println("Step 11: Product removal - PASSED");
            System.out.println("Step 12: Empty cart validation - PASSED");

            System.out.println("--------------------------------");
            System.out.println("END-TO-END SHOPPING TEST PASSED");
            System.out.println("--------------------------------");

        } catch (Exception e) {

            System.out.println("--------------------------------");
            System.out.println("END-TO-END SHOPPING TEST FAILED");
            System.out.println("Reason: " + e.getMessage());
            System.out.println("Current URL: " + driver.getCurrentUrl());

            // Capture failure screenshot
            try {

                File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

                File destination = new File("end-to-end-failure.png");

                Files.copy(source.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);

                System.out.println("Screenshot saved: " + destination.getAbsolutePath());

            } catch (Exception screenshotError) {

                System.out.println("Screenshot could not be saved");
            }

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
