package com.saucedemo.pages;

import com.saucedemo.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {
    private WebDriver driver;

    // Locators
    private By checkoutButton = By.id("checkout");
    private By cartItem = By.className("cart_item");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isProductInCart() {
        try {
            WaitUtils.waitForElementToBeVisible(driver, cartItem);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void proceedToCheckout() {
        WebElement btn = WaitUtils.waitForElementToBeClickable(driver, checkoutButton);
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", btn);
    }
}
