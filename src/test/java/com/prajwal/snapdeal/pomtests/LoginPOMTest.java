
package com.prajwal.snapdeal.pomtests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.prajwal.snapdeal.base.BaseTest;
import com.prajwal.snapdeal.pages.HomePage;
import com.prajwal.snapdeal.pages.LoginPage;

public class LoginPOMTest extends BaseTest {

    HomePage homePage;
    LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void initializePages() {

        homePage = new HomePage(driver, wait);

        loginPage = new LoginPage(driver, wait);

        homePage.waitForHomePage();

        loginPage.openLoginPopup();

        System.out.println("Login Page initialized successfully!");
    }

    // Test 1: Verify Login popup
    @Test(priority = 1, groups = {"smoke", "regression"})
    public void verifyLoginPopup() {

        Assert.assertTrue(loginPage.isLoginInputDisplayed(), "Login popup input is not visible");

        System.out.println("Login Popup Test: PASSED");
    }

    // Test 2: Verify Login form elements
    @Test(priority = 2, groups = {"sanity", "regression"})
    public void verifyLoginFormElements() {

        SoftAssert soft = new SoftAssert();

        soft.assertTrue(loginPage.isLoginInputDisplayed(), "Login input is not visible");

        soft.assertTrue(loginPage.isLoginInputEnabled(), "Login input is disabled");

        soft.assertTrue(loginPage.isContinueButtonDisplayed(), "Continue button is not visible");

        soft.assertAll();

        System.out.println("Login Form Elements Test: PASSED");
    }

    // Test 3: Verify Login input
    @Test(priority = 3, groups = {"regression"})
    public void verifyLoginInput() {

        String testEmail = "qa.test@example.com";

        loginPage.enterLoginDetails(testEmail);

        String actualValue = loginPage.getLoginInputValue();

        System.out.println("Entered Value: " + actualValue);

        Assert.assertEquals(actualValue, testEmail, "Login input value mismatch");

        System.out.println("Login Input Test: PASSED");
    }
}
