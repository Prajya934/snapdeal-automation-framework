
package com.prajwal.snapdeal.pomtests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.SearchResultsPage;

public class NegativeSearchPOMTest extends BaseTest {

    HomePage homePage;
    SearchResultsPage searchResultsPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePage(driver, wait);

        searchResultsPage = new SearchResultsPage(driver, wait);

        homePage.waitForHomePage();

        System.out.println("Page objects initialized successfully!");
    }

    // Test 1: Invalid product search
    @Test(priority = 1, groups = {"negative", "regression"})
    public void verifyInvalidSearch() {

        String invalidProduct = "xyzabc987654321";

        System.out.println("Searching Invalid Product: " + invalidProduct);

        homePage.searchProduct(invalidProduct);

        boolean noResults = searchResultsPage.hasNoResultsMessage();

        String actualURL = searchResultsPage.getSearchResultsURL();

        int products = searchResultsPage.getVisibleProductCount();

        System.out.println("Search URL: " + actualURL);

        System.out.println("Products Found: " + products);

        System.out.println("No Results Message: " + noResults);

        Assert.assertTrue(actualURL.contains("search"), "Search results page not opened");

        Assert.assertTrue(noResults, "No matching results message was not displayed. Products found: " + products);

        System.out.println("Invalid Search Test: PASSED");
    }

    // Test 2: Empty product search
    @Test(priority = 2, groups = {"negative", "regression"})
    public void verifyEmptySearch() {

        String originalURL = homePage.getHomePageURL();

        System.out.println("Testing Empty Search");

        homePage.searchProduct("");

        boolean result = homePage.isHomePageRetained(originalURL);

        System.out.println("Original URL: " + originalURL);

        System.out.println("Actual URL: " + homePage.getHomePageURL());

        Assert.assertTrue(result, "Empty search should not navigate away from homepage");

        System.out.println("Empty Search Test: PASSED");
    }

    // Test 3: Whitespace product search
    @Test(priority = 3, groups = {"negative", "regression"})
    public void verifyWhitespaceSearch() {

        String originalURL = homePage.getHomePageURL();

        System.out.println("Testing Whitespace Search");

        homePage.searchProduct("   ");

        boolean result = homePage.isHomePageRetained(originalURL);

        System.out.println("Original URL: " + originalURL);

        System.out.println("Actual URL: " + homePage.getHomePageURL());

        Assert.assertTrue(result, "Whitespace search should not navigate away from homepage");

        System.out.println("Whitespace Search Test: PASSED");
    }
}
