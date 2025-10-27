package pages;

import model.RegisteredUserData;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class SignupLoginPage extends BasePage{

    @FindBy(xpath = "//a[contains(text(),'Signup / Login')]")
    private WebElement signupLoginLink;

    @FindBy(css = "input[data-qa='signup-name']")
    private WebElement nameInput;

    @FindBy(css = "input[data-qa='signup-email']")
    private WebElement emailInput;

    @FindBy(css = "button[data-qa='signup-button']")
    private WebElement signupButton;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "first_name")
    private WebElement firstNameInput;

    @FindBy(id = "last_name")
    private WebElement lastNameInput;

    @FindBy(id = "address1")
    private WebElement addressInput;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    @FindBy(id = "state")
    private WebElement stateInput;

    @FindBy(id = "city")
    private WebElement cityInput;

    @FindBy(id = "zipcode")
    private WebElement zipcodeInput;

    @FindBy(id = "mobile_number")
    private WebElement mobileInput;

    @FindBy(css = "button[data-qa='create-account']")
    private WebElement createAccountButton;

    @FindBy(css = "h2[data-qa='account-created']")
    private WebElement accountCreatedMessage;

    @FindBy(css = "a[data-qa='continue-button']")
    private WebElement continueButton;

    @FindBy(css = "a[href='/delete_account']")
    private WebElement deleteAccountLink;

    @FindBy(css = "h2[data-qa='account-deleted']")
    private WebElement accountDeletedMessage;

    @FindBy(css = "input[data-qa='login-email']")
    private WebElement emailLogin;

    @FindBy(css = "input[data-qa='login-password']")
    private WebElement passwordLogin;

    @FindBy(css = "button[data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(css = ".signup-form .error")
    private WebElement errorMessage;

    @FindBy(css = "form[action='/login'] p")
    private WebElement loginErrorMessage;

    public SignupLoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterName(RegisteredUserData user) {
        nameInput.sendKeys(user.name);
    }

    public void enterName(String name) {
        nameInput.sendKeys(name);
    }

    public void enterEmail(RegisteredUserData user) {
        emailInput.sendKeys(user.email);
    }

    public void clickSignup() {
        wait.until(ExpectedConditions.elementToBeClickable(signupButton));
        signupButton.click();
    }

    public void fillRequiredAccountDetails(RegisteredUserData user) {
        wait.until(ExpectedConditions.visibilityOf(passwordInput));
        passwordInput.sendKeys(user.password);
        firstNameInput.sendKeys(user.firstName);
        lastNameInput.sendKeys(user.lastName);
        addressInput.sendKeys(user.address);
        new Select(countryDropdown).selectByVisibleText(user.country);
        stateInput.sendKeys(user.state);
        cityInput.sendKeys(user.city);
        zipcodeInput.sendKeys(user.zipcode);
        mobileInput.sendKeys(user.mobile);
    }

    public void submitAccount() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createAccountButton);
        createAccountButton.click();
    }

    public boolean isAccountCreatedVisible() {
        return isElementVisible(accountCreatedMessage);
    }

    public void clickContinueAfterAccountCreated() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        continueButton.click();
    }

    public void deleteAccount() {
        deleteAccountLink.click();
    }

    public boolean isAccountDeletedVisible() {
        return isElementVisible(accountDeletedMessage);
    }

    public void enterEmail(String email) {
        emailLogin.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordLogin.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public void leaveEmailEmpty() {
        emailInput.clear();
    }

    public String getErrorMessage() {
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].validationMessage;", emailInput);
    }

    public String getLoginErrorMessage() {
        wait.until(ExpectedConditions.visibilityOf(loginErrorMessage));
        return loginErrorMessage.getText();
    }
}
