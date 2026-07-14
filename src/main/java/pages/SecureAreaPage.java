package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the protected page shown after valid authentication.
 */
public class SecureAreaPage extends BasePage {

    private final By successHeading = By.tagName("h1");
    private final By logoutLink = By.linkText("Log out");

    /** Creates a page object for the current authenticated browser session. */
    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    /** Waits for the protected page and returns its heading text. */
    public String getSuccessHeading() {
        waitForUrlToContain("logged-in-successfully");
        return waitForVisible(successHeading).getText();
    }

    /** Logs the user out and returns a login page object for the redirected page. */
    public LoginPage logout() {
        waitForClickable(logoutLink).click();
        return new LoginPage(driver);
    }
}
