
package com.prajwal.snapdeal.listeners;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Base64;

import org.openqa.selenium.WebDriver;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.utils.ScreenshotUtils;
import com.prajwal.snapdeal.utils.ConfigReader;
import com.prajwal.snapdeal.reports.ExtentReportManager;

public class TestListener implements ITestListener {

    private ExtentReports extent;

    // Create individual test entry in report
    private ExtentTest getReportTest(ITestResult result) {

        ExtentTest test = (ExtentTest) result.getAttribute("extentTest");

        if (test == null) {

            String testName = result.getName();

            if (result.getParameters().length > 0) {

                testName = testName + " " + Arrays.toString(result.getParameters());
            }

            test = extent.createTest(testName);

            test.assignAuthor("Prajwal Gunjal");

            // Read browser from configuration
            test.assignDevice(ConfigReader.getProperty("browser"));

            String[] groups = result.getMethod().getGroups();

            if (groups.length > 0) {

                test.assignCategory(groups);
            }

            result.setAttribute("extentTest", test);
        }

        return test;
    }

    @Override
    public void onStart(ITestContext context) {

        extent = ExtentReportManager.getReport();

        System.out.println("========================================");

        System.out.println("TEST EXECUTION STARTED");

        System.out.println("Test Name: " + context.getName());

        System.out.println("========================================");
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest test = getReportTest(result);

        test.info("Test execution started");

        System.out.println("----------------------------------------");

        System.out.println("TEST STARTED: " + result.getName());

        System.out.println("----------------------------------------");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTest test = getReportTest(result);

        test.pass("Test executed successfully");

        System.out.println("TEST PASSED: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest test = getReportTest(result);

        System.out.println("TEST FAILED: " + result.getName());

        System.out.println("Failure Reason: " + result.getThrowable());

        if (result.getThrowable() != null) {

            test.fail(result.getThrowable());

        } else {

            test.fail("Test execution failed");
        }

        try {

            Object testInstance = result.getInstance();

            if (testInstance instanceof BaseTest) {

                BaseTest baseTest = (BaseTest) testInstance;

                WebDriver driver = baseTest.getDriver();

                if (driver != null) {

                    // Capture screenshot
                    String screenshotPath = ScreenshotUtils.captureScreenshot(driver, result.getName());

                    result.setAttribute("screenshotPath", screenshotPath);

                    // Convert screenshot into Base64
                    byte[] screenshotBytes = Files.readAllBytes(Path.of(screenshotPath));

                    String base64Screenshot = Base64.getEncoder().encodeToString(screenshotBytes);

                    // Embed screenshot in HTML report
                    test.addScreenCaptureFromBase64String(base64Screenshot);

                    System.out.println("Screenshot attached to Extent Report!");

                } else {

                    test.info("Screenshot unavailable: WebDriver is null");
                }

            } else {

                test.info("Screenshot unavailable: Test does not extend BaseTest");
            }

        } catch (Exception e) {

            System.out.println("Screenshot attachment failed: " + e.getMessage());

            test.info("Screenshot attachment failed: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest test = getReportTest(result);

        if (result.getThrowable() != null) {

            test.skip(result.getThrowable());

        } else {

            test.skip("Test execution skipped");
        }

        System.out.println("TEST SKIPPED: " + result.getName());

        System.out.println("Skip Reason: " + result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {

        int passed = context.getPassedTests().size();

        int failed = context.getFailedTests().size();

        int skipped = context.getSkippedTests().size();

        int total = passed + failed + skipped;

        System.out.println("========================================");

        System.out.println("FINAL TEST EXECUTION SUMMARY");

        System.out.println("Total Tests: " + total);

        System.out.println("Passed Tests: " + passed);

        System.out.println("Failed Tests: " + failed);

        System.out.println("Skipped Tests: " + skipped);

        System.out.println("========================================");

        // Generate final HTML report
        extent.flush();

        System.out.println("Extent Report generated successfully!");

        // Read report location from configuration
        System.out.println("Report Location: " + ConfigReader.getProperty("reportPath"));

        System.out.println("TEST EXECUTION COMPLETED");
    }
}
