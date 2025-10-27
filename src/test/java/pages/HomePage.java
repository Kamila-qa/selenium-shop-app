package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

public class HomePage extends BasePage{

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = ".fc-button-label")
    WebElement acceptCookiesButton;

    @FindBy(css = ".features_items .productinfo p")
    List<WebElement> productsNames;

    public void clickAcceptCookiesButton() {
        acceptCookiesButton.click();
    }

    public List<String> getProductsNames() {
        return productsNames.stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }
}
