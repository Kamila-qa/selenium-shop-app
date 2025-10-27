package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CartPage extends BasePage{

    @FindBy(css = "tr[id^='product-'] h4")
    private List<WebElement> productNames;

    @FindBy(css = ".check_out")
    private WebElement proceedToCheckoutButton;

    @FindBy(css = ".modal-body p")
    private WebElement loginRequiredMessage;

    @FindBy(css = ".modal-body a")
    private WebElement registerLoginLink;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void proceedToCheckout() {
        wait.until(ExpectedConditions.visibilityOf(proceedToCheckoutButton));
        proceedToCheckoutButton.click();
    }

    public boolean isProductInCart(String expectedName) {
        wait.until(ExpectedConditions.visibilityOf(productNames.get(0)));
        return productNames.stream()
                .anyMatch(element -> element.getText().equalsIgnoreCase(expectedName));
    }

    public boolean containsLinkToLogin() {
        return registerLoginLink.getAttribute("href").contains("/login");
    }

    public boolean isErrorMessageCorrect() {
        return loginRequiredMessage.getText().trim().equals("Register / Login to checkout");
    }
}
