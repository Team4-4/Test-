package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

import java.time.Duration;

public class CartTest extends BaseTest {

    // Constants for test data
    private static final String VALID_USER = "standard_user";
    private static final String VALID_PASSWORD = "secret_sauce";
    private static final String PRODUCT_NAME = "Sauce Labs Backpack";
    private static final String EXPECTED_INVENTORY_URL = "https://www.saucedemo.com/inventory.html";

    @Test
    public void testRemoveProductFromCartPage() {
        // Step 1: Log in with valid credentials
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASSWORD);

        // Step 2: Add a product to the cart and open the Cart page
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart(PRODUCT_NAME);
        inventoryPage.openCart();

        // Step 3: Remove the product from the Cart page
        CartPage cartPage = new CartPage(driver);
        cartPage.removeProduct(PRODUCT_NAME);

        // Step 4: Assert that the product is no longer displayed in the cart list
        Assert.assertFalse(cartPage.isProductDisplayed(PRODUCT_NAME), 
                "The product was still displayed in the cart list after clicking remove.");
    }

    @Test
    public void testContinueShoppingFromCart() {
        // Step 1: Log in with valid credentials
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASSWORD);

        // Step 2: Add a product to the cart and open the Cart page
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart(PRODUCT_NAME);
        inventoryPage.openCart();

        // Step 3: Click the 'Continue Shopping' button
        CartPage cartPage = new CartPage(driver);
        cartPage.clickContinueShopping();

        // Best Practice: Explicitly wait for the redirect URL to load before asserting
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlToBe(EXPECTED_INVENTORY_URL));

        // Step 4: Assert that the page redirects back to the Inventory page
        Assert.assertEquals(driver.getCurrentUrl(), EXPECTED_INVENTORY_URL, 
                "Did not successfully redirect to the Inventory page after clicking Continue Shopping.");
    }
}
