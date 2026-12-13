

package com.prajwal.snapdeal.hooks;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.utils.ConfigReader;
import com.prajwal.snapdeal.utils.ScreenshotUtils;

public class Hooks {

    private static final ThreadLocal<BaseTest> session = new ThreadLocal<>();

    @Before
    public void setUp(Scenario scenario) {

        System.out.println("========================================");

        System.out.println("SCENARIO STARTED: " + scenario.getName());

        BaseTest baseTest = new BaseTest();

        session.set(baseTest);

        baseTest.setUp();

        System.out.println("Cucumber browser initialized successfully!");
    }

    // Provide WebDriver to Step Definitions
    public static WebDriver getDriver() {

        return session.get().getDriver();
    }

    // Provide explicit wait to Step Definitions
    public static WebDriverWait getWait() {

        int explicitWait = ConfigReader.getIntProperty("explicitWait");

        return new WebDriverWait(getDriver(), Duration.ofSeconds(explicitWait));
    }

    @After
    public void tearDown(Scenario scenario) throws InterruptedException {

        BaseTest baseTest = session.get();

        try {

            System.out.println("Scenario Name: " + scenario.getName());

            System.out.println("Scenario Status: " + scenario.getStatus());

            // Capture screenshot if scenario fails
            if (scenario.isFailed() && baseTest != null && baseTest.getDriver() != null) {

                try {

                    String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");

                    String screenshotPath = ScreenshotUtils.captureScreenshot(baseTest.getDriver(), scenarioName);

                    byte[] screenshot = Files.readAllBytes(Path.of(screenshotPath));

                    scenario.attach(screenshot, "image/png", "Failure Screenshot");

                    System.out.println("Screenshot attached to Cucumber report!");

                } catch (Exception e) {

                    System.out.println("Screenshot capture failed: " + e.getMessage());
                }
            }

        } finally {

            try {

                if (baseTest != null) {

                    baseTest.tearDown();
                }

            } finally {

                session.remove();
            }

            System.out.println("SCENARIO COMPLETED");

            System.out.println("========================================");
        }
    }
}
