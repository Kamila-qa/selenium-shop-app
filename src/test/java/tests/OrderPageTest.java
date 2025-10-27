package tests;

import model.PaymentDetailsData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.*;
import url.BasicShopUrl;
import utils.PageTitleUtils;

import static org.assertj.core.api.Assertions.assertThat;

public class OrderPageTest extends BaseTest {
    private HomePage homePage;
    private TopMenuPage topMenuPage;
    private SignupLoginPage signupLoginPage;
    private CartPage cartPage;
    private OrderPage orderPage;
    private ProductsListPage productsListPage;

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.get(BasicShopUrl.BASE_URL);
        assertThat(driver.getTitle()).isEqualTo(PageTitleUtils.HOME_PAGE_TITLE);

        homePage = new HomePage(driver);
        topMenuPage = new TopMenuPage(driver);
        signupLoginPage = new SignupLoginPage(driver);
        cartPage = new CartPage(driver);
        productsListPage = new ProductsListPage(driver);
        orderPage = new OrderPage(driver);
        homePage.clickAcceptCookiesButton();
    }

    @Test
    public void shouldPlaceOrderSuccessfully() {
        PaymentDetailsData paymentDetails = new PaymentDetailsData(
                "Test User", "4111111111111111", "123", "12", "2025"
        );
        topMenuPage.loginAsExistingUser("tescik112@example.com", "Test1234!");

        topMenuPage.clickProductsButton();
        productsListPage.addFirstProductToCart();
        productsListPage.clickViewCart();

        cartPage.proceedToCheckout();
        orderPage.enterComment("Please deliver quickly");
        orderPage.placeOrder();

        orderPage.fillPaymentDetails(paymentDetails);
        orderPage.confirmPayment();

        assertThat(orderPage.isOrderConfirmed())
                .as("Checking the order confirmation message")
                .isTrue();
    }

    @Test
    public void invalidCardNumber() {
        PaymentDetailsData paymentDetails = new PaymentDetailsData(
                "Test User", "", "123", "12", "2025"
        );
        topMenuPage.loginAsExistingUser("tescik112@example.com", "Test1234!");

        topMenuPage.clickProductsButton();
        productsListPage.addFirstProductToCart();
        productsListPage.clickViewCart();

        cartPage.proceedToCheckout();
        orderPage.enterComment("Payment test with incorrect card number");
        orderPage.placeOrder();

        orderPage.fillPaymentDetails(paymentDetails);
        orderPage.confirmPayment();

        assertThat(orderPage.getCardNumberErrorMessage())
                .as("Checking the error message when the email field is empty")
                .isEqualTo("Wypełnij to pole.");
    }
}
