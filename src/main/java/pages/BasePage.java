package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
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

    /**
     * Clicks an element after scrolling it into view. A JavaScript fallback handles
     * public demo-site advertisements that occasionally cover otherwise valid controls.
     */
    protected void clickWithOverlayFallback(By locator) {
        WebElement element = waitForClickable(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        try {
            element.click();
        } catch (ElementClickInterceptedException exception) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }
}
