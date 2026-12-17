package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductsPage extends BaseTest {

    public ProductsPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement productsPageTitle;

    @FindBy(className = "product_sort_container")
    public WebElement productSort;

    @FindBy(id="react-burger-menu-btn")
    public WebElement hamburgerButton;

    @FindBy(id = "react-burger-cross-btn")
    public WebElement hamburgerCloseButton;

    @FindBy(className = "bm-menu-wrap")
    public WebElement hamburgerMenu;

    @FindBy(id="inventory_sidebar_link")
    public WebElement allItemsButton;

    @FindBy(id="about_sidebar_link")
    public WebElement aboutButton;

    @FindBy(id="logout_sidebar_link")
    public WebElement logoutButton;

    @FindBy(id="reset_sidebar_link")
    public WebElement resetAppStateButton;

    @FindBy(tagName = "option")
    public List<WebElement> sortingOptions;

    @FindBy(className = "inventory_item_price")
    public List<WebElement> itemPrice;

    @FindBy(className = "inventory_item_name")
    public List<WebElement> itemName;

    @FindBy(css = ".pricebar button")
    public List<WebElement> itemButton;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    public WebElement addToCartSLBackpack;

    @FindBy(className = "shopping_cart_link")
    public WebElement shoppingCartButton;

    @FindBy(linkText = "X")
    public WebElement saucelabsXButton;

    @FindBy(linkText = "Facebook")
    public WebElement saucelabsFacebookButton;

    @FindBy(linkText = "LinkedIn")
    public WebElement saucelabsLinkedInButton;

    @FindBy(className = "inventory_item")
    public List<WebElement> inventoryItems;

    @FindBy(id="dynamic_catalog_sidebar_link")
    public WebElement hamburgerMenuDynamicCatalogButton;

    @FindBy(id="dynamic_catalog_lazy_load_link")
    public WebElement hamburgerMenuLazyLoadButton;

    @FindBy(id = "dynamic_catalog_spinner_link")
    public WebElement spinnerButton;

    @FindBy(id = "dynamic_catalog_slider_link")
    public WebElement sliderButton;

    // Actions -----------------------------------------------

    public void clickOnHamburgerButton(){
        hamburgerButton.click();
    }

    public void clickOnHamburgerCloseButton(){
        hamburgerCloseButton.click();
    }

    public void clickOnAllItemsButton(){
        allItemsButton.click();
    }

    public void clickOnAboutButton(){
        aboutButton.click();
    }

    public void clickOnLogoutButton(){
        logoutButton.click();
    }

    public void clickOnResetAppStateButton(){
        resetAppStateButton.click();
    }

    public void clickOnaddToCartSLBackpackButton(){
        addToCartSLBackpack.click();
    }

    public void clickOnSortProducts(String sortType){
        for(int i=0; i<sortingOptions.size(); i++){
            if(sortingOptions.get(i).getText().equals(sortType)){
                sortingOptions.get(i).click();
                break;
            }
        }
    }

    public void clickOnProduct(String productName){
        for(int i=0; i<itemName.size(); i++){
            if(itemName.get(i).getText().equals(productName)){
                itemName.get(i).click();
                break;
            }
        }
    }

    public void clickOnShoppingCartButton(){
        shoppingCartButton.click();
    }

    public void clickOnSaucelabsXButton(){
        saucelabsXButton.click();
    }

    public void clickOnSaucelabsFacebookButton(){
        saucelabsFacebookButton.click();
    }

    public void clickOnSaucelabsLinkedInButton(){
        saucelabsLinkedInButton.click();
    }

    public void clickOnAddToCartButton(int product){
        itemButton.get(product).click();
    }

    public void clickOnDynamicCatalogButton(){
        hamburgerMenuDynamicCatalogButton.click();
    }

    public void clickOnLazyLoadButton(){
        hamburgerMenuLazyLoadButton.click();
    }

    public void clickOnSpinnerButton(){
        spinnerButton.click();
    }

    public void clickOnSliderButton(){
        sliderButton.click();
    }

    public double calculateCartTotalPrice(int numOfItems){
        double cartTotalPrice = 0;

        for(int i=0; i<numOfItems; i++){
            clickOnAddToCartButton(i);
            String itemStringPrice = itemPrice.get(i).getText();
            cartTotalPrice += Double.parseDouble(itemStringPrice.replace("$", "").trim());
        }

        return cartTotalPrice;
    }
}
