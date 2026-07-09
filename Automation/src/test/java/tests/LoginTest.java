package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

import java.time.Duration;

public class LoginTest extends BaseTest {

    // Constants for test data and expectations
    private static final String VALID_USER = "standard_user";
    private static final String VALID_PASSWORD = "secret_sauce";
    private static final String EXPECTED_INVENTORY_URL = "https://www.saucedemo.com/inventory.html";
    
    private static final String ERROR_INVALID_PASSWORD = "Epic sadface: Username and password do not match any user in this service";
    private static final String ERROR_EMPTY_FIELDS = "Epic sadface: Username is required";

    @Test
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASSWORD);

        // Best Practice: Explicitly wait for the redirect URL to load before asserting to avoid race conditions (flakiness)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlToBe(EXPECTED_INVENTORY_URL));

        // Assert that the URL matches the expected inventory path
        Assert.assertEquals(driver.getCurrentUrl(), EXPECTED_INVENTORY_URL, 
                "Login was not successful or did not redirect to the inventory page.");
    }

    @Test
    public void testInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, "wrong_password");

        // Assert the correct error message is shown for invalid password (wait is handled inside LoginPage.getErrorMessage())
        Assert.assertEquals(loginPage.getErrorMessage(), ERROR_INVALID_PASSWORD, 
                "Error message for invalid password was incorrect.");
    }

    @Test
    public void testEmptyUsernameAndPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");

        // Assert the correct error message is shown when username is blank (wait is handled inside LoginPage.getErrorMessage())
        Assert.assertEquals(loginPage.getErrorMessage(), ERROR_EMPTY_FIELDS, 
                "Error message for empty credentials was incorrect.");
    }

    @Test
    public void testSuccessfulLogout() {
        // Step 1: Log in with valid credentials
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASSWORD);

        // Step 2: Open side menu and click Logout
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.openMenu();
        inventoryPage.clickLogout();

        // Best Practice: Explicitly wait for the redirect back to the Login page URL
        String expectedLoginUrl = "https://www.saucedemo.com/";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlToBe(expectedLoginUrl));

        // Step 3: Assertions to verify logout was successful
        Assert.assertEquals(driver.getCurrentUrl(), expectedLoginUrl, 
                "Did not redirect back to the login page after logging out.");
        Assert.assertTrue(loginPage.isUsernameFieldDisplayed(), 
                "Username field was not displayed on the login page after logging out.");
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), 
                "Password field was not displayed on the login page after logging out.");
    }
}
