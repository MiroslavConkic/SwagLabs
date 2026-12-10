package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverviewPage extends BaseTest {
    public CheckoutOverviewPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "finish")
    public WebElement finishCheckoutButton;

    @FindBy(className = "title")
    public WebElement checkoutOverviewPageTitle;

    @FindBy(id = "cancel")
    public WebElement cancelCheckoutOverviewButton;

    // Actions --------------------------------------------

    public void clickOnCancelCkeckoutOverviewButton(){
        cancelCheckoutOverviewButton.click();
    }

    public void clickOnFinishCheckoutOverviewButton(){
        finishCheckoutButton.click();
    }

}
