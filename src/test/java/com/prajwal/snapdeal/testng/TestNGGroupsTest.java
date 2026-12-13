
package com.prajwal.snapdeal.testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;

public class TestNGGroupsTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.snapdeal.com/");

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        System.out.println("Browser launched successfully!");
    }

    @Test(priority = 1, groups = {"smoke", "regression"})
    public void verifyHomePage() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-box-input")));

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.snapdeal.com/", "Homepage URL mismatch");

        System.out.println("Homepage Test: PASSED");
    }

    @Test(priority = 2, groups = {"smoke", "sanity", "regression"})
    public void verifyProductSearch() {

        wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys("Laptop", Keys.ENTER);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-tuple-listing")));

        Assert.assertTrue(driver.getCurrentUrl().contains("search"), "Search page not opened");

        System.out.println("Product Search Test: PASSED");
    }

    @Test(priority = 3, groups = {"sanity", "regression"})
    public void verifyProductResults() {

        wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys("Laptop", Keys.ENTER);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-tuple-listing")));

        int products = driver.findElements(By.className("product-tuple-listing")).size();

        System.out.println("Products Found: " + products);

        Assert.assertTrue(products > 0, "No products found");

        System.out.println("Product Results Test: PASSED");
    }

    @Test(priority = 4, groups = {"regression"})
    public void verifyProductPrice() {

        wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys("Laptop", Keys.ENTER);

        WebElement price = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-price")));

        String productPrice = price.getText();

        System.out.println("Product Price: " + productPrice);

        Assert.assertFalse(productPrice.isEmpty(), "Product price is missing");

        System.out.println("Product Price Test: PASSED");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() throws InterruptedException {

        if (driver != null) {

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
