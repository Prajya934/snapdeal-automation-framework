
package com.prajwal.snapdeal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CategoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By mensFashion = By.id("tab-category-0");

    private By shirts = By.xpath("//*[@id='tab-category-0']/div[2]/div[1]/div[1]/div[3]");

    private By products = By.className("product-tuple-listing");

    // Constructor
    public CategoryPage(WebDriver driver, WebDriverWait wait) {

        this.driver = driver;
        this.wait = wait;
    }

    // Check category visibility
    public boolean isMensFashionDisplayed() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(mensFashion)).isDisplayed();
    }

    // Hover over Men's Fashion
    public void hoverMensFashion() {

        Actions action = new Actions(driver);

        WebElement category = wait.until(ExpectedConditions.visibilityOfElementLocated(mensFashion));

        action.moveToElement(category).perform();

        System.out.println("Hovered over Men's Fashion");
    }

    // Verify Shirts subcategory
    public boolean isShirtsDisplayed() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(shirts)).isDisplayed();
    }

    // Click Shirts subcategory
    public void selectShirts() {

        hoverMensFashion();

        wait.until(ExpectedConditions.elementToBeClickable(shirts)).click();

        wait.until(ExpectedConditions.urlContains("men-apparel-shirts"));

        System.out.println("Shirts category opened successfully!");
    }

    // Retrieve category URL
    public String getCategoryURL() {

        return driver.getCurrentUrl();
    }

    // Retrieve category title
    public String getCategoryTitle() {

        return driver.getTitle();
    }

    // Retrieve category product count
    public int getProductCount() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(products));

        return driver.findElements(products).size();
    }
}
