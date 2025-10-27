package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class ProductsListPage extends BasePage{
    @FindBy(css = ".productinfo p")
    private List<WebElement> productNames;

    @FindBy(css = ".product-image-wrapper")
    private List<WebElement> productContainers;

    @FindBy(css = ".product-image-wrapper .product-overlay .add-to-cart")
    private List<WebElement> addToCartButtons;
    @FindBy(css = "#cartModal .modal-body a[href='/view_cart']")
    private WebElement viewCartButton;

    @FindBy(id = "search_product")
    private WebElement searchInput;

    @FindBy(id = "submit_search")
    private WebElement searchButton;

    public ProductsListPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getProductsNames() {
        wait.until(ExpectedConditions.visibilityOf(getFirstProduct()));
        return productNames.stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }

    public WebElement getFirstProduct() {
        return productContainers.get(0);
    }

    public void addFirstProductToCart() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getFirstProduct());
        Actions actions = new Actions(driver);
        WebElement product = productContainers.get(0);
        actions.moveToElement(product).perform();
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButtons.get(0)));
        addToCartButtons.get(0).click();
    }

    public void clickViewCart() {
        wait.until(ExpectedConditions.visibilityOf(viewCartButton));
        viewCartButton.click();
    }

    public void searchForProduct(String productName) {
        searchInput.clear();
        searchInput.sendKeys(productName);
        searchButton.click();
    }

    public boolean isProductInResults(String expectedName) {
        wait.until(ExpectedConditions.visibilityOf(productNames.get(0)));
        return productNames.stream()
                .anyMatch(element -> element.getText().contains(expectedName));
    }
}
