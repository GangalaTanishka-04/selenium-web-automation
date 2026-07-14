package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SecureAreaPage;
import utils.ConfigReader;

/**
 * Covers positive login, negative login, and logout behavior.
 */
public class LoginTests extends BaseTest {

    /** Valid credentials should authenticate the user and show a success heading. */
    @Test(description = "Valid user can log in successfully")
    public void shouldLoginWithValidCredentials() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.login(ConfigReader.VALID_USERNAME, ConfigReader.VALID_PASSWORD);

        String heading = new SecureAreaPage(driver).getSuccessHeading();

        Assert.assertEquals(heading, "Logged In Successfully", "Successful login heading should be displayed.");
    }

    /** Invalid credentials should be rejected with a clear error message. */
    @Test(description = "Invalid password is rejected")
    public void shouldShowErrorForInvalidCredentials() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.login(ConfigReader.VALID_USERNAME, "InvalidPassword");

        Assert.assertEquals(loginPage.getErrorMessage(), "Your password is invalid!", "Invalid login error should match.");
    }

    /** A signed-in user should be returned to the login page after logout. */
    @Test(description = "Authenticated user can log out")
    public void shouldLogoutSuccessfully() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.login(ConfigReader.VALID_USERNAME, ConfigReader.VALID_PASSWORD);

        LoginPage loggedOutPage = new SecureAreaPage(driver).logout();

        Assert.assertTrue(driver.getCurrentUrl().contains("practice-test-login"), "Logout should return to the login page.");
        Assert.assertNotNull(loggedOutPage, "Logout should provide a login page object.");
    }
}
