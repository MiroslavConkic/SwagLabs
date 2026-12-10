package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductDetailsPage extends BaseTest {

    public ProductDetailsPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "inventory_details_name")
    public WebElement productDetailsName;

    @FindBy(className = "inventory_details_price")
    public WebElement productDetailsPrice;

    @FindBy(css = ".inventory_details_img_container img")
    public WebElement productDetailsImage;

    @FindBy(id = "back-to-products")
    public WebElement backToProductsButton;

    @FindBy(className = "shopping_cart_link")
    public WebElement shoppingCartButton;

    @FindBy(css = ".inventory_details_desc_container button")
    public WebElement itemButton;


    // Actions --------------------------------------

    public void clickOnBackToProductsButton(){
        backToProductsButton.click();
    }

    public void clickOnAddToCartButton(){
        itemButton.click();
    }

    public void clickOnCartButton(){
        shoppingCartButton.click();
    }
}
