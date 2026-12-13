
package com.prajwal.snapdeal.pomtests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.SearchResultsPage;
import com.prajwal.snapdeal.pages.ProductPage;

public class ProductPOMTest extends BaseTest {

    HomePage homePage;
    SearchResultsPage searchResultsPage;
    ProductPage productPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() throws InterruptedException {

        homePage = new HomePage(driver, wait);

        searchResultsPage = new SearchResultsPage(driver, wait);

        productPage = new ProductPage(driver, wait);

        homePage.waitForHomePage();

        homePage.searchProduct("Laptop");

        searchResultsPage.selectFirstProduct();

        productPage.waitForProductPage();

        System.out.println("Page objects initialized successfully!");
    }

    // Test 1: Verify product details
    @Test(priority = 1, groups = {"smoke", "regression"})
    public void verifyProductDetails() {

        String title = productPage.getProductTitle();

        String url = productPage.getProductURL();

        System.out.println("Product Title: " + title);

        System.out.println("Product URL: " + url);

        SoftAssert soft = new SoftAssert();

        soft.assertFalse(title.isEmpty(), "Product title is missing");

        soft.assertTrue(url.contains("/product/"), "Invalid product URL");

        soft.assertAll();

        System.out.println("Product Details Test: PASSED");
    }

    // Test 2: Verify Add to Cart button
    @Test(priority = 2, groups = {"sanity", "regression"})
    public void verifyAddToCartButton() {

        SoftAssert soft = new SoftAssert();

        soft.assertTrue(productPage.isAddToCartDisplayed(), "Add to Cart button is not visible");

        soft.assertTrue(productPage.isAddToCartEnabled(), "Add to Cart button is disabled");

        soft.assertAll();

        System.out.println("Add to Cart Button Test: PASSED");
    }

    // Test 3: Verify product addition to cart
    @Test(priority = 3, groups = {"smoke", "regression"})
    public void verifyAddToCart() {

        productPage.addToCart();

        Assert.assertTrue(productPage.isProductAddedToCart(), "Product addition confirmation not found");

        System.out.println("Product added successfully");

        System.out.println("Add to Cart Test: PASSED");
    }
}
