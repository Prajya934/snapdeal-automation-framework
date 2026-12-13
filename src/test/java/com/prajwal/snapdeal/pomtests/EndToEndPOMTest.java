
package com.prajwal.snapdeal.pomtests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.SearchResultsPage;
import com.prajwal.snapdeal.pages.ProductPage;
import com.prajwal.snapdeal.pages.CartPage;

public class EndToEndPOMTest extends BaseTest {

    HomePage homePage;
    SearchResultsPage searchResultsPage;
    ProductPage productPage;
    CartPage cartPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePage(driver, wait);

        searchResultsPage = new SearchResultsPage(driver, wait);

        productPage = new ProductPage(driver, wait);

        cartPage = new CartPage(driver, wait);

        homePage.waitForHomePage();

        System.out.println("All page objects initialized successfully!");
    }

    @Test(priority = 1, groups = {"smoke", "regression", "e2e"})
    public void verifyCompleteShoppingJourney() throws InterruptedException {

        System.out.println("===== END-TO-END TEST STARTED =====");

        // Step 1: Verify homepage
        Assert.assertTrue(homePage.isSearchBoxDisplayed(), "Homepage search box not displayed");

        System.out.println("Step 1: Homepage verified successfully");

        // Step 2: Search product
        homePage.searchProduct("Laptop");

        searchResultsPage.waitForSearchResults();

        int products = searchResultsPage.getProductCount();

        Assert.assertTrue(products > 0, "No products found");

        System.out.println("Step 2: Product search successful");

        System.out.println("Products Found: " + products);

        // Step 3: Select product
        searchResultsPage.selectFirstProduct();

        productPage.waitForProductPage();

        Assert.assertTrue(productPage.getProductURL().contains("/product/"), "Product page not opened");

        System.out.println("Step 3: Product selected successfully");

        System.out.println("Product Title: " + productPage.getProductTitle());

        // Step 4: Add product to cart
        productPage.addToCart();

        Assert.assertTrue(productPage.isProductAddedToCart(), "Product not added to cart");

        System.out.println("Step 4: Product added to cart");

        Thread.sleep(5000);

        // Step 5: Open shopping cart
        productPage.openCart();

        cartPage.waitForCart();

        Assert.assertTrue(cartPage.isProductDisplayed(), "Product not displayed in cart");

        Assert.assertEquals(cartPage.getCartProductCount(), 1, "Incorrect cart product count");

        System.out.println("Step 5: Shopping cart verified");

        // Step 6: Retrieve unit price
        double unitPrice = cartPage.getUnitPrice();

        Assert.assertTrue(unitPrice > 0, "Invalid product price");

        System.out.println("Step 6: Unit Price: Rs. " + unitPrice);

        // Step 7: Update quantity
        cartPage.changeQuantity(2);

        int actualQuantity = cartPage.getQuantity();

        Assert.assertEquals(actualQuantity, 2, "Quantity mismatch");

        System.out.println("Step 7: Quantity updated successfully");

        // Step 8: Validate subtotal
        double expectedTotal = unitPrice * actualQuantity;

        cartPage.waitForSubtotal(expectedTotal);

        double actualTotal = cartPage.getSubtotal();

        System.out.println("Expected Total: Rs. " + expectedTotal);

        System.out.println("Actual Total: Rs. " + actualTotal);

        Assert.assertEquals(actualTotal, expectedTotal, 0.005, "Subtotal mismatch");

        System.out.println("Step 8: Subtotal verified successfully");

        // Step 9: Verify delivery pincode
        cartPage.enterPincode("412412");

        cartPage.checkDelivery();

        String deliveryInformation = cartPage.getDeliveryInformation();

        Assert.assertTrue(deliveryInformation.contains("Delivery By"), "Delivery information not available");

        System.out.println("Step 9: Delivery pincode verified");

        System.out.println("Delivery Information: " + deliveryInformation);

        // Step 10: Remove product
        cartPage.removeProductFromCart();

        Assert.assertTrue(cartPage.isCartEmpty(), "Shopping cart is not empty");

        System.out.println("Step 10: Product removed successfully");

        System.out.println("===== END-TO-END TEST: PASSED =====");
    }
}
