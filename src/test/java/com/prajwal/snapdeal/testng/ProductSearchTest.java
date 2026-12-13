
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

public class ProductSearchTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.snapdeal.com/");

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        System.out.println("Browser launched successfully!");
    }

    @Test(priority = 1, description = "Verify Snapdeal homepage")
    public void verifyHomePage() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-box-input")));

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.snapdeal.com/", "Homepage URL mismatch");

        System.out.println("TC_001: Homepage Verification - PASSED");
    }

    @Test(priority = 2, description = "Verify product search functionality")
    public void verifyProductSearch() {

        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input")));

        searchBox.sendKeys("Laptop", Keys.ENTER);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-tuple-listing")));

        Assert.assertTrue(driver.getCurrentUrl().contains("search"), "Search page not opened");

        System.out.println("TC_002: Product Search - PASSED");
    }

    @Test(priority = 3, dependsOnMethods = "verifyProductSearch")
    public void verifyProductResults() {

        wait.until(ExpectedConditions.elementToBeClickable(By.id("search-box-input"))).sendKeys("Laptop", Keys.ENTER);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-tuple-listing")));

        int products = driver.findElements(By.className("product-tuple-listing")).size();

        System.out.println("Total Products Found: " + products);

        Assert.assertTrue(products > 0, "No products found");

        System.out.println("TC_003: Product Results - PASSED");
    }

    @Test(priority = 4, enabled = false)
    public void verifyDisabledTest() {

        System.out.println("This test will not execute");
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
