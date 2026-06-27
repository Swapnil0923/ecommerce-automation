package tests;

import pages.LoginPage;
import utils.BaseTest;
import utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // TC_LOGIN_001: Valid login
    @Test(priority = 1, description = "TC_LOGIN_001 - Verify successful login with valid credentials")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
            ConfigReader.getProperty("valid.email"),
            ConfigReader.getProperty("valid.password")
        );
        Assert.assertTrue(loginPage.isLoginSuccessful(),
            "Login should be successful with valid credentials.");
        System.out.println("PASS: Valid login successful.");
    }

    // TC_LOGIN_002: Invalid password
    @Test(priority = 2, description = "TC_LOGIN_002 - Verify error message for invalid password")
    public void testInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
            ConfigReader.getProperty("valid.email"),
            "WrongPassword@123"
        );
        String error = loginPage.getErrorMessage();
        Assert.assertFalse(error.isEmpty(),
            "Error message should appear for invalid password.");
        System.out.println("PASS: Error message shown - " + error);
    }

    // TC_LOGIN_003: Empty email
    @Test(priority = 3, description = "TC_LOGIN_003 - Verify error for empty email field")
    public void testEmptyEmail() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", ConfigReader.getProperty("valid.password"));
        String error = loginPage.getErrorMessage();
        Assert.assertFalse(error.isEmpty(),
            "Error message should appear for empty email.");
        System.out.println("PASS: Error message shown - " + error);
    }

    // TC_LOGIN_004: Empty password
    @Test(priority = 4, description = "TC_LOGIN_004 - Verify error for empty password field")
    public void testEmptyPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getProperty("valid.email"), "");
        String error = loginPage.getErrorMessage();
        Assert.assertFalse(error.isEmpty(),
            "Error message should appear for empty password.");
        System.out.println("PASS: Error shown for empty password.");
    }

    // TC_LOGIN_005: Invalid email format
    @Test(priority = 5, description = "TC_LOGIN_005 - Verify error for invalid email format")
    public void testInvalidEmailFormat() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalidemail", ConfigReader.getProperty("valid.password"));
        String error = loginPage.getErrorMessage();
        Assert.assertFalse(error.isEmpty(),
            "Error message should appear for invalid email format.");
        System.out.println("PASS: Error shown for invalid email format.");
    }
}
