package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutCompletePage extends BaseTest {
    public CheckoutCompletePage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement checkoutCompletePageTitle;

    @FindBy(className = "complete-header")
    public WebElement checkoutCompleteMessage;

    @FindBy(id = "back-to-products")
    public WebElement checkoutCompleteBackToProductsButton;

    @FindBy(id = "generate-pdf-order")
    public WebElement checkoutCompleteGeneratePDFButton;

    @FindBy(className = "shopping_cart_link")
    public WebElement checkoutCompleteCartButton;

    // Actions -----------------------------------------------------

    public void clickOnBackToProductsButton(){
        checkoutCompleteBackToProductsButton.click();
    }

    public void clickOnGeneratePDFButton(){
        checkoutCompleteGeneratePDFButton.click();
    }

    public void clickOnCartButton(){
        checkoutCompleteCartButton.click();
    }
}
