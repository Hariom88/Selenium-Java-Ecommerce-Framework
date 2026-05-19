package com.saucedemo.pages;

import com.saucedemo.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckoutPage {
    private WebDriver driver;

    // Locators
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By completeMessage = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterShippingDetails(String firstName, String lastName, String postalCode) {
        WaitUtils.waitForElementToBeVisible(driver, firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(postalCodeField).sendKeys(postalCode);
        WaitUtils.waitForElementToBeClickable(driver, continueButton).submit();
    }

    public void finishCheckout() {
        WebElement btn = WaitUtils.waitForElementToBeClickable(driver, finishButton);
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", btn);
    }

    public String getOrderCompleteMessage() {
        return WaitUtils.waitForElementToBeVisible(driver, completeMessage).getText();
    }
}
