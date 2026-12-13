
package com.prajwal.snapdeal.datadriven;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.SearchResultsPage;
import com.prajwal.snapdeal.utils.ExcelUtils;
import com.prajwal.snapdeal.utils.ConfigReader;

public class ExcelPriceFilterDataDrivenTest extends BaseTest {

    private HomePage homePage;

    private SearchResultsPage searchResultsPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePage(driver, wait);

        searchResultsPage = new SearchResultsPage(driver, wait);

        homePage.waitForHomePage();

        System.out.println("Page objects initialized successfully!");
    }

    @DataProvider(name = "excelPriceData")
    public Object[][] getPriceData() throws IOException {

        // Read Excel file path from configuration
        String filePath = ConfigReader.getProperty("testDataPath");

        return ExcelUtils.getExcelData(filePath, "PriceFilter");
    }

    @Test(dataProvider = "excelPriceData", groups = {"regression", "datadriven"})
    public void verifyPriceFilter(String productName, String minPrice, String maxPrice) {

        SoftAssert softAssert = new SoftAssert();

        int min = Integer.parseInt(minPrice);

        int max = Integer.parseInt(maxPrice);

        Assert.assertTrue(min >= 0 && max >= min, "Invalid price range in Excel");

        System.out.println("Product Name from Excel: " + productName);

        System.out.println("Minimum Price: Rs. " + min);

        System.out.println("Maximum Price: Rs. " + max);

        // Search product
        homePage.searchProduct(productName);

        searchResultsPage.waitForSearchResults();

        // Apply price filter
        searchResultsPage.applyPriceRange(min, max);

        // Retrieve product prices
        List<Double> prices = searchResultsPage.getAllProductPrices();

        Assert.assertFalse(prices.isEmpty(), "No product prices found");

        int violations = 0;

        // Validate all product prices
        for (double price : prices) {

            System.out.println("Product Price: Rs. " + price);

            boolean validPrice = price >= min && price <= max;

            if (!validPrice) {

                violations++;

                System.out.println("PRICE VIOLATION: Rs. " + price);
            }

            softAssert.assertTrue(validPrice, "Product price outside expected range: Rs. " + price);
        }

        System.out.println("Total Products Checked: " + prices.size());

        System.out.println("Total Violations: " + violations);

        softAssert.assertAll();

        System.out.println(productName + " Excel Price Filter Test: PASSED");
    }
}
