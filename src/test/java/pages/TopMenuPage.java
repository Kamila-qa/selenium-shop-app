package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TopMenuPage extends BasePage{
    private SignupLoginPage signupLoginPage;

    public TopMenuPage(WebDriver driver) {
        super(driver);
        signupLoginPage = new SignupLoginPage(driver);
    }

    @FindBy(css = ".shop-menu .fa-lock")
    WebElement loginButton;
    @FindBy(css = "#header .shop-menu .navbar-nav .card_travel")
    WebElement productsButton;

    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }

    public void clickProductsButton() {
        wait.until(ExpectedConditions.elementToBeClickable(productsButton));
        productsButton.click();
    }

    public void loginAsExistingUser(String email, String password) {
        clickLoginButton();
        signupLoginPage.enterEmail(email);
        signupLoginPage.enterPassword(password);
        signupLoginPage.clickLoginButton();
    }
}
