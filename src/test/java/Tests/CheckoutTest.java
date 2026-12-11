package Tests;

import Base.BaseTest;
import Pages.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CheckoutTest extends BaseTest {

    @BeforeMethod
    public void pageSetup(){
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.navigate().to("https://www.saucedemo.com/");

        loginPage = new LoginPage();
        productsPage = new ProductsPage();
        cartPage = new CartPage();
        checkoutInformationPage = new CheckoutInformationPage();
        checkoutOverviewPage = new CheckoutOverviewPage();
        checkoutCompletePage = new CheckoutCompletePage();
    }
    /* checkoutValues:
          0) Peter
          1) Jackson
          2) 24206
          3) #
     */
    @Test(priority=1)
    public void userCanCheckOut(){
        goToCheckOut(5); // 0 for empty cart, 6 to add all products to cart

        checkoutInformationPage.inputFirstName(checkoutValues[0]);
        checkoutInformationPage.inputLastName(checkoutValues[1]);
        checkoutInformationPage.inputPostalCode(checkoutValues[2]);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
        Assert.assertTrue(checkoutOverviewPage.finishCheckoutButton.isDisplayed());

        checkoutOverviewPage.clickOnFinishCheckoutOverviewButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-complete.html");
        Assert.assertTrue(checkoutCompletePage.checkoutCompleteGeneratePDFButton.isDisplayed());
        Assert.assertEquals(checkoutCompletePage.checkoutCompleteCartButton.getText(), "");

    }

    @Test(priority = 2)
    public void cannotCheckoutWithEmptyCart(){
        validLogIn();
        productsPage.clickOnShoppingCartButton();
        Assert.assertTrue(cartPage.itemsInCart.isEmpty());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");

        cartPage.clickOnCheckoutButton();

        Assert.assertNotEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-one.html");
        Assert.assertEquals(cartPage.cartPageTitle.getText(), "1");
    }

    @Test(priority = 3)
    public void cancelCheckoutProcessFromInfoPage(){

        goToCheckOut(3); // 0 for empty cart, 6 to add all products to cart

        checkoutInformationPage.clickOnCancelButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
        Assert.assertTrue(cartPage.checkoutButton.isDisplayed());
    }

    @Test(priority = 4)
    public void cancelCheckoutProcessFromOverviewPage(){
        goToCheckOut(5);  // 0 for empty cart, 6 to add all products to cart

        checkoutInformationPage.inputFirstName(checkoutValues[0]);
        checkoutInformationPage.inputLastName(checkoutValues[1]);
        checkoutInformationPage.inputPostalCode(checkoutValues[2]);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
        Assert.assertTrue(checkoutOverviewPage.finishCheckoutButton.isDisplayed());

        checkoutOverviewPage.clickOnCancelCkeckoutOverviewButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        Assert.assertTrue(productsPage.productSort.isDisplayed());

    }

    @Test(priority=5)
    public void emptyFirstNameField(){
        goToCheckOut(3); // 0 for empty cart, 6 to add all products to cart

        checkoutInformationPage.inputFirstName("");
        checkoutInformationPage.inputLastName(checkoutValues[1]);
        checkoutInformationPage.inputPostalCode(checkoutValues[2]);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertTrue(checkoutInformationPage.checkoutErrorMessage.isDisplayed());
        Assert.assertEquals(checkoutInformationPage.checkoutErrorMessage.getText(), "Error: First Name is required");
    }

    @Test(priority=6)
    public void emptyLastNameField(){
        goToCheckOut(3); // 0 for empty cart, 6 to add all products to cart

        checkoutInformationPage.inputFirstName(checkoutValues[0]);
        checkoutInformationPage.inputLastName("");
        checkoutInformationPage.inputPostalCode(checkoutValues[2]);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertTrue(checkoutInformationPage.checkoutErrorMessage.isDisplayed());
        Assert.assertEquals(checkoutInformationPage.checkoutErrorMessage.getText(), "Error: Last Name is required");
    }

    @Test(priority=7)
    public void emptyPostalCodeField(){
        goToCheckOut(3); // 0 for empty cart, 6 to add all products to cart

        checkoutInformationPage.inputFirstName(checkoutValues[0]);
        checkoutInformationPage.inputLastName(checkoutValues[1]);
        checkoutInformationPage.inputPostalCode("");
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertTrue(checkoutInformationPage.checkoutErrorMessage.isDisplayed());
        Assert.assertEquals(checkoutInformationPage.checkoutErrorMessage.getText(), "Error: Postal Code is required");
    }

    @Test(priority=8)
    public void invalidInputsOnCheckout(){
        goToCheckOut(2); // 0 for empty cart, 6 to add all products to cart

        checkoutInformationPage.inputFirstName(checkoutValues[3]);
        checkoutInformationPage.inputLastName(checkoutValues[3]);
        checkoutInformationPage.inputPostalCode(checkoutValues[3]);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertTrue(checkoutInformationPage.checkoutErrorMessage.isDisplayed());
        Assert.assertEquals(checkoutInformationPage.checkoutErrorMessage.getText(), "Error: Invalid First Name");
    }

    @Test(priority=9)
    public void closeCheckoutErrorMessage(){
        goToCheckOut(1); // 0 for empty cart, 6 to add all products to cart

        checkoutInformationPage.clickOnContinueButton();
        Assert.assertTrue(checkoutInformationPage.checkoutErrorMessage.isDisplayed());

        checkoutInformationPage.clickOnCheckoutErrorMessage();
        boolean isInvisible = wait.until(ExpectedConditions.invisibilityOf(checkoutInformationPage.checkoutCloseErrorButton));
        Assert.assertTrue(isInvisible);
    }

    @Test(priority=10)
    public void generateCheckoutPDF(){
        goToCheckOut(5); // 0 for empty cart, 6 to add all products to cart

        checkoutInformationPage.inputFirstName(checkoutValues[0]);
        checkoutInformationPage.inputLastName(checkoutValues[1]);
        checkoutInformationPage.inputPostalCode(checkoutValues[2]);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
        Assert.assertTrue(checkoutOverviewPage.finishCheckoutButton.isDisplayed());

        checkoutOverviewPage.clickOnFinishCheckoutOverviewButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-complete.html");
        Assert.assertTrue(checkoutCompletePage.checkoutCompleteGeneratePDFButton.isDisplayed());
        Assert.assertEquals(checkoutCompletePage.checkoutCompleteCartButton.getText(), "");

        checkoutCompletePage.clickOnGeneratePDFButton();
    }

    @Test(priority=11)
    public void returnToProductsAfterCheckout(){
        goToCheckOut(2); // 0 for empty cart, 6 to add all products to cart

        checkoutInformationPage.inputFirstName(checkoutValues[0]);
        checkoutInformationPage.inputLastName(checkoutValues[1]);
        checkoutInformationPage.inputPostalCode(checkoutValues[2]);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
        Assert.assertTrue(checkoutOverviewPage.finishCheckoutButton.isDisplayed());

        checkoutOverviewPage.clickOnFinishCheckoutOverviewButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-complete.html");
        Assert.assertTrue(checkoutCompletePage.checkoutCompleteGeneratePDFButton.isDisplayed());

        checkoutCompletePage.clickOnBackToProductsButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        Assert.assertTrue(productsPage.productSort.isDisplayed());
        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "");
    }

    @Test(priority=12)
    public void cartIsEmptyAfterCompletedCheckout(){
        goToCheckOut(2); // 0 for empty cart, 6 to add all products to cart

        checkoutInformationPage.inputFirstName(checkoutValues[0]);
        checkoutInformationPage.inputLastName(checkoutValues[1]);
        checkoutInformationPage.inputPostalCode(checkoutValues[2]);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
        Assert.assertTrue(checkoutOverviewPage.finishCheckoutButton.isDisplayed());

        checkoutOverviewPage.clickOnFinishCheckoutOverviewButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-complete.html");
        Assert.assertTrue(checkoutCompletePage.checkoutCompleteGeneratePDFButton.isDisplayed());
        Assert.assertEquals(checkoutCompletePage.checkoutCompleteCartButton.getText(), "");

        checkoutCompletePage.clickOnCartButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
        Assert.assertTrue(cartPage.itemsInCart.isEmpty());
    }

    @Test(priority=13)
    public void cartItemsMachItemsInCheckout(){
        validLogIn();
        int numOfItems = 4;  // How many products to add to cart (max is 6)
        List<String> itemName = new ArrayList<>();
        List<String> itemPrice = new ArrayList<>();

        for(int i=0; i<numOfItems; i++){
            productsPage.clickOnAddToCartButton(i);
            itemName.add(productsPage.itemName.get(i).getText());
            itemPrice.add(productsPage.itemPrice.get(i).getText());
        }

        productsPage.clickOnShoppingCartButton();
        cartPage.clickOnCheckoutButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-one.html");
        Assert.assertTrue(checkoutInformationPage.postalCodeField.isDisplayed());

        checkoutInformationPage.inputFirstName(checkoutValues[0]);
        checkoutInformationPage.inputLastName(checkoutValues[1]);
        checkoutInformationPage.inputPostalCode(checkoutValues[2]);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
        Assert.assertTrue(checkoutOverviewPage.finishCheckoutButton.isDisplayed());

        for(int i=0; i<numOfItems; i++){
            Assert.assertEquals(itemName.get(i), checkoutOverviewPage.checkoutItemName.get(i).getText());
            Assert.assertEquals(itemPrice.get(i), checkoutOverviewPage.checkoutItemPrice.get(i).getText());
        }

    }

    @Test(priority=14)
    public void checkoutPriceCalculationCheck(){
        validLogIn();
        int numOfItems = 6;  // How many products to add to cart (max is 6)
        Double cartTotal = 0.0;

        for(int i=0; i<numOfItems; i++){
            productsPage.clickOnAddToCartButton(i);
            String itemStringPrice = productsPage.itemPrice.get(i).getText();
            cartTotal += Double.parseDouble(itemStringPrice.replace("$", "").trim());
        }

        productsPage.clickOnShoppingCartButton();
        cartPage.clickOnCheckoutButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-one.html");
        Assert.assertTrue(checkoutInformationPage.postalCodeField.isDisplayed());

        checkoutInformationPage.inputFirstName(checkoutValues[0]);
        checkoutInformationPage.inputLastName(checkoutValues[1]);
        checkoutInformationPage.inputPostalCode(checkoutValues[2]);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
        Assert.assertTrue(checkoutOverviewPage.finishCheckoutButton.isDisplayed());

        String checkoutItemTotalString = checkoutOverviewPage.checkoutItemTotal.getText();
        Double checkoutItemTotal = Double.parseDouble(checkoutItemTotalString.replace("Item total: $", "").trim());
        String checkoutTaxString = checkoutOverviewPage.checkoutTax.getText();
        Double checkoutTax = Double.parseDouble(checkoutTaxString.replace("Tax: $", "").trim());
        String checkoutTotalString = checkoutOverviewPage.checkoutTotal.getText();
        Double checkoutTotal = Double.parseDouble(checkoutTotalString.replace("Total: $", "").trim());

        Assert.assertEquals(cartTotal, checkoutItemTotal);
        Assert.assertEquals(checkoutItemTotal+checkoutTax, checkoutTotal);
    }

    @AfterMethod
    public void afterMethod(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }
}
