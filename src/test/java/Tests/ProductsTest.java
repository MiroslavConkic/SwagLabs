package Tests;

import Base.BaseTest;
import Pages.*;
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
import java.util.ArrayList;
import java.util.List;

public class ProductsTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp(){
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.navigate().to("https://www.saucedemo.com/");

        loginPage = new LoginPage();
        productsPage = new ProductsPage();
        productDetailsPage = new ProductDetailsPage();
        cartPage = new CartPage();
        dynamicCatalogPage = new DynamicCatalogPage();

        validLogIn();
    }

    @Test(priority=1)
    public void hamburgerMenuAnimationTest(){

        productsPage.clickOnHamburgerButton();

        wait.until(ExpectedConditions.elementToBeClickable(productsPage.hamburgerCloseButton));
        Assert.assertEquals(productsPage.hamburgerMenu.getDomProperty("hidden"), "false"); // Open

        productsPage.clickOnHamburgerCloseButton();

        wait.until(ExpectedConditions.attributeToBe(productsPage.hamburgerMenu, "hidden", "true"));
        Assert.assertEquals(productsPage.hamburgerMenu.getDomProperty("hidden"), "true");

    }

    /* Product filtering test options:
         0) Name (A to Z)
         1) Name (Z to A)
         2) Price (low to high)
         3) Price (high to low)
    */
    @Test(priority=2)
    public void filterProductsFromAtoZ() {
        productsPage.clickOnSortProducts(sortingOptions[0]);
        Assert.assertEquals(productsPage.itemName.getFirst().getText(), "Sauce Labs Backpack");
        Assert.assertEquals(productsPage.itemName.getLast().getText(), "Test.allTheThings() T-Shirt (Red)");
    }

    @Test(priority=3)
    public void filterProductsFromZtoA(){
        productsPage.clickOnSortProducts(sortingOptions[1]);
        Assert.assertEquals(productsPage.itemName.getFirst().getText(), "Test.allTheThings() T-Shirt (Red)");
        Assert.assertEquals(productsPage.itemName.getLast().getText(), "Sauce Labs Backpack");
    }

    @Test(priority=4)
    public void filterProductsFromLowToHigh() {
        productsPage.clickOnSortProducts(sortingOptions[2]);
        Assert.assertEquals(productsPage.itemPrice.getFirst().getText(), "$7.99");
        Assert.assertEquals(productsPage.itemPrice.getLast().getText(), "$49.99");
    }

    @Test(priority=5)
    public void filterProductsFromHighToLow() {
        productsPage.clickOnSortProducts(sortingOptions[3]);
        Assert.assertEquals(productsPage.itemPrice.getFirst().getText(), "$49.99");
        Assert.assertEquals(productsPage.itemPrice.getLast().getText(), "$7.99");
    }


    @Test(priority=6)
    public void openProductDetails(){

        // There are 6 items in Products (0-5), this test checks if Image, price and item name are correct on item page

        int itemNumber = 5; // here you can set which item's details page to check (0-5) based on their filtered state

        String itemName = productsPage.itemName.get(itemNumber).getText();
        String itemPrice = productsPage.itemPrice.get(itemNumber).getText();
        productsPage.clickOnProduct(itemName);

        Assert.assertTrue(driver.getCurrentUrl().contains("https://www.saucedemo.com/inventory-item.html"));
        Assert.assertEquals(productDetailsPage.productDetailsName.getText(), itemName);
        Assert.assertEquals(productDetailsPage.productDetailsPrice.getText(), itemPrice);
        Assert.assertEquals(productDetailsPage.productDetailsImage.getAttribute("alt"), itemName);

    }

    @Test(priority=7)
    public void saucelabsXbutton() {

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);",
                productsPage.saucelabsXButton
        );

        productsPage.clickOnSaucelabsXButton();

        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));

        Assert.assertEquals(driver.getCurrentUrl(), "https://x.com/saucelabs");
    }

    @Test(priority=8)
    public void saucelabsFacebookButton(){

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);",
                productsPage.saucelabsFacebookButton
        );

        productsPage.clickOnSaucelabsFacebookButton();

        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.facebook.com/saucelabs");
    }

    @Test(priority=9)
    public void saucelabsLinkedInButton(){

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);",
                productsPage.saucelabsLinkedInButton
        );

        productsPage.clickOnSaucelabsLinkedInButton();

        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.linkedin.com/company/sauce-labs/");
    }


    @Test(priority=10)
    public void HamburgerMenuAllItemsButton(){

        productsPage.clickOnShoppingCartButton();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));

        cartPage.clickOnHamburgerButton();
        wait.until(ExpectedConditions.elementToBeClickable(cartPage.allItemsButton));

        cartPage.clickOnAllItemsButton();
        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/inventory.html"));
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }


    @Test(priority=11)
    public void HamburgerMenuAboutButton(){
        productsPage.clickOnHamburgerButton();
        wait.until(ExpectedConditions.elementToBeClickable(productsPage.aboutButton));
        productsPage.clickOnAboutButton();
        Assert.assertEquals(driver.getCurrentUrl(), "https://saucelabs.com/");
    }

    @Test(priority=12)
    public void HamburgerMenuResetAppButton(){

        int product = 1; // There are 6 products in total (from 0 to 5)

        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "");
        Assert.assertTrue(productsPage.itemButton.get(product).getAttribute("name").contains("add-to-cart"));

        productsPage.clickOnAddToCartButton(product);

        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "1");
        Assert.assertTrue(productsPage.itemButton.get(product).getAttribute("name").contains("remove"));

        productsPage.clickOnHamburgerButton();
        wait.until(ExpectedConditions.elementToBeClickable(productsPage.resetAppStateButton));
        productsPage.clickOnResetAppStateButton();

        Assert.assertEquals(productsPage.shoppingCartButton.getText(), "");
        Assert.assertTrue(productsPage.itemButton.get(product).getAttribute("name").contains("add-to-cart"));

    }

    @Test(priority=13)
    public void backToProductsButtonTest(){

        // There are 6 items in Products (0-5), this test checks if Image, price and item name are correct on item page
        int itemNumber = 0; // here you can set which item's details page to check (0-5) based on their filtered state
        String itemName = productsPage.itemName.get(itemNumber).getText();
        productsPage.clickOnProduct(itemName);
        Assert.assertTrue(driver.getCurrentUrl().contains("https://www.saucedemo.com/inventory-item.html"));

        productDetailsPage.clickOnBackToProductsButton();

        Assert.assertTrue(driver.getCurrentUrl().contains("https://www.saucedemo.com/inventory.html"));
        Assert.assertEquals(productsPage.productsPageTitle.getText(), "Products");
        Assert.assertTrue(productsPage.productSort.isDisplayed());
    }

    @Test(priority=14)
    public void lazyLoadTest(){

        productsPage.clickOnHamburgerButton();

        wait.until(ExpectedConditions.elementToBeClickable(productsPage.hamburgerCloseButton));
        Assert.assertEquals(productsPage.hamburgerMenu.getDomProperty("hidden"), "false"); // Open

        productsPage.clickOnDynamicCatalogButton();
        productsPage.clickOnLazyLoadButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/dynamic-catalog-lazy-load.html");

        int startCardsNumber = dynamicCatalogPage.dynamicProductCard.size();

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);",
                productsPage.saucelabsXButton
        );

        int endCardsNumber = dynamicCatalogPage.dynamicProductCard.size();
        Assert.assertTrue(startCardsNumber<endCardsNumber);

    }

    @Test(priority=15)
    public void spinnerTest(){

        productsPage.clickOnHamburgerButton();

        wait.until(ExpectedConditions.elementToBeClickable(productsPage.hamburgerCloseButton));
        Assert.assertEquals(productsPage.hamburgerMenu.getDomProperty("hidden"), "false"); // Open

        productsPage.clickOnDynamicCatalogButton();
        productsPage.clickOnSpinnerButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/dynamic-catalog-spinner.html");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dynamic_catalog_card")));

        for(int i=0; i<dynamicCatalogPage.dynamicProductCard.size(); i++){
            Assert.assertTrue(dynamicCatalogPage.dynamicProductCard.get(i).isDisplayed());
        }

    }

    @Test(priority=16)
    public void sliderTest(){

        List<String> products = new ArrayList<>();

        products.add(productsPage.itemName.get(1).getText());
        products.add(productsPage.itemName.get(2).getText());
        products.add(productsPage.itemName.get(4).getText());
        products.add(productsPage.itemName.get(5).getText());
        products.add(productsPage.itemName.get(3).getText());

        productsPage.clickOnHamburgerButton();

        wait.until(ExpectedConditions.elementToBeClickable(productsPage.hamburgerCloseButton));
        Assert.assertEquals(productsPage.hamburgerMenu.getDomProperty("hidden"), "false"); // Open

        productsPage.clickOnDynamicCatalogButton();
        productsPage.clickOnSliderButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/dynamic-catalog-slider.html");

        // Loop that checks if all 6 cards are displayed correctly
        for(int i=0; i<products.size(); i++){
            Assert.assertEquals(dynamicCatalogPage.dynamicProductCardImage.getAttribute("alt"), products.get(i));
            if(i< products.size()-1){
            wait.until(ExpectedConditions.attributeToBe(dynamicCatalogPage.dynamicProductCardImage, "alt", products.get(i+1)));
            }
        }
    }

    @AfterMethod
    public void afterMethod(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }
}
