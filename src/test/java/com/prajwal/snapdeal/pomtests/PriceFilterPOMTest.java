
package com.prajwal.snapdeal.pomtests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.SearchResultsPage;

public class PriceFilterPOMTest extends BaseTest {

    HomePage homePage;
    SearchResultsPage searchResultsPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePage(driver, wait);

        searchResultsPage = new SearchResultsPage(driver, wait);

        homePage.waitForHomePage();

        homePage.searchProduct("Laptop");

        searchResultsPage.waitForSearchResults();

        System.out.println("Search Results Page initialized successfully!");
    }

    // Test 1: Price range validation
    @Test(priority = 1, groups = {"sanity", "regression"})
    public void verifyPriceFilter() {

        int min = 300;
        int max = 700;

        searchResultsPage.applyPriceRange(min, max);

        List<Double> prices = searchResultsPage.getAllProductPrices();

        Assert.assertFalse(prices.isEmpty(), "No product prices found");

        SoftAssert soft = new SoftAssert();

        int violations = 0;

        for (double price : prices) {

            System.out.println("Product Price: Rs. " + price);

            if (price < min || price > max) {

                violations++;

                System.out.println("PRICE FILTER VIOLATION: Rs. " + price);
            }

            soft.assertTrue(price >= min && price <= max, "Price outside expected range: Rs. " + price);
        }

        System.out.println("Total Products Checked: " + prices.size());

        System.out.println("Total Violations: " + violations);

        soft.assertAll();

        System.out.println("Price Filter Test: PASSED");
    }

    // Test 2: Low to High sorting
    @Test(priority = 2, groups = {"regression"})
    public void verifyPriceLowToHigh() {

        searchResultsPage.sortLowToHigh();

        List<Double> prices = searchResultsPage.getAllProductPrices();

        Assert.assertTrue(prices.size() >= 2, "Insufficient product prices");

        SoftAssert soft = new SoftAssert();

        int violations = 0;

        for (int i = 0; i < prices.size() - 1; i++) {

            double current = prices.get(i);

            double next = prices.get(i + 1);

            if (current > next) {

                violations++;

                System.out.println("SORTING VIOLATION: " + current + " > " + next);
            }

            soft.assertTrue(current <= next, "Low to High sorting mismatch: " + current + " > " + next);
        }

        System.out.println("Total Products Checked: " + prices.size());

        System.out.println("Total Sorting Violations: " + violations);

        soft.assertAll();

        System.out.println("Low to High Sorting Test: PASSED");
    }

    // Test 3: High to Low sorting
    @Test(priority = 3, groups = {"regression"})
    public void verifyPriceHighToLow() {

        searchResultsPage.sortHighToLow();

        List<Double> prices = searchResultsPage.getAllProductPrices();

        Assert.assertTrue(prices.size() >= 2, "Insufficient product prices");

        SoftAssert soft = new SoftAssert();

        int violations = 0;

        for (int i = 0; i < prices.size() - 1; i++) {

            double current = prices.get(i);

            double next = prices.get(i + 1);

            if (current < next) {

                violations++;

                System.out.println("SORTING VIOLATION: " + current + " < " + next);
            }

            soft.assertTrue(current >= next, "High to Low sorting mismatch: " + current + " < " + next);
        }

        System.out.println("Total Products Checked: " + prices.size());

        System.out.println("Total Sorting Violations: " + violations);

        soft.assertAll();

        System.out.println("High to Low Sorting Test: PASSED");
    }
}
