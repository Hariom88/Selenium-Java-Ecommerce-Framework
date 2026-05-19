package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utils.Constants;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(Constants.VALID_USER, Constants.VALID_PASSWORD);

        ProductsPage productsPage = new ProductsPage(driver);
        String actualTitle = productsPage.getTitle();
        Assert.assertEquals(actualTitle, "Products", "Title does not match");
    }

    @Test(priority = 2)
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(Constants.INVALID_USER, "wrong_password");

        String actualMessage = loginPage.getErrorMessage();
        Assert.assertEquals(actualMessage, Constants.LOGIN_ERROR_MESSAGE, "Error message does not match");
    }

    @Test(priority = 3)
    public void testLogout() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(Constants.VALID_USER, Constants.VALID_PASSWORD);

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.logout();

        // Verify we are back on login page by checking url
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"), "Logout failed");
    }
}
