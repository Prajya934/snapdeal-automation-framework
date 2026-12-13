
package com.prajwal.snapdeal.datadriven;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.SearchResultsPage;
import com.prajwal.snapdeal.utils.ExcelUtils;
import com.prajwal.snapdeal.utils.ConfigReader;

public class ExcelSearchDataDrivenTest extends BaseTest {

    private HomePage homePage;

    private SearchResultsPage searchResultsPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePage(driver, wait);

        searchResultsPage = new SearchResultsPage(driver, wait);

        homePage.waitForHomePage();

        System.out.println("Page objects initialized successfully!");
    }

    @DataProvider(name = "excelProductData")
    public Object[][] getProductData() throws IOException {

        // Read Excel file path from configuration
        String filePath = ConfigReader.getProperty("testDataPath");

        return ExcelUtils.getExcelData(filePath, "ProductSearch");
    }

    @Test(dataProvider = "excelProductData", groups = {"regression", "datadriven"})
    public void verifyProductSearch(String productName) {

        System.out.println("Product Name from Excel: " + productName);

        homePage.searchProduct(productName);

        searchResultsPage.waitForSearchResults();

        String actualURL = searchResultsPage.getSearchResultsURL();

        System.out.println("Search URL: " + actualURL);

        Assert.assertTrue(actualURL.contains("/search"), "Search results page was not opened");

        int productCount = searchResultsPage.getProductCount();

        System.out.println("Products Found: " + productCount);

        Assert.assertTrue(productCount > 0, "No products found for: " + productName);

        System.out.println(productName + " Excel Search Test: PASSED");
    }
}
