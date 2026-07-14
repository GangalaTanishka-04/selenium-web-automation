package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Shared Page Object behavior. It centralizes explicit waits for every page.
 */
public abstract class BasePage {
    protected final WebDriver driver;
    private final WebDriverWait wait;

    /** Creates shared page behavior for a browser session. */
    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Waits until an element is visible and returns it. */
    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Waits until an element is clickable and returns it. */
    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /** Waits until the current page address contains the supplied text. */
    protected boolean waitForUrlToContain(String expectedText) {
        return wait.until(ExpectedConditions.urlContains(expectedText));
    }
}
