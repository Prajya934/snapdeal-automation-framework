
package com.prajwal.snapdeal.reports;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import com.prajwal.snapdeal.utils.ConfigReader;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static synchronized ExtentReports getReport() {

        if (extent == null) {

            // Read report path from configuration
            String reportPath = ConfigReader.getProperty("reportPath");

            File reportFile = new File(reportPath);

            File folder = reportFile.getAbsoluteFile().getParentFile();

            folder.mkdirs();

            // Initialize Spark Reporter
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

            spark.config().setDocumentTitle("Snapdeal Automation Report");

            spark.config().setReportName("Snapdeal Test Automation Framework");

            spark.config().setTheme(Theme.DARK);

            // Initialize ExtentReports
            extent = new ExtentReports();

            extent.attachReporter(spark);

            // Environment information
            extent.setSystemInfo("Project", "Snapdeal Automation Framework");

            extent.setSystemInfo("Automation Engineer", "Prajwal Gunjal");

            extent.setSystemInfo("Application", "Snapdeal");

            extent.setSystemInfo("Application URL", ConfigReader.getProperty("baseUrl"));

            extent.setSystemInfo("Browser", ConfigReader.getProperty("browser"));

            extent.setSystemInfo("Headless Mode", ConfigReader.getProperty("headless"));

            extent.setSystemInfo("Explicit Wait", ConfigReader.getProperty("explicitWait") + " seconds");

            extent.setSystemInfo("Operating System", System.getProperty("os.name"));

            extent.setSystemInfo("Java Version", System.getProperty("java.version"));

            extent.setSystemInfo("Language", "Java");

            extent.setSystemInfo("Automation Tool", "Selenium WebDriver");

            extent.setSystemInfo("Test Framework", "TestNG");

            extent.setSystemInfo("Build Tool", "Maven");

            extent.setSystemInfo("Design Pattern", "Page Object Model");

            System.out.println("Extent Report initialized successfully!");

            System.out.println("Report Path: " + reportFile.getAbsolutePath());
        }

        return extent;
    }
}
