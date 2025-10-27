package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.*;
import url.BasicShopUrl;
import utils.PageTitleUtils;

import static org.assertj.core.api.Assertions.assertThat;

public class CartPageTest extends BaseTest{

    private HomePage homePage;
    private TopMenuPage topMenuPage;
    private ProductsListPage productsListPage;
    private CartPage cartPage;

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.get(BasicShopUrl.BASE_URL);
        assertThat(driver.getTitle()).isEqualTo(PageTitleUtils.HOME_PAGE_TITLE);

        homePage = new HomePage(driver);
        topMenuPage = new TopMenuPage(driver);
        productsListPage = new ProductsListPage(driver);
        cartPage = new CartPage(driver);
        homePage.clickAcceptCookiesButton();
    }

    @Test
    public void shouldAddProductToCartAndVerifyIt() {

        topMenuPage.clickProductsButton();

        String expectedProductName = productsListPage.getProductsNames().get(0);
        productsListPage.addFirstProductToCart();
        productsListPage.clickViewCart();

        assertThat(cartPage.isProductInCart(expectedProductName))
                .as("Checking whether the product in the cart matches the one added")
                .isTrue();
    }

    @Test
    public void shouldShowErrorWithLinkWhenAddingProductWithoutLogin() {

        topMenuPage.clickProductsButton();
        productsListPage.addFirstProductToCart();
        productsListPage.clickViewCart();
        cartPage.proceedToCheckout();

        assertThat(cartPage.isErrorMessageCorrect() || cartPage.containsLinkToLogin())
                .as("The user should receive a login prompt with a link to the login page")
                .isTrue();
    }
}
