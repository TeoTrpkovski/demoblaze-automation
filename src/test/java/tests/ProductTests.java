package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import utils.DriverManager;

public class ProductTests extends BaseTest {

    @Test(groups = "smoke")
    public void testAddProductToCart() {

        HomePage homePage =
                new HomePage(DriverManager.getDriver());

        ProductPage productPage =
                new ProductPage(DriverManager.getDriver());

        CartPage cartPage =
                new CartPage(DriverManager.getDriver());

        homePage.clickProduct("Samsung galaxy s6");

        productPage.clickAddToCart();

        String alert = productPage.handleAlert();

        Assert.assertTrue(alert.contains("Product added"));

        homePage.goToCart();

        Assert.assertTrue(cartPage.getCartItemsCount() > 0);
    }

    @Test(groups = "regression")
    public void testProductPriceDisplay() {

        HomePage homePage =
                new HomePage(DriverManager.getDriver());

        ProductPage productPage =
                new ProductPage(DriverManager.getDriver());

        homePage.clickProduct("Samsung galaxy s6");

        Assert.assertFalse(productPage.getProductPrice().isEmpty());
    }
}