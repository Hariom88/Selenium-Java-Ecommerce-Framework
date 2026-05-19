package com.saucedemo.pages;

import com.saucedemo.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class ProductsPage {
    private WebDriver driver;

    // Locators
    private By title = By.cssSelector(".title");
    private By addToCartButtons = By.cssSelector("button[data-test^='add-to-cart']");
    private By removeButtons = By.cssSelector("button[data-test^='remove']");
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartIcon = By.className("shopping_cart_link");
    private By menuButton = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link");
    private By inventoryItem = By.className("inventory_item");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return WaitUtils.waitForElementToBeVisible(driver, title).getText();
    }

    public void addFirstProductToCart() {
        WebElement addBtn = WaitUtils.waitForElementToBeClickable(driver, addToCartButtons);
        addBtn.click();
    }

    public void removeFirstProductFromCart() {
        WebElement removeBtn = WaitUtils.waitForElementToBeClickable(driver, removeButtons);
        removeBtn.click();
    }

    public int getCartItemCount() {
        try {
            String count = driver.findElement(cartBadge).getText();
            return Integer.parseInt(count);
        } catch (Exception e) {
            return 0; // badge doesn't exist when 0 items
        }
    }

    public void goToCart() {
        WebElement icon = WaitUtils.waitForElementToBeClickable(driver, cartIcon);
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", icon);
    }

    public void logout() {
        WaitUtils.waitForElementToBeClickable(driver, menuButton).click();
        try {
            Thread.sleep(1000); // Wait for the menu animation to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        WaitUtils.waitForElementToBeClickable(driver, logoutLink).click();
    }
}
