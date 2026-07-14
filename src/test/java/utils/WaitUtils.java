package utils;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Provides reusable explicit-wait operations. Tests never use Thread.sleep().
 */
public class WaitUtils {
    private final WebDriverWait wait;

    /**
     * Builds a wait helper for one browser session.
     *
     * @param driver active browser session
     */
    public WaitUtils(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.EXPLICIT_WAIT_SECONDS));
    }

    /** Waits until an element can be clicked and returns it. */
    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /** Waits until an element is visible and returns it. */
    public WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Waits until the current address contains an expected path or text. */
    public boolean waitForUrlToContain(String expectedText) {
        return wait.until(ExpectedConditions.urlContains(expectedText));
    }
}
