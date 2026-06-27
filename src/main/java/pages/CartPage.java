package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By cartIcon         = By.className("cart-icon");
    private By cartItems        = By.className("cart-item");
    private By removeButton     = By.xpath("(//button[contains(text(),'Remove')])[1]");
    private By proceedCheckout  = By.xpath("//button[contains(text(),'Proceed to Checkout')]");
    private By cartTotal        = By.className("cart-total");
    private By emptyCartMsg     = By.className("empty-cart");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openCart() {
        driver.findElement(cartIcon).click();
    }

    public int getCartItemCount() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(cartItems));
            return driver.findElements(cartItems).size();
        } catch (Exception e) {
            return 0;
        }
    }

    public String getCartTotal() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartTotal));
        return driver.findElement(cartTotal).getText();
    }

    public void removeFirstItem() {
        wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();
        System.out.println("Item removed from cart.");
    }

    public void proceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedCheckout)).click();
        System.out.println("Proceeding to checkout.");
    }

    public boolean isCartEmpty() {
        try {
            return driver.findElement(emptyCartMsg).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
