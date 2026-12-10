package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends BaseTest {

    public CartPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="react-burger-menu-btn")
    public WebElement hamburgerButton;

    @FindBy(id="inventory_sidebar_link")
    public WebElement allItemsButton;

    @FindBy(id="checkout")
    public WebElement checkoutButton;

    @FindBy(className = "inventory_item_name")
    public WebElement singleItemInCart;

    @FindBy(className = "shopping_cart_link")
    public WebElement shoppingCartButton;

    @FindBy(id="continue-shopping")
    public WebElement continueShoppingButton;

    @FindBy(className = "cart_item")
    public List<WebElement> itemsInCart;

    @FindBy(css = ".item_pricebar button")
    public List<WebElement> removeFromCartButtons;

    @FindBy(id="reset_sidebar_link")
    public WebElement resetAppStateButton;

    @FindBy(className = "inventory_item_name")
    public List<WebElement> itemName;

    @FindBy(className = "inventory_item_price")
    public WebElement itemPrice;

    @FindBy(className = "cart_quantity")
    public WebElement itemQuantity;

    @FindBy(className = "title")
    public WebElement cartPageTitle;

    // Actions -----------------------------------------------------

    public void clickOnHamburgerButton(){
        hamburgerButton.click();
    }

    public void clickOnAllItemsButton(){
        allItemsButton.click();
    }

    public void clickOnContinueShoppingButton(){
        continueShoppingButton.click();
    }

    public void clickOnCheckoutButton(){
        checkoutButton.click();
    }

    public void clickOnItemInCart(){singleItemInCart.click();}

    public void clickOnRemoveFromCartButton(int num){
        removeFromCartButtons.get(num).click();
    }

    public void clickOnResetAppStateButton(){
        resetAppStateButton.click();
    }


}
