
package com.prajwal.snapdeal.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static String captureScreenshot(WebDriver driver, String testName) throws IOException {

        // Generate timestamp
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS"));

        // Read screenshot folder from configuration
        String screenshotPath = ConfigReader.getProperty("screenshotPath");

        File folder = new File(screenshotPath);

        // Create screenshot directory
        Files.createDirectories(folder.toPath());

        // Generate screenshot filename
        String fileName = testName + "_" + timestamp + ".png";

        File destination = new File(folder, fileName);

        // Capture screenshot
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Save screenshot
        Files.copy(source.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Screenshot captured successfully!");

        System.out.println("Screenshot Path: " + destination.getAbsolutePath());

        return destination.getAbsolutePath();
    }
}
