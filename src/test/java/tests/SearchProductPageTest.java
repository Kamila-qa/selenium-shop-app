package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.*;
import url.BasicShopUrl;
import utils.PageTitleUtils;

import static org.assertj.core.api.Assertions.assertThat;

public class SearchProductPageTest extends BaseTest{
    private HomePage homePage;
    private TopMenuPage topMenuPage;
    private ProductsListPage productsListPage;

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.get(BasicShopUrl.BASE_URL);
        assertThat(driver.getTitle()).isEqualTo(PageTitleUtils.HOME_PAGE_TITLE);

        homePage = new HomePage(driver);
        topMenuPage = new TopMenuPage(driver);
        productsListPage = new ProductsListPage(driver);
        homePage.clickAcceptCookiesButton();
    }

    @Test
    public void shouldFindProductByName() {
        topMenuPage.clickProductsButton();
        productsListPage.searchForProduct("Dress");

        assertThat(productsListPage.isProductInResults("Dress"))
                .as("Checking if the product 'Dress' appears in the search results")
                .isTrue();
    }
}
