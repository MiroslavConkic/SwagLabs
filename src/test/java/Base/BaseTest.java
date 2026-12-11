package Base;

import Pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    public String[] usernames = {
            "standard_user", //0
            "locked_out_user", //1
            "problem_user", //2
            "performance_glitch_user", //3
            "error_user", //4
            "visual_user", //5
            "invalid_username" //6
    };

    public String username = usernames[0];


    public String[] passwords = {
            "secret_sauce",  //0
            "invalid_password" //1
    };

    public String[] sortingOptions = {
            "Name (A to Z)", //0
            "Name (Z to A)",  //1
            "Price (low to high)",  //2
            "Price (high to low)"  //3
    };

    public String[] checkoutValues = {
            "Peter", // 0
            "Jackson", // 1
            "24206", // 2
            "#" //3
    };


    public static WebDriver driver;
    public static WebDriverWait wait;
    public LoginPage loginPage;
    public ProductsPage productsPage;
    public ProductDetailsPage productDetailsPage;
    public CartPage cartPage;
    public CheckoutInformationPage checkoutInformationPage;
    public CheckoutOverviewPage checkoutOverviewPage;
    public CheckoutCompletePage checkoutCompletePage;
    public DynamicCatalogPage dynamicCatalogPage;

    @BeforeClass
    public void setUp(){
        WebDriverManager.chromedriver().setup();
    }

    @AfterClass
    public void afterClass(){

    }

    public void validLogIn(){
        loginPage.inputUserName(username);
        loginPage.inputPassword(passwords[0]);
        loginPage.clickOnLoginButton();

        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/inventory.html"));
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(productsPage.productsPageTitle.getText(), "Products");
        Assert.assertTrue(productsPage.productSort.isDisplayed());
    }

    public void goToCheckOut(int numOfItems){
        validLogIn();
        for(int i=0; i<numOfItems; i++){
            productsPage.clickOnAddToCartButton(i);
        }

        productsPage.clickOnShoppingCartButton();
        cartPage.clickOnCheckoutButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-one.html");
        Assert.assertTrue(checkoutInformationPage.postalCodeField.isDisplayed());

    }
}
