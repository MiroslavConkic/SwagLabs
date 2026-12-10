package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutInformationPage extends BaseTest {
    public CheckoutInformationPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="first-name")
    public WebElement firstNameField;

    @FindBy(id="last-name")
    public WebElement lastNameField;

    @FindBy(id="postal-code")
    public WebElement postalCodeField;

    @FindBy(id="cancel")
    public WebElement cancelButton;

    @FindBy(id="continue")
    public WebElement continueButton;

    @FindBy(className = "title")
    public WebElement checkoutInfoPageTitle;

    @FindBy(css = ".error-message-container.error")
    public WebElement checkoutErrorMessage;

    @FindBy(className = "error-button")
    public WebElement checkoutCloseErrorButton;

    // Actions -------------------------------------------

    public void inputFirstName(String firstName){
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    public void inputLastName(String lastName){
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    public void inputPostalCode(String postalCode){
        postalCodeField.clear();
        postalCodeField.sendKeys(postalCode);
    }

    public void clickOnContinueButton(){
        continueButton.click();
    }

    public void clickOnCancelButton(){
        cancelButton.click();
    }

    public void clickOnCheckoutErrorMessage(){
        checkoutCloseErrorButton.click();
    }

}
