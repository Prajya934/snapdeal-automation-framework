
package com.prajwal.snapdeal.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import org.openqa.selenium.remote.RemoteWebDriver;

import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import com.prajwal.snapdeal.utils.ConfigReader;
import com.prajwal.snapdeal.utils.DriverManager;

public class BaseTest {

    protected WebDriver driver;

    protected WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        String browser = ConfigReader.getProperty("browser");

        String baseUrl = ConfigReader.getProperty("baseUrl");

        boolean headless = ConfigReader.getBooleanProperty("headless");

        boolean maximizeWindow = ConfigReader.getBooleanProperty("maximizeWindow");

        int explicitWait = ConfigReader.getIntProperty("explicitWait");

        switch (browser.toLowerCase()) {

        case "chrome":

            ChromeOptions chromeOptions = new ChromeOptions();

            if (headless) {

                chromeOptions.addArguments("--headless=new", "--window-size=1920,1080");
            }

            DriverManager.setDriver(new ChromeDriver(chromeOptions));

            break;

        case "firefox":

            FirefoxOptions firefoxOptions = new FirefoxOptions();

            if (headless) {

                firefoxOptions.addArguments("-headless");
            }

            DriverManager.setDriver(new FirefoxDriver(firefoxOptions));

            break;

        case "edge":

            EdgeOptions edgeOptions = new EdgeOptions();

            if (headless) {

                edgeOptions.addArguments("--headless=new", "--window-size=1920,1080");
            }

            DriverManager.setDriver(new EdgeDriver(edgeOptions));

            break;

        default:

            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        // Retrieve current thread's WebDriver
        driver = DriverManager.getDriver();

        // Maximize browser window
        if (maximizeWindow && !headless) {

            driver.manage().window().maximize();
        }

        // Open application
        driver.get(baseUrl);

        // Initialize explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));

        System.out.println("========================================");

        System.out.println("Browser: " + browser);

        System.out.println("Actual Browser: " + ((RemoteWebDriver) driver).getCapabilities().getBrowserName());

        System.out.println("Application URL: " + baseUrl);

        System.out.println("Headless Mode: " + headless);

        System.out.println("Explicit Wait: " + explicitWait + " seconds");

        System.out.println("Thread ID: " + Thread.currentThread().getId());

        System.out.println("Session ID: " + ((RemoteWebDriver) driver).getSessionId());

        System.out.println("Browser launched successfully!");

        System.out.println("========================================");
    }

    // Return current thread's WebDriver
    public WebDriver getDriver() {

        return DriverManager.getDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() throws InterruptedException {

        WebDriver currentDriver = DriverManager.getDriver();

        if (currentDriver != null) {

            try {

                int closeDelay = ConfigReader.getIntProperty("browserCloseDelay");

                System.out.println("Closing browser in " + closeDelay + " milliseconds...");

                Thread.sleep(closeDelay);

            } finally {

                try {

                    currentDriver.quit();

                    System.out.println("Browser closed successfully!");

                } finally {

                    // Remove ThreadLocal reference
                    DriverManager.unload();

                    driver = null;

                    wait = null;

                    System.out.println("ThreadLocal driver removed successfully!");

                    System.out.println("Completed Thread ID: " + Thread.currentThread().getId());
                }
            }
        }
    }
}
