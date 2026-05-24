package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitHelper;

public class HomePage {

    private WebDriver driver;
    private WaitHelper wait;

    public HomePage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WaitHelper(driver);
    }

    private By signupButton = By.id("signin2");
    private By loginButton = By.id("login2");
    private By cartLink = By.id("cartur");

    public void clickCategory(String category) {

        By categoryLocator =
                By.xpath("//a[text()='" + category + "']");

        wait.waitForElementClickable(categoryLocator).click();
    }

    public void clickProduct(String productName) {

        By productLocator =
                By.xpath("//a[text()='" + productName + "']");

        wait.waitForElementClickable(productLocator).click();
    }

    public void openSignupModal() {
        wait.waitForElementClickable(signupButton).click();
    }

    public void openLoginModal() {
        wait.waitForElementClickable(loginButton).click();
    }

    public void goToCart() {
        wait.waitForElementClickable(cartLink).click();
    }
}