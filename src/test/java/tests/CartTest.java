package tests;

import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import utils.BaseTest;
import utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @BeforeMethod
    public void loginAndAddProduct() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
            ConfigReader.getProperty("valid.email"),
            ConfigReader.getProperty("valid.password")
        );
        ProductPage productPage = new ProductPage(driver);
        productPage.searchProduct("Laptop");
        productPage.addFirstProductToCart();
    }

    // TC_CART_001: View cart items
    @Test(priority = 1, description = "TC_CART_001 - Verify product appears in cart")
    public void testViewCartItems() {
        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();
        int itemCount = cartPage.getCartItemCount();
        Assert.assertTrue(itemCount > 0, "Cart should have at least 1 item.");
        System.out.println("PASS: Cart has " + itemCount + " item(s).");
    }

    // TC_CART_002: Remove item from cart
    @Test(priority = 2, description = "TC_CART_002 - Remove item from cart")
    public void testRemoveItemFromCart() {
        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();
        cartPage.removeFirstItem();
        Assert.assertTrue(cartPage.isCartEmpty() || cartPage.getCartItemCount() == 0,
            "Cart should be empty after removing the item.");
        System.out.println("PASS: Item removed; cart is empty.");
    }

    // TC_CART_003: Proceed to checkout
    @Test(priority = 3, description = "TC_CART_003 - Proceed to checkout from cart")
    public void testProceedToCheckout() {
        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();
        cartPage.proceedToCheckout();
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("checkout"),
            "URL should contain 'checkout' after proceeding.");
        System.out.println("PASS: Navigated to checkout. URL: " + currentUrl);
    }

    // TC_CART_004: Cart total is displayed
    @Test(priority = 4, description = "TC_CART_004 - Verify cart total is displayed")
    public void testCartTotalDisplayed() {
        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();
        String total = cartPage.getCartTotal();
        Assert.assertFalse(total.isEmpty(), "Cart total should be displayed.");
        System.out.println("PASS: Cart total shown - " + total);
    }
}
