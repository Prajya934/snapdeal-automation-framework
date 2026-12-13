
package com.prajwal.snapdeal.pomtests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pagefactory.HomePageFactory;
import com.prajwal.snapdeal.pages.SearchResultsPage;

public class HomePageFactoryTest extends BaseTest {

    HomePageFactory homePage;
    SearchResultsPage searchResultsPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePageFactory(driver, wait);

        searchResultsPage = new SearchResultsPage(driver, wait);

        homePage.waitForHomePage();

        System.out.println("Page Factory initialized successfully!");
    }

    // Test 1: Verify search box
    @Test(priority = 1, groups = {"smoke", "regression"})
    public void verifySearchBox() {

        SoftAssert soft = new SoftAssert();

        soft.assertTrue(homePage.isSearchBoxDisplayed(), "Search box not displayed");

        soft.assertTrue(homePage.isSearchBoxEnabled(), "Search box disabled");

        soft.assertAll();

        System.out.println("Page Factory Search Box Test: PASSED");
    }

    // Test 2: Verify search input
    @Test(priority = 2, groups = {"sanity", "regression"})
    public void verifySearchInput() {

        homePage.enterProductName("Laptop");

        String actualValue = homePage.getSearchBoxValue();

        System.out.println("Entered Value: " + actualValue);

        Assert.assertEquals(actualValue, "Laptop", "Search input mismatch");

        System.out.println("Page Factory Search Input Test: PASSED");
    }

    // Test 3: Verify product search
    @Test(priority = 3, groups = {"smoke", "regression"})
    public void verifyProductSearch() {

        homePage.searchProduct("Laptop");

        searchResultsPage.waitForSearchResults();

        int products = searchResultsPage.getProductCount();

        System.out.println("Products Found: " + products);

        Assert.assertTrue(products > 0, "No products found");

        System.out.println("Page Factory Product Search Test: PASSED");
    }
}
