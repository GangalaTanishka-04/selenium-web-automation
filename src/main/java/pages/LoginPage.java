package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Practice Test Automation login page.
 * It exposes business actions instead of leaking locators into tests.
 */
public class LoginPage extends BasePage {
    private static final String LOGIN_URL = "https://practicetestautomation.com/practice-test-login/";

    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By submitButton = By.id("submit");
    private final By errorMessage = By.id("error");

    /** Creates a page object for the supplied browser session. */
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /** Opens the login page and waits for its primary field to appear. */
    public LoginPage open() {
        driver.get(LOGIN_URL);
        waitForVisible(usernameField);
        return this;
    }

    /**
     * Enters credentials and submits the form.
     *
     * @param username username to enter
     * @param password password to enter
     */
    public void login(String username, String password) {
        waitForVisible(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        waitForClickable(submitButton).click();
    }

    /** Returns the visible validation message after an unsuccessful login. */
    public String getErrorMessage() {
        return waitForVisible(errorMessage).getText();
    }
}
