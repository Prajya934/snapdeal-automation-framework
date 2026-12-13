
package com.prajwal.snapdeal.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomePageTest {

    public static void main(String[] args) {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Maximize browser window
        driver.manage().window().maximize();

        // Open Snapdeal website
        driver.get("https://www.snapdeal.com/");

        // Get website title
        System.out.println(driver.getTitle());

        // Get current URL
        System.out.println(driver.getCurrentUrl());

    }
}
