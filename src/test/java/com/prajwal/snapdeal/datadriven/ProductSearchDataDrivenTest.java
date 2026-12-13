
package com.prajwal.snapdeal.datadriven;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.SearchResultsPage;

public class ProductSearchDataDrivenTest extends BaseTest {

    HomePage homePage;
    SearchResultsPage searchResultsPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePage(driver, wait);

        searchResultsPage = new SearchResultsPage(driver, wait);

        homePage.waitForHomePage();

        System.out.println("Page objects initialized successfully!");
    }

    // Data Provider
    @DataProvider(name = "productData")
    public Object[][] getProductData() {

        return new Object[][] {

            {"Laptop"},
            {"Mobile"},
            {"Shoes"},
            {"Watch"}

        };
    }

    // Data-Driven Test
    @Test(dataProvider = "productData", groups = {"regression", "datadriven"})
    public void verifyProductSearch(String productName) {

        System.out.println("Searching Product: " + productName);

        homePage.searchProduct(productName);

        searchResultsPage.waitForSearchResults();

        String actualURL = searchResultsPage.getSearchResultsURL();

        int products = searchResultsPage.getProductCount();

        System.out.println("Search URL: " + actualURL);

        System.out.println("Products Found: " + products);

        Assert.assertTrue(actualURL.contains("search"), "Search page not opened");

        Assert.assertTrue(products > 0, "No products found for: " + productName);

        System.out.println(productName + " Search Test: PASSED");
    }
}
