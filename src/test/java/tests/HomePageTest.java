package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import pages.TopMenuPage;
import url.BasicShopUrl;
import utils.PageTitleUtils;

import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

public class HomePageTest extends BaseTest{
    private HomePage homePage;
    private TopMenuPage topMenuPage;

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.get(BasicShopUrl.BASE_URL);
        assertThat(driver.getTitle()).isEqualTo(PageTitleUtils.HOME_PAGE_TITLE);

        homePage = new HomePage(driver);
        topMenuPage = new TopMenuPage(driver);
        homePage.clickAcceptCookiesButton();
    }

    @Test
    public void shouldSeeItemsOnBestsellersPage() {
        List<String> productNames = homePage.getProductsNames();

        List<String> productsWithEmptyName = productNames.stream()
                .filter(el -> el.isEmpty())
                .collect(Collectors.toList());

        assertThat(productsWithEmptyName).isEmpty();
    }
}
