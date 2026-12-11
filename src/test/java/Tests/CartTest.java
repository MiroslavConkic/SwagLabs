package Tests;

import Base.BaseTest;
import Pages.CartPage;
import Pages.LoginPage;
import Pages.ProductDetailsPage;
import Pages.ProductsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class CartTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp(){
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.navigate().to("https://www.saucedemo.com/");

        loginPage = new LoginPage();
        productsPage = new ProductsPage();
        productDetailsPage = new ProductDetailsPage();
        cartPage = new CartPage();

        /* Username for log in is set in BaseTest class at the top of the file */
        validLogIn();
    }

    @Test(priority=1)
    public void addToCartFromProductsPage(){
        int product = 2; // There are 6 products in total (from 0 to 5)
        String productName = productsPage.itemName.get(product).getText();
        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "");
        Assert.assertTrue(productsPage.itemButton.get(product).getAttribute("name").contains("add-to-cart"));

        productsPage.clickOnAddToCartButton(product);

        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "1");
        Assert.assertTrue(productsPage.itemButton.get(product).getAttribute("name").contains("remove"));

        productsPage.clickOnShoppingCartButton();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));
        Assert.assertEquals(cartPage.singleItemInCart.getText(), productName);
    }

    @Test(priority=2)
    public void addToCartFromProductDetailsPage(){
        int product = 3; // There are 6 products in total (from 0 to 5)

        String productName = productsPage.itemName.get(product).getText();
        productsPage.clickOnProduct(productName);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("add-to-cart")));
        Assert.assertEquals(productDetailsPage.shoppingCartButton.getText(), "");
        Assert.assertTrue(productDetailsPage.itemButton.getAttribute("name").contains("add-to-cart"));

        productDetailsPage.clickOnAddToCartButton();

        Assert.assertEquals(productDetailsPage.shoppingCartButton.getText(), "1");
        Assert.assertTrue(productDetailsPage.itemButton.getAttribute("name").contains("remove"));

        productDetailsPage.clickOnCartButton();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));
        Assert.assertEquals(cartPage.singleItemInCart.getText(), productName);
    }

    @Test(priority=3)
    public void removeFromCartAtProductsPage(){
        int product = 1; // There are 6 products in total (from 0 to 5)
        String productName = productsPage.itemName.get(product).getText();
        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "");
        Assert.assertTrue(productsPage.itemButton.get(product).getAttribute("name").contains("add-to-cart"));

        productsPage.clickOnAddToCartButton(product);

        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "1");
        Assert.assertTrue(productsPage.itemButton.get(product).getAttribute("name").contains("remove"));

        productsPage.clickOnShoppingCartButton();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));
        Assert.assertEquals(cartPage.singleItemInCart.getText(), productName);

        cartPage.clickOnContinueShoppingButton();
        productsPage.clickOnAddToCartButton(product);

        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "");
        Assert.assertTrue(productsPage.itemButton.get(product).getAttribute("name").contains("add-to-cart"));

        productsPage.clickOnShoppingCartButton();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));
        Assert.assertTrue(cartPage.itemsInCart.isEmpty());

    }

    @Test(priority=4)
    public void removeFromCartAtProductDetailsPage(){
        int product = 1; // There are 6 products in total (from 0 to 5)

        String productName = productsPage.itemName.get(product).getText();
        productsPage.clickOnProduct(productName);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("add-to-cart")));
        Assert.assertEquals(productDetailsPage.shoppingCartButton.getText(), "");
        Assert.assertTrue(productDetailsPage.itemButton.getAttribute("name").contains("add-to-cart"));

        productDetailsPage.clickOnAddToCartButton();

        Assert.assertEquals(productDetailsPage.shoppingCartButton.getText(), "1");
        Assert.assertTrue(productDetailsPage.itemButton.getAttribute("name").contains("remove"));

        productDetailsPage.clickOnCartButton();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));
        Assert.assertEquals(cartPage.singleItemInCart.getText(), productName);

        cartPage.clickOnItemInCart();

        productDetailsPage.clickOnAddToCartButton();

        Assert.assertEquals(productDetailsPage.shoppingCartButton.getText(), "");
        Assert.assertTrue(productDetailsPage.itemButton.getAttribute("name").contains("add-to-cart"));

        productDetailsPage.clickOnCartButton();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));
        Assert.assertTrue(cartPage.itemsInCart.isEmpty());
    }

    @Test(priority=5)
    public void addMultipleItemsToCart(){

        int numberOfItems = productsPage.inventoryItems.size();
        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "");

        for(int i=0; i<numberOfItems; i++){
            Assert.assertTrue(productsPage.itemButton.get(i).getAttribute("name").contains("add-to-cart"));
            String productName = productsPage.itemName.get(i).getText();
            productsPage.clickOnAddToCartButton(i);
            Assert.assertTrue(productsPage.itemButton.get(i).getAttribute("name").contains("remove"));
        }

        Assert.assertEquals(productsPage.shoppingCartButton.getText(), String.valueOf(numberOfItems));

        productDetailsPage.clickOnCartButton();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));

        Assert.assertEquals(cartPage.itemsInCart.size(), numberOfItems);
    }

    @Test(priority=6)
    public void removeMultipleItemsFromCartOnProductsPage(){

        int numberOfItems = productsPage.inventoryItems.size();

        addMultipleItemsToCart();

        cartPage.clickOnContinueShoppingButton();

        for(int i=0; i<numberOfItems; i++){
            Assert.assertTrue(productsPage.itemButton.get(i).getAttribute("name").contains("remove"));
            String productName = productsPage.itemName.get(i).getText();
            productsPage.clickOnAddToCartButton(i);
            Assert.assertTrue(productsPage.itemButton.get(i).getAttribute("name").contains("add-to-cart"));
        }
        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "");

        productDetailsPage.clickOnCartButton();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));
        Assert.assertTrue(cartPage.itemsInCart.isEmpty());

    }

    @Test(priority=7)
    public void removeItemsFromCartOnCartPage(){

        int numberOfItems = productsPage.inventoryItems.size();

        addMultipleItemsToCart();

        for(int i=numberOfItems-1; i>=0; i--){
            cartPage.clickOnRemoveFromCartButton(i);
        }

        Assert.assertTrue(cartPage.itemsInCart.isEmpty());
    }

    @Test(priority=8)
    public void returnToProductsPageByContinueShoppingButton(){
        productsPage.clickOnShoppingCartButton();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
        cartPage.clickOnContinueShoppingButton();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(productsPage.productsPageTitle.getText(), "Products");
        Assert.assertTrue(productsPage.productSort.isDisplayed());
    }

    @Test(priority=9)
    public void openEmptyCart(){
        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "");
        productsPage.clickOnShoppingCartButton();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
        Assert.assertTrue(cartPage.checkoutButton.isDisplayed());
        Assert.assertTrue(cartPage.itemsInCart.isEmpty());
    }

    @Test(priority=10)
    public void resetAppStateFromCartPage(){

        addToCartFromProductsPage();

        cartPage.clickOnHamburgerButton();
        wait.until(ExpectedConditions.elementToBeClickable(cartPage.allItemsButton));
        cartPage.clickOnResetAppStateButton();

        Assert.assertEquals(cartPage.shoppingCartButton.getText(), "");
        Assert.assertTrue(cartPage.itemsInCart.isEmpty());
    }

    @Test(priority=11)
    public void isCorrectProductRemovedFromCart(){
        int numberOfItems = productsPage.inventoryItems.size();
        int itemForRemovalID = 3;

        addMultipleItemsToCart();

        cartPage.clickOnContinueShoppingButton();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item_name")));
        String itemForRemoval = productsPage.itemName.get(itemForRemovalID).getText();
        productsPage.clickOnAddToCartButton(itemForRemovalID);

        productsPage.clickOnShoppingCartButton();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));
        Assert.assertEquals(cartPage.shoppingCartButton.getText(), String.valueOf(numberOfItems-1));
        Assert.assertFalse(cartPage.itemName.contains(itemForRemoval));
    }

    @Test(priority=12)
    public void priceIsCorrectInCart(){
        int product = 4; // There are 6 products in total (from 0 to 5)
        String productName = productsPage.itemName.get(product).getText();
        String productPrice = productsPage.itemPrice.get(product).getText();

        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "");
        Assert.assertTrue(productsPage.itemButton.get(product).getAttribute("name").contains("add-to-cart"));

        productsPage.clickOnAddToCartButton(product);

        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "1");
        Assert.assertTrue(productsPage.itemButton.get(product).getAttribute("name").contains("remove"));

        productsPage.clickOnShoppingCartButton();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));
        Assert.assertEquals(cartPage.singleItemInCart.getText(), productName);
        Assert.assertEquals(cartPage.itemPrice.getText(), productPrice);
    }

    @Test(priority = 13)
    public void checkQuantityOfProductInCart(){
        String quantity = "1";
        addToCartFromProductsPage();
        Assert.assertEquals(cartPage.itemQuantity.getText(), quantity);
    }

    @AfterMethod
    public void afterMethod(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }
}
