package tests;

import model.RegisteredUserData;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import pages.SignupLoginPage;
import pages.TopMenuPage;
import url.BasicShopUrl;
import utils.PageTitleUtils;

import static org.assertj.core.api.Assertions.assertThat;

public class SignupLoginPageTest extends BaseTest {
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
    public void shouldRegisterNewUserSuccessfully() {
        RegisteredUserData user = new RegisteredUserData(
                "Test", "tescik111@example.com", "Test1234!",
                "Test", "Testowa", "ul. Testowa 123", "Canada",
                "Ontario", "Toronto", "M5H 2N2", "+14165550123"
        );

        topMenuPage.clickLoginButton();
        signupLoginPage.enterName(user);
        signupLoginPage.enterEmail(user);
        signupLoginPage.clickSignup();

        signupLoginPage.fillRequiredAccountDetails(user);
        signupLoginPage.submitAccount();

        Assertions.assertThat(signupLoginPage.isAccountCreatedVisible())
                .as("Checking the message 'Account Created!'")
                .isTrue();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            signupLoginPage.clickContinueAfterAccountCreated();
            signupLoginPage.deleteAccount();

            Assertions.assertThat(signupLoginPage.isAccountDeletedVisible())
                    .as("Checking the message 'Account Deleted!'")
                    .isTrue();
        }
    }
}
