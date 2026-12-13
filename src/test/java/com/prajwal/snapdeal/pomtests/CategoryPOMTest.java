
package com.prajwal.snapdeal.pomtests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.CategoryPage;

public class CategoryPOMTest extends BaseTest {

    HomePage homePage;
    CategoryPage categoryPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePage(driver, wait);

        categoryPage = new CategoryPage(driver, wait);

        homePage.waitForHomePage();

        System.out.println("Category Page initialized successfully!");
    }

    // Test 1: Verify category visibility
    @Test(priority = 1, groups = {"smoke", "regression"})
    public void verifyCategoryVisibility() {

        Assert.assertTrue(categoryPage.isMensFashionDisplayed(), "Men's Fashion category is not visible");

        System.out.println("Category Visibility Test: PASSED");
    }

    // Test 2: Verify subcategory visibility
    @Test(priority = 2, groups = {"sanity", "regression"})
    public void verifySubcategory() {

        categoryPage.hoverMensFashion();

        Assert.assertTrue(categoryPage.isShirtsDisplayed(), "Shirts subcategory is not visible");

        System.out.println("Subcategory Visibility Test: PASSED");
    }

    // Test 3: Verify category navigation
    @Test(priority = 3, groups = {"smoke", "regression"})
    public void verifyCategoryNavigation() {

        categoryPage.selectShirts();

        String actualURL = categoryPage.getCategoryURL();

        String actualTitle = categoryPage.getCategoryTitle();

        System.out.println("Category URL: " + actualURL);

        System.out.println("Category Title: " + actualTitle);

        SoftAssert soft = new SoftAssert();

        soft.assertTrue(actualURL.contains("men-apparel-shirts"), "Incorrect category URL");

        soft.assertTrue(actualTitle.toLowerCase().contains("shirts"), "Incorrect category title");

        soft.assertAll();

        System.out.println("Category Navigation Test: PASSED");
    }

    // Test 4: Verify category products
    @Test(priority = 4, groups = {"regression"})
    public void verifyCategoryProducts() {

        categoryPage.selectShirts();

        int products = categoryPage.getProductCount();

        System.out.println("Category Products Found: " + products);

        Assert.assertTrue(products > 0, "No products found in Shirts category");

        System.out.println("Category Products Test: PASSED");
    }
}
