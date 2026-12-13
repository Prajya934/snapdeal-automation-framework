
package com.prajwal.snapdeal.pomtests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.SearchResultsPage;

public class SearchResultsPOMTest extends BaseTest {

    HomePage homePage;
    SearchResultsPage searchResultsPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePage(driver, wait);

        searchResultsPage = new SearchResultsPage(driver, wait);

        homePage.waitForHomePage();

        System.out.println("Page objects initialized successfully!");
    }

    @Test(priority = 1, groups = {"smoke", "regression"})
    public void verifyProductSearch() {

        homePage.searchProduct("Laptop");

        searchResultsPage.waitForSearchResults();

        String actualURL = searchResultsPage.getSearchResultsURL();

        System.out.println("Search Results URL: " + actualURL);

        Assert.assertTrue(actualURL.contains("search"), "Search page not opened");

        Assert.assertTrue(searchResultsPage.isProductDisplayed(), "Products are not displayed");

        System.out.println("Product Search Test: PASSED");
    }

    @Test(priority = 2, groups = {"sanity", "regression"})
    public void verifyProductCount() {

        homePage.searchProduct("Laptop");

        int products = searchResultsPage.getProductCount();

        System.out.println("Total Products Found: " + products);

        Assert.assertTrue(products > 0, "No products found");

        System.out.println("Product Count Test: PASSED");
    }

    @Test(priority = 3, groups = {"regression"})
    public void verifyProductPrice() {

        homePage.searchProduct("Laptop");

        String price = searchResultsPage.getFirstProductPrice();

        System.out.println("Product Price: " + price);

        Assert.assertFalse(price.isEmpty(), "Product price is missing");

        double actualPrice = Double.parseDouble(price.replace("Rs.", "").replace("₹", "").replace(",", "").trim());

        Assert.assertTrue(actualPrice > 0, "Invalid product price");

        System.out.println("Product Price Test: PASSED");
    }

    @Test(priority = 4, groups = {"smoke", "regression"})
    public void verifyProductSelection() throws InterruptedException {

        homePage.searchProduct("Laptop");

        searchResultsPage.selectFirstProduct();

        String actualURL = driver.getCurrentUrl();

        System.out.println("Product URL: " + actualURL);

        System.out.println("Product Title: " + driver.getTitle());

        Assert.assertTrue(actualURL.contains("/product/"), "Product page not opened");

        System.out.println("Product Selection Test: PASSED");
    }
}
