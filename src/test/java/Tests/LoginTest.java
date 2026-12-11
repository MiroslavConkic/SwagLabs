package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.ProductsPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @BeforeMethod
    public void pageSetup(){
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.navigate().to("https://www.saucedemo.com/");

        loginPage = new LoginPage();
        productsPage = new ProductsPage();
    }

    @Test(priority=1)
    /* Username is set in BaseTest class at the top of the file */
    public void userCanLogin(){
        loginPage.inputUserName(username);
        loginPage.inputPassword(passwords[0]);
        loginPage.clickOnLoginButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(productsPage.productsPageTitle.getText(), "Products");
        Assert.assertTrue(productsPage.productSort.isDisplayed());
    }

    @Test(priority=2)
    public void invalidUsername(){
        /* Username is set in BaseTest class at the top of the file */
        loginPage.inputUserName(usernames[6]);
        loginPage.inputPassword(passwords[0]);
        loginPage.clickOnLoginButton();

        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username and password do not match any user in this service");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority=3)
    public void invalidPassword(){
        /* Username is set in BaseTest class at the top of the file */
        loginPage.inputUserName(username);
        loginPage.inputPassword(passwords[1]);
        loginPage.clickOnLoginButton();

        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username and password do not match any user in this service");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority=4)
    public void emptyUsernameField(){
        loginPage.inputUserName("");
        loginPage.inputPassword(passwords[0]);
        loginPage.clickOnLoginButton();

        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username is required");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());

    }

    @Test(priority=5)
    public void emptyPasswordField(){
        /* Username is set in BaseTest class at the top of the file */
        loginPage.inputUserName(username);
        loginPage.inputPassword("");
        loginPage.clickOnLoginButton();

        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Password is required");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());

    }

    @Test(priority=6)
    public void emptyPasswordAndUsernameFields(){
        loginPage.inputUserName("");
        loginPage.inputPassword("");
        loginPage.clickOnLoginButton();

        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username is required");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());

    }

    @Test(priority=7)
    public void userCanLogOut(){
        /* Username for log in is set in BaseTest class at the top of the file */
        validLogIn();
        productsPage.clickOnHamburgerButton();
        wait.until(ExpectedConditions.elementToBeClickable(productsPage.logoutButton));
        productsPage.clickOnLogoutButton();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertTrue(loginPage.userNameField.isDisplayed());
        Assert.assertTrue(loginPage.passwordField.isDisplayed());
    }

    @Test(priority=8)
    public void closePopupErrorMessage() throws InterruptedException {

        loginPage.inputUserName("");
        loginPage.inputPassword("");
        loginPage.clickOnLoginButton();
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());

        loginPage.clickOnCloseErrorButton();

        boolean isInvisible = wait.until(ExpectedConditions.invisibilityOf(loginPage.closeErrorButton));
        Assert.assertTrue(isInvisible);

    }

    @Test(priority=9)
    public void cannotGoBackToPageAfterLogOut(){
        /* Username for log in is set in BaseTest class at the top of the file */

        validLogIn();
        productsPage.clickOnHamburgerButton();
        wait.until(ExpectedConditions.elementToBeClickable(productsPage.logoutButton));
        productsPage.clickOnLogoutButton();
        driver.navigate().back();
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: You can only access '/inventory.html' when you are logged in.");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority=10)
    public void cannotSkipLoginPageByUrl(){
        driver.navigate().to("https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: You can only access '/inventory.html' when you are logged in.");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @AfterMethod
    public void afterMethod(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }
}
