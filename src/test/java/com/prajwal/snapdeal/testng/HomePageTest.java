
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

public class HomePageTest {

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
    public void verifyHomePage() {

        // Wait for homepage
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-box-input")));

        // Retrieve actual title and URL
        String actualTitle = driver.getTitle();

        String actualURL = driver.getCurrentUrl();

        String expectedTitle = "Online shopping for Men, Women & Kids Fashion, Home Decor, lifestyle & More";

        System.out.println("Actual Title: " + actualTitle);
        System.out.println("Expected Title: " + expectedTitle);

        // Verify title
        Assert.assertEquals(actualTitle, expectedTitle, "Homepage title mismatch");

        System.out.println("Title Validation: PASSED");

        // Verify URL
        Assert.assertEquals(actualURL, "https://www.snapdeal.com/", "Homepage URL mismatch");

        System.out.println("URL Validation: PASSED");

        // Verify search box visibility
        Assert.assertTrue(searchBox.isDisplayed(), "Search box is not visible");

        System.out.println("Search Box Visibility: PASSED");

        // Verify search box is enabled
        Assert.assertTrue(searchBox.isEnabled(), "Search box is disabled");

        System.out.println("Search Box Availability: PASSED");

        System.out.println("Homepage verification successful!");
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
