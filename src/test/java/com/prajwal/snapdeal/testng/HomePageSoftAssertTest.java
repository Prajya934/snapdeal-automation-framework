
package com.prajwal.snapdeal.testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.asserts.SoftAssert;

public class HomePageSoftAssertTest {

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

    @Test
    public void verifyHomePageDetails() {

        System.out.println("Executing Homepage Details Test");

        // Wait for homepage
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-box-input")));

        // Create SoftAssert object
        SoftAssert soft = new SoftAssert();

        // Retrieve actual values
        String actualTitle = driver.getTitle();

        String actualURL = driver.getCurrentUrl();

        String expectedTitle = "Online shopping for Men, Women & Kids Fashion, Home Decor, lifestyle & More";

        // Validate title
        soft.assertEquals(actualTitle, expectedTitle, "Homepage title mismatch");

        System.out.println("Title validation executed");

        // Validate URL
        soft.assertEquals(actualURL, "https://www.snapdeal.com/", "Homepage URL mismatch");

        System.out.println("URL validation executed");

        // Display all assertion results
        soft.assertAll();

        System.out.println("Homepage Details Test: PASSED");
    }

    @Test
    public void verifySearchBox() {

        System.out.println("Executing Search Box Test");

        // Locate search box
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-box-input")));

        // Hard Assertion
        Assert.assertTrue(searchBox.isDisplayed(), "Search box is not visible");

        // Soft Assertions
        SoftAssert soft = new SoftAssert();

        soft.assertTrue(searchBox.isEnabled(), "Search box is disabled");

        System.out.println("Search box availability checked");

        searchBox.sendKeys("Laptop");

        // Verify entered text
        String actualText = searchBox.getAttribute("value");

        soft.assertEquals(actualText, "Laptop", "Search input value mismatch");

        System.out.println("Entered Text: " + actualText);

        soft.assertAll();

        System.out.println("Search Box Test: PASSED");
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
