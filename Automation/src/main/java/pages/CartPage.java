package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Static WebElements located via PageFactory
    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    // Constructor to initialize PageFactory and explicit wait
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Private helper method to locate the Remove button for a specific product dynamically
    private WebElement getRemoveButton(String productName) {
        String xpath = String.format(
            "//div[@class='inventory_item_name' and text()='%s']/ancestor::div[@class='cart_item']//button", 
            productName
        );
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
    }

    public void removeProduct(String productName) {
        WebElement removeButton = getRemoveButton(productName);
        wait.until(ExpectedConditions.elementToBeClickable(removeButton));
        removeButton.click();

        // Best Practice: Wait for the product name element to become invisible (disappear) to prevent timing issues
        String xpath = String.format("//div[@class='inventory_item_name' and text()='%s']", productName);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(xpath)));
    }

    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
        checkoutButton.click();
    }

    public void clickContinueShopping() {
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton));
        continueShoppingButton.click();
    }

    public boolean isProductDisplayed(String productName) {
        String xpath = String.format("//div[@class='inventory_item_name' and text()='%s']", productName);
        
        // Use findElements to check presence instantly without throwing NoSuchElementException or triggering waits
        List<WebElement> elements = driver.findElements(By.xpath(xpath));
        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }
}
