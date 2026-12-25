# SwagLabs Test Automation

Automated end-to-end UI testing suite for the **Swag Labs** demo e-commerce application ([saucedemo.com](https://www.saucedemo.com/)), built with **Java**, **Selenium WebDriver**, and **TestNG** using the **Page Object Model (POM)** design pattern.

## Tech Stack

- **Language:** Java
- **Browser Automation:** Selenium WebDriver (`ChromeDriver`)
- **Driver Management:** WebDriverManager (`io.github.bonigarcia.wdm.WebDriverManager`)
- **Test Framework:** TestNG
- **Design Pattern:** Page Object Model (POM) with `PageFactory`

## Project Structure

```text
SwagLabs/
└── src/
    └── test/
        └── java/
            ├── Base/
            │   └── BaseTest.java                 # Shared driver, waits, test data, setup & login/checkout helpers
            ├── Pages/
            │   ├── LoginPage.java                # Login form and error banner locators/actions
            │   ├── ProductsPage.java             # Catalog, sorting, sidebar menu, social links, dynamic catalog links
            │   ├── ProductDetailsPage.java       # Item details view (image, price, add/remove, back)
            │   ├── CartPage.java                 # Cart items, quantities, remove, checkout, reset app state
            │   ├── CheckoutInformationPage.java  # Step 1: customer info form & validation errors
            │   ├── CheckoutOverviewPage.java     # Step 2: order summary & subtotal/tax/total parsing
            │   ├── CheckoutCompletePage.java     # Step 3: confirmation, back to products, PDF order button
            │   └── DynamicCatalogPage.java       # Dynamic catalog cards, images, and loading spinner
            └── Tests/
                ├── LoginTest.java                # 10 authentication, session & navigation guard tests
                ├── ProductsTest.java             # 16 catalog, sorting, sidebar, social & dynamic catalog tests
                ├── CartTest.java                 # 13 shopping cart add/remove/quantity/price/reset tests
                └── CheckoutTest.java             # 14 checkout flow, validation, totals & post-order tests
```

## Test Coverage

### `LoginTest.java`
- `userCanLogin` — Successful login to `/inventory.html` with `standard_user`.
- `invalidUsername` / `invalidPassword` — Error banner and URL persistence on bad credentials.
- `emptyUsernameField` / `emptyPasswordField` / `emptyPasswordAndUsernameFields` — Required-field validation messages.
- `userCanLogOut` — Logout via sidebar menu back to login screen.
- `closePopupErrorMessage` — Dismissing the login error alert.
- `cannotGoBackToPageAfterLogOut` — Browser back navigation is blocked after logout.
- `cannotSkipLoginPageByUrl` — Direct navigation to `/inventory.html` redirects with auth error.

### `ProductsTest.java`
- `hamburgerMenuAnimationTest` — Sidebar open/close `hidden` state transitions.
- `filterProductsFromAtoZ` / `filterProductsFromZtoA` — Alphabetical sorting checks.
- `filterProductsFromLowToHigh` / `filterProductsFromHighToLow` — Price sorting checks (`$7.99`–`$49.99`).
- `openProductDetails` & `backToProductsButtonTest` — Details page name, price, image `alt`, and return flow.
- `saucelabsXbutton` / `saucelabsFacebookButton` / `saucelabsLinkedInButton` — Footer external links in new tabs.
- `HamburgerMenuAllItemsButton` / `HamburgerMenuAboutButton` / `HamburgerMenuResetAppButton` — Sidebar navigation and state reset.
- `lazyLoadTest` / `spinnerTest` / `sliderTest` — Dynamic catalog views (`dynamic-catalog-lazy-load.html`, `dynamic-catalog-spinner.html`, `dynamic-catalog-slider.html`).

### `CartTest.java`
- `addToCartFromProductsPage` / `addToCartFromProductDetailsPage` — Single-item cart additions and badge updates.
- `removeFromCartAtProductsPage` / `removeFromCartAtProductDetailsPage` — Single-item removals from catalog and details views.
- `addMultipleItemsToCart` / `removeMultipleItemsFromCartOnProductsPage` / `removeItemsFromCartOnCartPage` — Bulk cart operations.
- `returnToProductsPageByContinueShoppingButton` & `openEmptyCart` — Cart navigation and empty-cart state.
- `resetAppStateFromCartPage` — Clearing cart state from the sidebar menu.
- `isCorrectProductRemovedFromCart` — Targeted item removal preserves remaining items.
- `priceIsCorrectInCart` / `checkQuantityOfProductInCart` — Price consistency and default quantity (`1`).

### `CheckoutTest.java`
- `userCanCheckOut` — End-to-end checkout through `/checkout-complete.html`.
- `cannotCheckoutWithEmptyCart` — Guard check when attempting checkout with no items.
- `cancelCheckoutProcessFromInfoPage` / `cancelCheckoutProcessFromOverviewPage` — Cancelling at Step 1 or Step 2.
- `emptyFirstNameField` / `emptyLastNameField` / `emptyPostalCodeField` / `invalidInputsOnCheckout` — Form validation errors.
- `closeCheckoutErrorMessage` — Dismissing checkout validation errors.
- `generateCheckoutPDF` — Triggering order PDF generation on the completion page.
- `returnToProductsAfterCheckout` / `cartIsEmptyAfterCompletedCheckout` — Post-order state verification.
- `cartItemsMachItemsInCheckout` — Verifies item names and prices match on the overview page.
- `checkoutPriceCalculationCheck` — Validates `subtotal + tax == total` against added item prices.
