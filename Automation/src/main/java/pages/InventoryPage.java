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

public class InventoryPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Static WebElements using PageFactory
    @FindBy(className = "shopping_cart_link")
    private WebElement cartLink;

    // PageFactory maps a matching List to prevent NoSuchElementException when elements are absent
    @FindBy(className = "shopping_cart_badge")
    private List<WebElement> cartBadgeList;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    // Constructor to initialize elements and explicit wait
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Private helper method to locate the button for a specific product dynamically
    private WebElement getProductButton(String productName) {
        String xpath = String.format(
            "//div[@class='inventory_item_name' and text()='%s']/ancestor::div[@class='inventory_item_description']//button", 
            productName
        );
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
    }

    public void addProductToCart(String productName) {
        WebElement button = getProductButton(productName);
        wait.until(ExpectedConditions.elementToBeClickable(button));
        if (button.getText().equalsIgnoreCase("Add to cart")) {
            button.click();
        }
        // Explicit wait to ensure the button text transitions to "Remove"
        wait.until(ExpectedConditions.textToBePresentInElement(button, "Remove"));
    }

    public void removeProductFromCart(String productName) {
        WebElement button = getProductButton(productName);
        wait.until(ExpectedConditions.elementToBeClickable(button));
        if (button.getText().equalsIgnoreCase("Remove")) {
            button.click();
        }
        // Explicit wait to ensure the button text transitions back to "Add to cart"
        wait.until(ExpectedConditions.textToBePresentInElement(button, "Add to cart"));
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink));
        cartLink.click();
    }

    public int getCartBadgeCount() {
        // If the badge list is empty, it means there are no items in the cart (count is 0)
        if (cartBadgeList.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(cartBadgeList.get(0).getText());
    }

    public boolean isProductAdded(String productName) {
        WebElement button = getProductButton(productName);
        return button.getText().equalsIgnoreCase("Remove");
    }

    public boolean isProductRemoved(String productName) {
        WebElement button = getProductButton(productName);
        return button.getText().equalsIgnoreCase("Add to cart");
    }

    public void openMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(menuButton));
        menuButton.click();
    }

    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        logoutLink.click();
    }
}
