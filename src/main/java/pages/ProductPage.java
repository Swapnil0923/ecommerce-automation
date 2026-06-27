package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators (update based on actual site)
    private By searchBox        = By.id("search");
    private By searchButton     = By.xpath("//button[@type='submit' and contains(@class,'search')]");
    private By productList      = By.className("product-item");
    private By addToCartButton  = By.xpath("(//button[contains(text(),'Add to Cart')])[1]");
    private By cartCount        = By.className("cart-count");
    private By productTitle     = By.className("product-title");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void searchProduct(String productName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox)).clear();
        driver.findElement(searchBox).sendKeys(productName);
        driver.findElement(searchButton).click();
        System.out.println("Searched for: " + productName);
    }

    public int getProductCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productList));
        List<WebElement> products = driver.findElements(productList);
        return products.size();
    }

    public void addFirstProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        System.out.println("Product added to cart.");
    }

    public String getCartCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartCount));
        return driver.findElement(cartCount).getText();
    }

    public boolean isProductDisplayed(String productName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
        List<WebElement> titles = driver.findElements(productTitle);
        return titles.stream().anyMatch(t -> t.getText().toLowerCase().contains(productName.toLowerCase()));
    }
}
