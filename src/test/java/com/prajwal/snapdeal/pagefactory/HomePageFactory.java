
package com.prajwal.snapdeal.pagefactory;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePageFactory {

    private WebDriver driver;
    private WebDriverWait wait;

    // Page Factory locator
    @FindBy(id = "search-box-input")
    private WebElement searchBox;

    // Constructor
    public HomePageFactory(WebDriver driver, WebDriverWait wait) {

        this.driver = driver;
        this.wait = wait;

        PageFactory.initElements(driver, this);
    }

    // Wait for homepage
    public void waitForHomePage() {

        wait.until(ExpectedConditions.visibilityOf(searchBox));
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

        return wait.until(ExpectedConditions.visibilityOf(searchBox)).isDisplayed();
    }

    // Verify search box availability
    public boolean isSearchBoxEnabled() {

        return wait.until(ExpectedConditions.visibilityOf(searchBox)).isEnabled();
    }

    // Enter product name
    public void enterProductName(String productName) {

        wait.until(ExpectedConditions.elementToBeClickable(searchBox));

        searchBox.clear();

        searchBox.sendKeys(productName);
    }

    // Retrieve entered text
    public String getSearchBoxValue() {

        return searchBox.getDomProperty("value");
    }

    // Search product
    public void searchProduct(String productName) {

        enterProductName(productName);

        searchBox.sendKeys(Keys.ENTER);
    }
}
