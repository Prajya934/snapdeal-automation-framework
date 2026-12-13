
package com.prajwal.snapdeal.stepdefinitions;

import java.util.List;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import com.prajwal.snapdeal.hooks.Hooks;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.SearchResultsPage;
import com.prajwal.snapdeal.utils.ConfigReader;

public class ProductSearchSteps {

    private HomePage homePage;

    private SearchResultsPage searchResultsPage;

    @Given("User opens the Snapdeal homepage")
    public void openHomepage() {

        homePage = new HomePage(Hooks.getDriver(), Hooks.getWait());

        searchResultsPage = new SearchResultsPage(Hooks.getDriver(), Hooks.getWait());

        homePage.waitForHomePage();

        System.out.println("Snapdeal homepage opened successfully!");
    }

    @Then("Homepage should be displayed")
    public void verifyHomepage() {

        String actualURL = homePage.getHomePageURL();

        String expectedURL = ConfigReader.getProperty("baseUrl");

        Assert.assertEquals(actualURL, expectedURL, "Homepage URL mismatch");

        System.out.println("Homepage verification: PASSED");
    }

    @Then("Search box should be available")
    public void verifySearchBox() {

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(homePage.isSearchBoxDisplayed(), "Search box is not displayed");

        softAssert.assertTrue(homePage.isSearchBoxEnabled(), "Search box is not enabled");

        softAssert.assertAll();

        System.out.println("Search box verification: PASSED");
    }

    @When("User searches for {string}")
    public void searchProduct(String productName) {

        System.out.println("Searching Product: " + productName);

        homePage.searchProduct(productName);

        searchResultsPage.waitForSearchResults();
    }

    @Then("Search results should be displayed")
    public void verifySearchResults() {

        String actualURL = searchResultsPage.getSearchResultsURL();

        Assert.assertTrue(actualURL.contains("/search"), "Search results page was not opened");

        System.out.println("Search results URL: " + actualURL);

        System.out.println("Search results verification: PASSED");
    }

    @Then("Products should be available")
    public void verifyProducts() {

        int productCount = searchResultsPage.getProductCount();

        System.out.println("Total Products Found: " + productCount);

        Assert.assertTrue(productCount > 0, "No products found");

        System.out.println("Product availability: PASSED");
    }

    @When("User applies price filter from {int} to {int}")
    public void applyPriceFilter(int minPrice, int maxPrice) {

        Assert.assertTrue(minPrice >= 0 && maxPrice >= minPrice, "Invalid price range");

        searchResultsPage.applyPriceRange(minPrice, maxPrice);

        System.out.println("Price filter applied successfully!");
    }

    @Then("All product prices should be within {int} and {int}")
    public void verifyProductPrices(int minPrice, int maxPrice) {

        SoftAssert softAssert = new SoftAssert();

        List<Double> prices = searchResultsPage.getAllProductPrices();

        Assert.assertFalse(prices.isEmpty(), "No product prices found");

        int violations = 0;

        for (double price : prices) {

            System.out.println("Product Price: Rs. " + price);

            boolean validPrice = price >= minPrice && price <= maxPrice;

            if (!validPrice) {

                violations++;

                System.out.println("PRICE VIOLATION: Rs. " + price);
            }

            softAssert.assertTrue(validPrice, "Product price outside expected range: Rs. " + price);
        }

        System.out.println("Total Products Checked: " + prices.size());

        System.out.println("Total Violations: " + violations);

        softAssert.assertAll();

        System.out.println("Price filter verification: PASSED");
    }
}
