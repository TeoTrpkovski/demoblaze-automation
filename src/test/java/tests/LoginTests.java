package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupLoginPage;
import utils.DriverManager;

public class LoginTests extends BaseTest {

    @Test(groups = "smoke")
    public void testSuccessfulLogin() {

        HomePage homePage =
                new HomePage(DriverManager.getDriver());

        SignupLoginPage loginPage =
                new SignupLoginPage(DriverManager.getDriver());

        homePage.openLoginModal();

        loginPage.login("testuser-92956", "Test123!");

        String welcome =
                DriverManager.getDriver()
                        .findElement(By.id("nameofuser"))
                        .getText();

        Assert.assertTrue(welcome.contains("Welcome"));
    }

    @Test(groups = "regression")
    public void testLoginInvalidCredentials() {

        HomePage homePage =
                new HomePage(DriverManager.getDriver());

        SignupLoginPage loginPage =
                new SignupLoginPage(DriverManager.getDriver());

        homePage.openLoginModal();

        loginPage.login("wronguser", "wrongpass");

        String alert =
                loginPage.handleSignupAlert();

        Assert.assertTrue(alert.contains("Wrong password")
                || alert.contains("User does not exist"));
    }
}