package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CheckoutTest extends BaseTest {

    // Constants for test data
    private static final String VALID_USER = "standard_user";
    private static final String VALID_PASSWORD = "secret_sauce";
    private static final String PRODUCT_NAME = "Sauce Labs Backpack";
    
    // Customer Info Constants
    private static final String FIRST_NAME = "John";
    private static final String LAST_NAME = "Doe";
    private static final String POSTAL_CODE = "12345";
    
    // Expected message constants
    private static final String EXPECTED_COMPLETE_MESSAGE = "Thank you for your order!";
    private static final String EXPECTED_ERROR_MESSAGE = "Error: First Name is required";

    @Test
    public void testCompleteCheckout() {
        // Step 1: Log in with valid credentials
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASSWORD);

        // Step 2: Add a product to the cart and navigate to the Cart page
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart(PRODUCT_NAME);
        inventoryPage.openCart();

        // Step 3: Navigate to the Checkout page
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        // Step 4: Complete the checkout steps
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.completeCheckout(FIRST_NAME, LAST_NAME, POSTAL_CODE);

        // Step 5: Assert checkout was successful by checking the header message
        Assert.assertEquals(checkoutPage.getCompleteMessage(), EXPECTED_COMPLETE_MESSAGE, 
                "Checkout completion message was incorrect.");
    }

    @Test
    public void testCheckoutWithEmptyFirstName() {
        // Step 1: Log in with valid credentials
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASSWORD);

        // Step 2: Add a product to the cart and navigate to the Cart page
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart(PRODUCT_NAME);
        inventoryPage.openCart();

        // Step 3: Navigate to the Checkout page
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        // Step 4: Fill in only the Last Name and Zip/Postal code, leaving First Name empty
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterFirstName(""); // Explicitly leave empty
        checkoutPage.enterLastName(LAST_NAME);
        checkoutPage.enterPostalCode(POSTAL_CODE);
        checkoutPage.clickContinue();

        // Step 5: Assert that the correct error validation message is displayed
        Assert.assertEquals(checkoutPage.getErrorMessage(), EXPECTED_ERROR_MESSAGE, 
                "Validation error message for missing first name was incorrect.");
    }
}
