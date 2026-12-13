
package com.prajwal.snapdeal.pomtests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.SearchResultsPage;
import com.prajwal.snapdeal.pages.ProductPage;
import com.prajwal.snapdeal.pages.CartPage;

public class CartPOMTest extends BaseTest {

    HomePage homePage;
    SearchResultsPage searchResultsPage;
    ProductPage productPage;
    CartPage cartPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() throws InterruptedException {

        homePage = new HomePage(driver, wait);

        searchResultsPage = new SearchResultsPage(driver, wait);

        productPage = new ProductPage(driver, wait);

        cartPage = new CartPage(driver, wait);

        homePage.waitForHomePage();

        homePage.searchProduct("Laptop");

        searchResultsPage.selectFirstProduct();

        productPage.waitForProductPage();

        productPage.addToCart();

        Assert.assertTrue(productPage.isProductAddedToCart(), "Product was not added to cart");

        Thread.sleep(5000);

        productPage.openCart();

        cartPage.waitForCart();

        System.out.println("Shopping cart initialized successfully!");
    }

    @Test(priority = 1, groups = {"smoke", "regression"})
    public void verifyCartProduct() {

        Assert.assertTrue(cartPage.isProductDisplayed(), "Cart product is not displayed");

        int products = cartPage.getCartProductCount();

        System.out.println("Cart Products: " + products);

        Assert.assertEquals(products, 1, "Incorrect cart product count");

        System.out.println("Cart Product Test: PASSED");
    }

    @Test(priority = 2, groups = {"sanity", "regression"})
    public void verifyCartQuantity() {

        int initialQuantity = cartPage.getQuantity();

        System.out.println("Initial Quantity: " + initialQuantity);

        cartPage.changeQuantity(2);

        int actualQuantity = cartPage.getQuantity();

        System.out.println("Updated Quantity: " + actualQuantity);

        Assert.assertEquals(actualQuantity, 2, "Cart quantity mismatch");

        System.out.println("Cart Quantity Test: PASSED");
    }

    @Test(priority = 3, groups = {"regression"})
    public void verifyCartSubtotal() {

        double unitPrice = cartPage.getUnitPrice();

        System.out.println("Unit Price: Rs. " + unitPrice);

        cartPage.changeQuantity(2);

        double expectedTotal = unitPrice * 2;

        cartPage.waitForSubtotal(expectedTotal);

        double actualTotal = cartPage.getSubtotal();

        System.out.println("Expected Total: Rs. " + expectedTotal);

        System.out.println("Actual Total: Rs. " + actualTotal);

        Assert.assertEquals(actualTotal, expectedTotal, 0.005, "Cart subtotal mismatch");

        System.out.println("Cart Subtotal Test: PASSED");
    }

    @Test(priority = 4, groups = {"sanity", "regression"})
    public void verifyDeliveryPincode() {

        cartPage.enterPincode("412412");

        cartPage.checkDelivery();

        String deliveryInformation = cartPage.getDeliveryInformation();

        System.out.println("Delivery Information: " + deliveryInformation);

        Assert.assertTrue(deliveryInformation.contains("Delivery By"), "Delivery information not available");

        System.out.println("Delivery Pincode Test: PASSED");
    }

    @Test(priority = 5, groups = {"smoke", "regression"})
    public void verifyRemoveProduct() {

        cartPage.removeProductFromCart();

        Assert.assertTrue(cartPage.isCartEmpty(), "Shopping cart is not empty");

        System.out.println("Shopping Cart is empty!");

        System.out.println("Remove Product Test: PASSED");
    }
}
