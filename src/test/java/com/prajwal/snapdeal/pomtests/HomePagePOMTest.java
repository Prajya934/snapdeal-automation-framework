
package com.prajwal.snapdeal.pomtests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;

public class HomePagePOMTest extends BaseTest {

    HomePage homePage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePage(driver, wait);

        homePage.waitForHomePage();

        System.out.println("HomePage object initialized");
    }

    @Test(priority = 1, groups = {"smoke", "regression"})
    public void verifyHomePage() {

        String actualTitle = homePage.getHomePageTitle();

        String expectedTitle = "Online shopping for Men, Women & Kids Fashion, Home Decor, lifestyle & More";

        System.out.println("Actual Title: " + actualTitle);

        SoftAssert soft = new SoftAssert();

        soft.assertEquals(actualTitle, expectedTitle, "Homepage title mismatch");

        soft.assertEquals(homePage.getHomePageURL(), "https://www.snapdeal.com/", "Homepage URL mismatch");

        soft.assertAll();

        System.out.println("Homepage Test: PASSED");
    }

    @Test(priority = 2, groups = {"smoke", "regression"})
    public void verifySearchBox() {

        Assert.assertTrue(homePage.isSearchBoxDisplayed(), "Search box is not visible");

        Assert.assertTrue(homePage.isSearchBoxEnabled(), "Search box is disabled");

        System.out.println("Search Box Test: PASSED");
    }

    @Test(priority = 3, groups = {"sanity", "regression"})
    public void verifySearchInput() {

        homePage.enterProductName("Laptop");

        String actualValue = homePage.getSearchBoxValue();

        System.out.println("Entered Product: " + actualValue);

        Assert.assertEquals(actualValue, "Laptop", "Search input mismatch");

        System.out.println("Search Input Test: PASSED");
    }
}
