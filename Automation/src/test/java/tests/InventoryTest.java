package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

import java.time.Duration;

public class InventoryTest extends BaseTest {

    // Constants for test data
    private static final String VALID_USER = "standard_user";
    private static final String VALID_PASSWORD = "secret_sauce";
    private static final String PRODUCT_NAME = "Sauce Labs Backpack";
    private static final String EXPECTED_CART_URL = "https://www.saucedemo.com/cart.html";

    @Test
    public void testAddProductToCart() {
        // Step 1: Log in with valid credentials
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASSWORD);

        // Step 2: Add product to cart
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart(PRODUCT_NAME);

        // Step 3: Assertions
        Assert.assertTrue(inventoryPage.isProductAdded(PRODUCT_NAME), 
                "Product button text did not change to 'Remove' after adding to cart.");
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1, 
                "Cart badge count did not update to '1' after adding the product.");
    }

    @Test
    public void testRemoveProductFromCart() {
        // Step 1: Log in with valid credentials
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASSWORD);

        // Step 2: Add product and then remove it
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart(PRODUCT_NAME);
        inventoryPage.removeProductFromCart(PRODUCT_NAME);

        // Step 3: Assertions
        Assert.assertTrue(inventoryPage.isProductRemoved(PRODUCT_NAME), 
                "Product button text did not revert back to 'Add to cart' after removal.");
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 0, 
                "Cart badge count was not '0' after removing the product.");
    }

    @Test
    public void testOpenCartPage() {
        // Step 1: Log in with valid credentials
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASSWORD);

        // Step 2: Add product and navigate to Cart
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart(PRODUCT_NAME);
        inventoryPage.openCart();

        // Best Practice: Explicitly wait for the redirect URL to load before asserting to avoid race conditions
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlToBe(EXPECTED_CART_URL));

        // Step 3: Assert URL is correct
        Assert.assertEquals(driver.getCurrentUrl(), EXPECTED_CART_URL, 
                "Did not successfully redirect to the Cart page.");
    }
}
