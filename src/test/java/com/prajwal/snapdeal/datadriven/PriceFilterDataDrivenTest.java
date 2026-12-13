
package com.prajwal.snapdeal.datadriven;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.SearchResultsPage;

public class PriceFilterDataDrivenTest extends BaseTest {

    HomePage homePage;
    SearchResultsPage searchResultsPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePage(driver, wait);

        searchResultsPage = new SearchResultsPage(driver, wait);

        homePage.waitForHomePage();

        System.out.println("Page objects initialized successfully!");
    }

    // DataProvider with multiple parameters
    @DataProvider(name = "priceFilterData")
    public Object[][] getPriceFilterData() {

        return new Object[][] {

            {"Laptop", 300, 700},
            {"Mobile", 500, 1000},
            {"Shoes", 200, 800}

        };
    }

    // Data-Driven Price Filter Test
    @Test(dataProvider = "priceFilterData", groups = {"regression", "datadriven"})
    public void verifyPriceFilter(String productName, int min, int max) {

        System.out.println("Searching Product: " + productName);

        System.out.println("Minimum Price: Rs. " + min);

        System.out.println("Maximum Price: Rs. " + max);

        homePage.searchProduct(productName);

        searchResultsPage.waitForSearchResults();

        searchResultsPage.applyPriceRange(min, max);

        List<Double> prices = searchResultsPage.getAllProductPrices();

        Assert.assertFalse(prices.isEmpty(), "No products found after applying price filter");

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

        System.out.println(productName + " Price Filter Test: PASSED");
    }
}
