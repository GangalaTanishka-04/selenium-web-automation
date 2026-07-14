package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the public Practice Test Automation home page.
 */
public class HomePage extends BasePage {
    private static final String HOME_URL = "https://practicetestautomation.com/";
    private final By pageHeading = By.tagName("h1");
    private final By practiceLink = By.cssSelector("#menu-item-20 a");

    /** Creates a home page object for the supplied browser. */
    public HomePage(WebDriver driver) {
        super(driver);
    }

    /** Opens the home page and waits for its main heading. */
    public HomePage open() {
        driver.get(HOME_URL);
        waitForVisible(pageHeading);
        return this;
    }

    /** Navigates through the site header to the Practice page. */
    public PracticePage goToPracticePage() {
        waitForClickable(practiceLink).click();
        return new PracticePage(driver);
    }
}
