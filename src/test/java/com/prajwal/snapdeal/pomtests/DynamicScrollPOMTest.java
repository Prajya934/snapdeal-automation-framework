
package com.prajwal.snapdeal.pomtests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.SearchResultsPage;

public class DynamicScrollPOMTest extends BaseTest {

    HomePage homePage;
    SearchResultsPage searchResultsPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePage(driver, wait);

        searchResultsPage = new SearchResultsPage(driver, wait);

        homePage.waitForHomePage();

        homePage.searchProduct("Laptop");

        searchResultsPage.waitForSearchResults();

        System.out.println("Search Results Page initialized successfully!");
    }

    // Test 1: Verify dynamic product loading
    @Test(priority = 1, groups = {"regression"})
    public void verifyDynamicProductLoading() throws InterruptedException {

        int initialCount = searchResultsPage.getProductCount();

        System.out.println("Initial Product Count: " + initialCount);

        searchResultsPage.scrollDown(500);

        Thread.sleep(5000);

        searchResultsPage.scrollToBottom();

        searchResultsPage.waitForMoreProducts(initialCount);

        int finalCount = searchResultsPage.getProductCount();

        System.out.println("Final Product Count: " + finalCount);

        System.out.println("New Products Loaded: " + (finalCount - initialCount));

        Assert.assertTrue(finalCount > initialCount, "Additional products were not loaded");

        System.out.println("Dynamic Product Loading Test: PASSED");
    }

    // Test 2: Verify scroll to top
    @Test(priority = 2, groups = {"regression"})
    public void verifyScrollToTop() throws InterruptedException {

        searchResultsPage.scrollDown(500);

        Thread.sleep(5000);

        long positionBefore = searchResultsPage.getScrollPosition();

        System.out.println("Position Before: " + positionBefore);

        Assert.assertTrue(positionBefore > 0, "Page did not scroll down");

        searchResultsPage.scrollToTop();

        Thread.sleep(5000);

        long positionAfter = searchResultsPage.getScrollPosition();

        System.out.println("Position After: " + positionAfter);

        Assert.assertEquals(positionAfter, 0L, "Page did not return to top");

        System.out.println("Scroll To Top Test: PASSED");
    }
}
