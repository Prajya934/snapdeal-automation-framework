
package com.prajwal.snapdeal.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By searchBox = By.id("search-box-input");

    // Constructor
    public HomePage(WebDriver driver, WebDriverWait wait) {

        this.driver = driver;
        this.wait = wait;
    }

    // Wait for homepage
    public void waitForHomePage() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
    }

    // Retrieve homepage title
    public String getHomePageTitle() {

        return driver.getTitle();
    }

    // Retrieve homepage URL
    public String getHomePageURL() {

        return driver.getCurrentUrl();
    }

    // Verify search box visibility
    public boolean isSearchBoxDisplayed() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox)).isDisplayed();
    }

    // Verify search box availability
    public boolean isSearchBoxEnabled() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox)).isEnabled();
    }

    // Enter product name
    public void enterProductName(String productName) {

        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(searchBox));

        search.clear();

        search.sendKeys(productName);
    }

    // Retrieve entered search text
    public String getSearchBoxValue() {

        return driver.findElement(searchBox).getDomProperty("value");
    }

    // Search product
    public void searchProduct(String productName) {

        enterProductName(productName);

        driver.findElement(searchBox).sendKeys(Keys.ENTER);
    }

    // Verify homepage is retained after search
    public boolean isHomePageRetained(String originalURL) {

        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {

            shortWait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(originalURL)));

            return false;

        } catch (TimeoutException e) {

            return driver.getCurrentUrl().equals(originalURL) && isSearchBoxDisplayed();
        }
    }
}
