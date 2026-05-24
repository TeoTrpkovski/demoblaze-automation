package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupLoginPage;
import utils.DriverManager;

public class SignupTests extends BaseTest {

    @Test(groups = "smoke")
    public void testSuccessfulSignup() {

        HomePage homePage =
                new HomePage(DriverManager.getDriver());

        SignupLoginPage signupPage =
                new SignupLoginPage(DriverManager.getDriver());

        String username =
                "user" + System.currentTimeMillis();

        homePage.openSignupModal();

        signupPage.signup(username, "Test123!");

        String alert =
                signupPage.handleSignupAlert();

        Assert.assertTrue(alert.contains("Sign up successful"));
    }

    @Test(groups = "regression")
    public void testSignupExistingUser() {

        HomePage homePage =
                new HomePage(DriverManager.getDriver());

        SignupLoginPage signupPage =
                new SignupLoginPage(DriverManager.getDriver());

        homePage.openSignupModal();

        signupPage.signup("testuser-92956", "Test123!");

        String alert =
                signupPage.handleSignupAlert();

        Assert.assertTrue(alert.contains("already exist"));
    }
}