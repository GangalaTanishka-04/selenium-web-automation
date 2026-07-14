package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Practice Test Automation practice catalogue.
 */
public class PracticePage extends BasePage {
    private final By pageHeading = By.tagName("h1");
    private final By loginPageLink = By.linkText("Test Login Page");

    /** Creates a practice page object for the supplied browser. */
    public PracticePage(WebDriver driver) {
        super(driver);
    }

    /** Returns the main page heading after navigation completes. */
    public String getHeading() {
        return waitForVisible(pageHeading).getText();
    }

    /** Opens the login exercise from the practice catalogue. */
    public LoginPage openLoginExercise() {
        waitForClickable(loginPageLink).click();
        return new LoginPage(driver);
    }
}
