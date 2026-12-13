
package com.prajwal.snapdeal.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResultsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Product locators
    private By products = By.className("product-tuple-listing");

    private By productPrice = By.className("product-price");

    private By firstProduct = By.xpath("(//div[contains(@class,'product-tuple-listing')]//a[@target='_blank'])[1]");

    // Price filter locators
    private By minimumPrice = By.name("fromVal");

    private By maximumPrice = By.name("toVal");

    private By applyPriceFilter = By.className("price-go-arrow");

    // Sorting locators
    private By sortDropdown = By.className("sort-selected");

    private By lowToHigh = By.xpath("//li[@data-sorttype='plth']");

    private By highToLow = By.xpath("//li[@data-sorttype='phtl']");

    // Constructor
    public SearchResultsPage(WebDriver driver, WebDriverWait wait) {

        this.driver = driver;
        this.wait = wait;
    }

    // Wait for search results
    public void waitForSearchResults() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(products));
    }

    // Retrieve search results URL
    public String getSearchResultsURL() {

        return driver.getCurrentUrl();
    }

    // Retrieve search results title
    public String getSearchResultsTitle() {

        return driver.getTitle();
    }

    // Retrieve product count
    public int getProductCount() {

        waitForSearchResults();

        return driver.findElements(products).size();
    }

    // Retrieve first product price
    public String getFirstProductPrice() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText();
    }

    // Verify product visibility
    public boolean isProductDisplayed() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(products)).isDisplayed();
    }

    // Select first product
    public void selectFirstProduct() throws InterruptedException {

        String parentWindow = driver.getWindowHandle();

        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(firstProduct));

        Thread.sleep(5000);

        product.click();

        wait.until(ExpectedConditions.or(ExpectedConditions.numberOfWindowsToBe(2), ExpectedConditions.urlContains("/product/")));

        Thread.sleep(5000);

        if (!driver.getCurrentUrl().contains("/product/")) {

            for (String window : driver.getWindowHandles()) {

                if (!window.equals(parentWindow)) {

                    driver.switchTo().window(window);

                    break;
                }
            }
        }

        wait.until(ExpectedConditions.urlContains("/product/"));

        System.out.println("Product page opened successfully!");
    }

    // Apply price filter
    public void applyPriceRange(int min, int max) {

        WebElement oldProduct = wait.until(ExpectedConditions.visibilityOfElementLocated(products));

        WebElement minInput = wait.until(ExpectedConditions.elementToBeClickable(minimumPrice));

        minInput.clear();

        minInput.sendKeys(String.valueOf(min));

        WebElement maxInput = wait.until(ExpectedConditions.elementToBeClickable(maximumPrice));

        maxInput.clear();

        maxInput.sendKeys(String.valueOf(max));

        wait.until(ExpectedConditions.elementToBeClickable(applyPriceFilter)).click();

        wait.until(ExpectedConditions.stalenessOf(oldProduct));

        waitForSearchResults();

        System.out.println("Price Filter Applied: Rs. " + min + " - Rs. " + max);
    }

    // Retrieve all displayed product prices
    public List<Double> getAllProductPrices() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice));

        List<WebElement> priceElements = driver.findElements(productPrice);

        List<Double> prices = new ArrayList<>();

        for (WebElement element : priceElements) {

            if (element.isDisplayed()) {

                String text = element.getText();

                double price = Double.parseDouble(text.replace("Rs.", "").replace("₹", "").replace(",", "").trim());

                prices.add(price);
            }
        }

        return prices;
    }

    // Sort products from Low to High
    public void sortLowToHigh() {

        WebElement oldProduct = wait.until(ExpectedConditions.visibilityOfElementLocated(products));

        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown)).click();

        wait.until(ExpectedConditions.elementToBeClickable(lowToHigh)).click();

        wait.until(ExpectedConditions.stalenessOf(oldProduct));

        wait.until(ExpectedConditions.attributeContains(lowToHigh, "class", "sort-active"));

        waitForSearchResults();

        System.out.println("Price Low to High sorting applied");
    }

    // Sort products from High to Low
    public void sortHighToLow() {

        WebElement oldProduct = wait.until(ExpectedConditions.visibilityOfElementLocated(products));

        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown)).click();

        wait.until(ExpectedConditions.elementToBeClickable(highToLow)).click();

        wait.until(ExpectedConditions.stalenessOf(oldProduct));

        wait.until(ExpectedConditions.attributeContains(highToLow, "class", "sort-active"));

        waitForSearchResults();

        System.out.println("Price High to Low sorting applied");
    }

    // Check for no matching results message
    public boolean hasNoResultsMessage() {

        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {

            return shortWait.until(d -> {

                String text = d.findElement(By.tagName("body")).getText().toLowerCase();

                return text.contains("no results") || text.contains("no products found") || text.contains("no matching") || text.contains("could not find") || text.contains("couldn't find");
            });

        } catch (TimeoutException e) {

            return false;
        }
    }

    // Retrieve currently visible product count
    public int getVisibleProductCount() {

        int count = 0;

        for (WebElement product : driver.findElements(products)) {

            if (product.isDisplayed()) {

                count++;
            }
        }

        return count;
    }

    // JavaScript Executor - Scroll down
    public void scrollDown(int pixels) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0, arguments[0])", pixels);

        System.out.println("Scrolled down by " + pixels + " pixels");
    }

    // JavaScript Executor - Scroll to bottom
    public void scrollToBottom() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        System.out.println("Scrolled to bottom");
    }

    // JavaScript Executor - Scroll to top
    public void scrollToTop() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollTo(0, 0)");

        System.out.println("Scrolled to top");
    }

    // Retrieve current scroll position
    public long getScrollPosition() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        return ((Number) js.executeScript("return window.scrollY")).longValue();
    }

    // Wait for additional products to load
    public void waitForMoreProducts(int initialCount) {

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(products, initialCount));
    }
}
