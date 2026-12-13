
package com.prajwal.snapdeal.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By loginIcon = By.xpath("//span[normalize-space()='Login']/parent::div/*[local-name()='svg']");

    private By loginButton = By.xpath("//button[normalize-space()='LOGIN']");

    private By loginInput = By.xpath("//input[contains(@placeholder,'Mobile') or contains(@placeholder,'Email') or contains(@placeholder,'mobile') or contains(@placeholder,'email')]");

    private By continueButton = By.xpath("//button[normalize-space()='CONTINUE' or normalize-space()='Continue']");

    // Constructor
    public LoginPage(WebDriver driver, WebDriverWait wait) {

        this.driver = driver;
        this.wait = wait;
    }

    // Open Login popup
    public void openLoginPopup() {

        Actions action = new Actions(driver);

        WebElement icon = wait.until(ExpectedConditions.visibilityOfElementLocated(loginIcon));

        action.moveToElement(icon).perform();

        System.out.println("Hovered over Login icon");

        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {

            shortWait.until(ExpectedConditions.elementToBeClickable(loginButton));

        } catch (TimeoutException e) {

            action.moveToElement(icon).click().perform();

            System.out.println("Clicked Login icon");
        }

        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

        System.out.println("Login button clicked successfully");

        wait.until(ExpectedConditions.visibilityOfElementLocated(loginInput));
    }

    // Verify login input visibility
    public boolean isLoginInputDisplayed() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginInput)).isDisplayed();
    }

    // Verify login input availability
    public boolean isLoginInputEnabled() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginInput)).isEnabled();
    }

    // Verify Continue button visibility
    public boolean isContinueButtonDisplayed() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(continueButton)).isDisplayed();
    }

    // Enter mobile number or email
    public void enterLoginDetails(String value) {

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(loginInput));

        input.clear();

        input.sendKeys(value);
    }

    // Retrieve entered value
    public String getLoginInputValue() {

        return driver.findElement(loginInput).getDomProperty("value");
    }

    // Retrieve iframe count
    public int getFrameCount() {

        return driver.findElements(By.tagName("iframe")).size();
    }
}
