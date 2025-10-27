package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import pages.SignupLoginPage;
import pages.TopMenuPage;
import url.BasicShopUrl;
import utils.PageTitleUtils;

import static org.assertj.core.api.Assertions.assertThat;

public class NegativeSignupLoginPageTest extends BaseTest{

    private HomePage homePage;
    private TopMenuPage topMenuPage;
    private SignupLoginPage signupLoginPage;

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.get(BasicShopUrl.BASE_URL);
        assertThat(driver.getTitle()).isEqualTo(PageTitleUtils.HOME_PAGE_TITLE);

        homePage = new HomePage(driver);
        topMenuPage = new TopMenuPage(driver);
        signupLoginPage = new SignupLoginPage(driver);
        homePage.clickAcceptCookiesButton();
    }

    @Test
    public void shouldShowErrorWhenEmailIsEmpty() {

        topMenuPage.clickLoginButton();
        signupLoginPage.enterName("Test");
        signupLoginPage.leaveEmailEmpty();
        signupLoginPage.clickSignup();

        assertThat(signupLoginPage.getErrorMessage())
                .as("Checking the error message when the email field is empty")
                .isEqualTo("Wypełnij to pole.");
    }

    @Test
    public void shouldShowErrorForInvalidCredentials() {

        topMenuPage.clickLoginButton();
        topMenuPage.loginAsExistingUser("test@example.com", "Test123");

        assertThat(signupLoginPage.getLoginErrorMessage())
                .as("Checking the error message when the login and password do not exist")
                .isEqualTo("Your email or password is incorrect!");
    }
}
