package pages;

import model.PaymentDetailsData;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class OrderPage extends BasePage{

    @FindBy(css = "textarea[name='message']")
    private WebElement commentBox;

    @FindBy(css = "a[href='/payment']")
    private WebElement placeOrderButton;

    @FindBy(name = "name_on_card")
    private WebElement nameOnCardInput;

    @FindBy(name = "card_number")
    private WebElement cardNumberInput;

    @FindBy(name = "cvc")
    private WebElement cvcInput;

    @FindBy(name = "expiry_month")
    private WebElement expiryMonthInput;

    @FindBy(name = "expiry_year")
    private WebElement expiryYearInput;

    @FindBy(id = "submit")
    private WebElement payAndConfirmButton;

    @FindBy(css = "h2[data-qa='order-placed']")
    private WebElement successMessage;

    public OrderPage(WebDriver driver) {
        super(driver);
    }

    public void enterComment(String comment) {
        wait.until(ExpectedConditions.visibilityOf(commentBox));
        commentBox.sendKeys(comment);
    }

    public void placeOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton));
        placeOrderButton.click();
    }

    public void fillPaymentDetails(PaymentDetailsData paymentDetails) {
        nameOnCardInput.sendKeys(paymentDetails.name);
        cardNumberInput.sendKeys(paymentDetails.number);
        cvcInput.sendKeys(paymentDetails.cvc);
        expiryMonthInput.sendKeys(paymentDetails.month);
        expiryYearInput.sendKeys(paymentDetails.year);
    }

    public void confirmPayment() {
        wait.until(ExpectedConditions.elementToBeClickable(payAndConfirmButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", payAndConfirmButton);
        payAndConfirmButton.click();
    }

    public boolean isOrderConfirmed() {
        return isElementVisible(successMessage);
    }

    public String getCardNumberErrorMessage() {
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].validationMessage;", cardNumberInput);
    }
}
