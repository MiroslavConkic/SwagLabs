package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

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

    @FindBy(className = "inventory_item_name")
    public List<WebElement> checkoutItemName;

    @FindBy(className = "inventory_item_price")
    public List<WebElement> checkoutItemPrice;

    @FindBy(className = "summary_subtotal_label")
    public WebElement checkoutItemTotal;

    @FindBy(className = "summary_tax_label")
    public WebElement checkoutTax;

    @FindBy(className = "summary_total_label")
    public WebElement checkoutTotal;


    // Actions --------------------------------------------

    public void clickOnCancelCkeckoutOverviewButton(){
        cancelCheckoutOverviewButton.click();
    }

    public void clickOnFinishCheckoutOverviewButton(){
        finishCheckoutButton.click();
    }

    public double convertCheckoutItemTotalToDouble(){
        String checkoutItemTotalString = checkoutItemTotal.getText();
        Double checkoutItemTotal = Double.parseDouble(checkoutItemTotalString.replace("Item total: $", "").trim());
        return checkoutItemTotal;
    }

    public double convertCheckoutTaxToDouble(){
        String checkoutTaxString = checkoutTax.getText();
        Double checkoutTax = Double.parseDouble(checkoutTaxString.replace("Tax: $", "").trim());
        return checkoutTax;
    }

    public double convertCheckoutTotalToDouble(){
        String checkoutTotalString = checkoutTotal.getText();
        Double checkoutTotal = Double.parseDouble(checkoutTotalString.replace("Total: $", "").trim());
        return checkoutTotal;
    }

}
