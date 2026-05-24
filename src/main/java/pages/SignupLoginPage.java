package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitHelper;

public class SignupLoginPage {

    private WebDriver driver;
    private WaitHelper wait;

    public SignupLoginPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WaitHelper(driver);
    }

    // Signup
    private By signupUsernameField = By.id("sign-username");
    private By signupPasswordField = By.id("sign-password");

    private By signupSubmitButton =
            By.cssSelector("#signInModal .btn-primary");

    // Login
    private By loginUsernameField = By.id("loginusername");
    private By loginPasswordField = By.id("loginpassword");

    private By loginSubmitButton =
            By.cssSelector("#logInModal .btn-primary");

    public void signup(String username, String password) {

        wait.waitForElementVisible(signupUsernameField)
                .sendKeys(username);

        driver.findElement(signupPasswordField)
                .sendKeys(password);

        driver.findElement(signupSubmitButton)
                .click();
    }

    public void login(String username, String password) {

        wait.waitForElementVisible(loginUsernameField)
                .sendKeys(username);

        driver.findElement(loginPasswordField)
                .sendKeys(password);

        driver.findElement(loginSubmitButton)
                .click();
    }

    public String handleSignupAlert() {

        String text = wait.waitForAlert().getText();

        driver.switchTo().alert().accept();

        return text;
    }
}