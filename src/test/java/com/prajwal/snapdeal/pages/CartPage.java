
package com.prajwal.snapdeal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.StaleElementReferenceException;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By cartModal = By.id("cartModal");

    private By cartItem = By.xpath("//*[@id='cartModal']//li[contains(@class,'cart-item')]");

    private By unitPrice = By.xpath("//li[contains(@class,'cart-item')]//div[contains(@class,'unit-price-block')]");

    private By quantity = By.xpath("//li[contains(@class,'cart-item')]//div[contains(@class,'styledSelect') and contains(@class,'item-quantity')]");

    private By subtotal = By.xpath("//li[contains(@class,'cart-item')]//div[contains(@class,'cart-collapsed')]");

    private By pincode = By.xpath("//*[@id='cartModal']//input[@id='pincode-value']");

    private By checkPincode = By.xpath("//*[@id='cartModal']//a[@id='send-pincode']");

    private By delivery = By.xpath("//*[@id='cartModal']//*[contains(@class,'delivery-container')]");

    private By removeProduct = By.xpath("//*[@id='cartModal']//span[contains(@class,'remove-item-shortlist')]");

    // Constructor
    public CartPage(WebDriver driver, WebDriverWait wait) {

        this.driver = driver;
        this.wait = wait;
    }

    // Wait for shopping cart
    public void waitForCart() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem));
    }

    // Check product visibility
    public boolean isProductDisplayed() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem)).isDisplayed();
    }

    // Retrieve cart product count
    public int getCartProductCount() {

        return driver.findElements(cartItem).size();
    }

    // Convert price text into decimal value
    private double convertPrice(String price) {

        return Double.parseDouble(price.replace("Rs.", "").replace("₹", "").replace(",", "").trim());
    }

    // Retrieve unit price
    public double getUnitPrice() {

        String price = wait.until(ExpectedConditions.visibilityOfElementLocated(unitPrice)).getText();

        return convertPrice(price);
    }

    // Change product quantity
    public void changeQuantity(int number) {

        wait.until(ExpectedConditions.elementToBeClickable(quantity)).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'cart-dropdown')]//li[@rel='" + number + "']"))).click();

        wait.until(d -> d.findElement(quantity).getText().trim().equals(String.valueOf(number)));

        System.out.println("Quantity changed to: " + number);
    }

    // Retrieve selected quantity
    public int getQuantity() {

        String value = wait.until(ExpectedConditions.visibilityOfElementLocated(quantity)).getText();

        return Integer.parseInt(value.trim());
    }

    // Retrieve actual subtotal
    public double getSubtotal() {

        String price = wait.until(ExpectedConditions.visibilityOfElementLocated(subtotal)).getText();

        return convertPrice(price);
    }

    // Wait for subtotal to update
    public void waitForSubtotal(double expectedTotal) {

        wait.until(d -> {

            try {

                return Math.abs(expectedTotal - getSubtotal()) < 0.005;

            } catch (NumberFormatException e) {

                return false;
            }
        });
    }

    // Enter delivery pincode

public void enterPincode(String pin) {

    By pincodeLocator = By.xpath("//*[@id='cartModal']//input[@id='pincode-value']");

    wait.until(d -> {

        try {

            WebElement input = d.findElement(pincodeLocator);

            if (!input.isDisplayed() || !input.isEnabled()) {

                return false;
            }

            input.clear();

            input.sendKeys(pin);

            return pin.equals(d.findElement(pincodeLocator).getDomProperty("value"));

        } catch (StaleElementReferenceException e) {

            System.out.println("Pincode element refreshed. Locating again...");

            return false;
        }
    });

    System.out.println("Entered Pincode: " + pin);
}


    // Check delivery availability
    public void checkDelivery() {

        wait.until(ExpectedConditions.elementToBeClickable(checkPincode)).click();
    }

    // Retrieve delivery information
    public String getDeliveryInformation() {

        wait.until(ExpectedConditions.textToBePresentInElementLocated(delivery, "Delivery By"));

        return driver.findElement(delivery).getText();
    }

    // Remove product from cart
    public void removeProductFromCart() {

        wait.until(ExpectedConditions.elementToBeClickable(removeProduct)).click();

        System.out.println("Product removal requested");
    }

    // Verify empty cart
    public boolean isCartEmpty() {

        return wait.until(ExpectedConditions.textToBePresentInElementLocated(cartModal, "Shopping Cart is empty!"));
    }
}
