package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import utils.DriverManager;

public class CheckoutTests extends BaseTest {

    @Test(groups = "smoke")
    public void testCompleteOrder() {

        HomePage homePage =
                new HomePage(DriverManager.getDriver());

        ProductPage productPage =
                new ProductPage(DriverManager.getDriver());

        CartPage cartPage =
                new CartPage(DriverManager.getDriver());

        homePage.clickProduct("Samsung galaxy s6");

        productPage.clickAddToCart();

        productPage.handleAlert();

        homePage.goToCart();

        cartPage.clickPlaceOrder();

        DriverManager.getDriver()
                .findElement(By.id("name"))
                .sendKeys("Teo");

        DriverManager.getDriver()
                .findElement(By.id("country"))
                .sendKeys("Macedonia");

        DriverManager.getDriver()
                .findElement(By.id("city"))
                .sendKeys("Skopje");

        DriverManager.getDriver()
                .findElement(By.id("card"))
                .sendKeys("123456");

        DriverManager.getDriver()
                .findElement(By.id("month"))
                .sendKeys("05");

        DriverManager.getDriver()
                .findElement(By.id("year"))
                .sendKeys("2026");

        DriverManager.getDriver()
                .findElement(By.xpath("//button[text()='Purchase']"))
                .click();

        String success =
                DriverManager.getDriver()
                        .findElement(By.cssSelector(".sweet-alert h2"))
                        .getText();

        Assert.assertEquals(success,
                "Thank you for your purchase!");
    }
}