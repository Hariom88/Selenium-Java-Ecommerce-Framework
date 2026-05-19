package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utils.Constants;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
    
    private ProductsPage productsPage;

    @BeforeMethod
    public void loginAndNavigateToProducts() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(Constants.VALID_USER, Constants.VALID_PASSWORD);
        productsPage = new ProductsPage(driver);
    }

    @Test(priority = 1)
    public void testAddProductToCart() {
        productsPage.addFirstProductToCart();
        Assert.assertEquals(productsPage.getCartItemCount(), 1, "Cart item count should be 1");
        
        productsPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isProductInCart(), "Product is not in the cart");
    }
    
    @Test(priority = 2)
    public void testRemoveProductFromCart() {
        productsPage.addFirstProductToCart();
        Assert.assertEquals(productsPage.getCartItemCount(), 1, "Cart item count should be 1");
        
        productsPage.removeFirstProductFromCart();
        Assert.assertEquals(productsPage.getCartItemCount(), 0, "Cart item count should be 0");
    }

    @Test(priority = 3)
    public void testCheckoutWorkflow() {
        productsPage.addFirstProductToCart();
        productsPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterShippingDetails("John", "Doe", "12345");
        checkoutPage.finishCheckout();

        String completeMessage = checkoutPage.getOrderCompleteMessage();
        Assert.assertEquals(completeMessage, "Thank you for your order!", "Order complete message is incorrect");
    }
}
