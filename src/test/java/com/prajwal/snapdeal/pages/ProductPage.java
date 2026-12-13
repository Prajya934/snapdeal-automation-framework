
package com.prajwal.snapdeal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By addToCartButton = By.id("add-cart-button-id");

    private By viewCartButton = By.xpath("//*[normalize-space(text())='VIEW CART' or normalize-space(text())='View Cart' or @value='VIEW CART']");

    // Constructor
    public ProductPage(WebDriver driver, WebDriverWait wait) {

        this.driver = driver;
        this.wait = wait;
    }

    public void waitForProductPage() {

        wait.until(ExpectedConditions.urlContains("/product/"));
    }

    public String getProductTitle() {

        return driver.getTitle();
    }

    public String getProductURL() {

        return driver.getCurrentUrl();
    }

    public boolean isAddToCartDisplayed() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartButton)).isDisplayed();
    }

    public boolean isAddToCartEnabled() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartButton)).isEnabled();
    }

    public void addToCart() {

        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();

        System.out.println("Add to Cart button clicked");
    }

    public boolean isProductAddedToCart() {

        return wait.until(d -> {

            String text = d.findElement(By.tagName("body")).getText().toLowerCase();

            return text.contains("added to your cart") || text.contains("added to cart");
        });
    }

    public void openCart() {

        wait.until(ExpectedConditions.elementToBeClickable(viewCartButton)).click();

        System.out.println("VIEW CART clicked successfully");
    }
}
