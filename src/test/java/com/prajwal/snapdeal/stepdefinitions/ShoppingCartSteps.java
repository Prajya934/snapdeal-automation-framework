
package com.prajwal.snapdeal.stepdefinitions;

import java.util.Map;

import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import com.prajwal.snapdeal.hooks.Hooks;
import com.prajwal.snapdeal.pages.SearchResultsPage;
import com.prajwal.snapdeal.pages.ProductPage;
import com.prajwal.snapdeal.pages.CartPage;

public class ShoppingCartSteps {

    private SearchResultsPage searchResultsPage;

    private ProductPage productPage;

    private CartPage cartPage;

    private double unitPrice;

    private int expectedQuantity;

    @When("User selects the first product")
    public void selectFirstProduct() throws InterruptedException {

        searchResultsPage = new SearchResultsPage(Hooks.getDriver(), Hooks.getWait());

        searchResultsPage.selectFirstProduct();

        productPage = new ProductPage(Hooks.getDriver(), Hooks.getWait());

        productPage.waitForProductPage();

        System.out.println("Product Title: " + productPage.getProductTitle());

        System.out.println("Product selected successfully!");
    }

    @When("User adds the product to cart")
    public void addProductToCart() {

        productPage.addToCart();
    }

    @Then("Product should be added successfully")
    public void verifyProductAdded() {

        Assert.assertTrue(productPage.isProductAddedToCart(), "Product was not added to cart");

        System.out.println("Add to Cart verification: PASSED");
    }

    @When("User opens the shopping cart")
    public void openShoppingCart() {

        Assert.assertTrue(productPage.isProductAddedToCart(), "Add to Cart confirmation not displayed");

        productPage.openCart();

        cartPage = new CartPage(Hooks.getDriver(), Hooks.getWait());

        cartPage.waitForCart();

        System.out.println("Shopping cart opened successfully!");
    }

    @Then("Product should be displayed in the cart")
    public void verifyCartProduct() {

        Assert.assertTrue(cartPage.isProductDisplayed(), "Product not displayed in cart");

        Assert.assertTrue(cartPage.getCartProductCount() > 0, "Shopping cart is empty");

        System.out.println("Cart product verification: PASSED");
    }

    @When("User updates cart details")
    public void updateCartDetails(DataTable dataTable) {

        Map<String, String> data = dataTable.asMap(String.class, String.class);

        expectedQuantity = Integer.parseInt(data.get("Quantity"));

        String pincode = data.get("Pincode");

        Assert.assertTrue(expectedQuantity > 0, "Invalid quantity");

        Assert.assertNotNull(pincode, "Pincode is missing");

        unitPrice = cartPage.getUnitPrice();

        System.out.println("Unit Price: Rs. " + unitPrice);

        System.out.println("Quantity from Data Table: " + expectedQuantity);

        System.out.println("Pincode from Data Table: " + pincode);

        // Update quantity
        cartPage.changeQuantity(expectedQuantity);

        // Calculate expected subtotal
        double expectedTotal = unitPrice * expectedQuantity;

        // Wait for cart subtotal to update
        cartPage.waitForSubtotal(expectedTotal);

        System.out.println("Cart subtotal updated successfully!");

        // Enter delivery pincode after cart update
        cartPage.enterPincode(pincode);

        cartPage.checkDelivery();

        System.out.println("Cart details updated successfully!");
    }

    @Then("Cart quantity should be {int}")
    public void verifyCartQuantity(int expectedQuantity) {

        int actualQuantity = cartPage.getQuantity();

        Assert.assertEquals(actualQuantity, expectedQuantity, "Cart quantity mismatch");

        System.out.println("Actual Quantity: " + actualQuantity);

        System.out.println("Cart quantity verification: PASSED");
    }

    @Then("Cart subtotal should be calculated correctly")
    public void verifyCartSubtotal() {

        double expectedTotal = unitPrice * expectedQuantity;

        cartPage.waitForSubtotal(expectedTotal);

        double actualTotal = cartPage.getSubtotal();

        System.out.println("Expected Total: Rs. " + expectedTotal);

        System.out.println("Actual Total: Rs. " + actualTotal);

        Assert.assertEquals(actualTotal, expectedTotal, 0.005, "Cart subtotal mismatch");

        System.out.println("Cart subtotal verification: PASSED");
    }

    @Then("Delivery information should be displayed")
    public void verifyDeliveryInformation() {

        String deliveryInformation = cartPage.getDeliveryInformation();

        System.out.println("Delivery Information: " + deliveryInformation);

        Assert.assertTrue(deliveryInformation.contains("Delivery By"), "Delivery information not displayed");

        System.out.println("Delivery verification: PASSED");
    }

    @When("User removes the product from cart")
    public void removeProduct() {

        cartPage.removeProductFromCart();
    }

    @Then("Shopping cart should be empty")
    public void verifyEmptyCart() {

        Assert.assertTrue(cartPage.isCartEmpty(), "Shopping cart is not empty");

        System.out.println("Remove product verification: PASSED");
    }
}
