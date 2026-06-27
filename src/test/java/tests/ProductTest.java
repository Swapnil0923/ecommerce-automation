package tests;

import pages.LoginPage;
import pages.ProductPage;
import utils.BaseTest;
import utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @BeforeMethod
    public void loginFirst() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
            ConfigReader.getProperty("valid.email"),
            ConfigReader.getProperty("valid.password")
        );
    }

    // TC_PRODUCT_001: Search valid product
    @Test(priority = 1, description = "TC_PRODUCT_001 - Search for a valid product")
    public void testSearchValidProduct() {
        ProductPage productPage = new ProductPage(driver);
        productPage.searchProduct("Laptop");
        int count = productPage.getProductCount();
        Assert.assertTrue(count > 0, "At least one product should appear in search results.");
        System.out.println("PASS: Found " + count + " products for 'Laptop'.");
    }

    // TC_PRODUCT_002: Search invalid product
    @Test(priority = 2, description = "TC_PRODUCT_002 - Search for a product that does not exist")
    public void testSearchInvalidProduct() {
        ProductPage productPage = new ProductPage(driver);
        productPage.searchProduct("xyznonexistentproduct999");
        int count = productPage.getProductCount();
        Assert.assertEquals(count, 0, "No products should appear for invalid search.");
        System.out.println("PASS: No results for invalid search.");
    }

    // TC_PRODUCT_003: Add product to cart
    @Test(priority = 3, description = "TC_PRODUCT_003 - Add first product to cart")
    public void testAddProductToCart() {
        ProductPage productPage = new ProductPage(driver);
        productPage.searchProduct("Laptop");
        productPage.addFirstProductToCart();
        String cartCount = productPage.getCartCount();
        Assert.assertEquals(cartCount, "1", "Cart count should be 1 after adding a product.");
        System.out.println("PASS: Product added to cart. Cart count: " + cartCount);
    }

    // TC_PRODUCT_004: Case-insensitive search
    @Test(priority = 4, description = "TC_PRODUCT_004 - Verify search is case insensitive")
    public void testCaseInsensitiveSearch() {
        ProductPage productPage = new ProductPage(driver);
        productPage.searchProduct("LAPTOP");
        int count = productPage.getProductCount();
        Assert.assertTrue(count > 0, "Search should work regardless of case.");
        System.out.println("PASS: Case-insensitive search returned " + count + " results.");
    }
}
