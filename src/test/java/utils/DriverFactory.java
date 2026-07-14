package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Creates and closes browser instances in one reusable location.
 */
public final class DriverFactory {

    private DriverFactory() {
        // Utility classes should not be instantiated.
    }

    /**
     * Creates a configured Chrome browser. Set -Dheadless=false to watch the run locally.
     *
     * @return a ready-to-use Chrome WebDriver instance
     */
    public static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,900");
        options.addArguments("--disable-notifications");

        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            options.addArguments("--headless=new");
        }

        return new ChromeDriver(options);
    }

    /**
     * Safely ends a browser session without hiding the original cleanup failure.
     *
     * @param driver the browser to close; may be null when setup failed
     */
    public static void quitDriver(WebDriver driver) {
        if (driver != null) {
            try {
                driver.quit();
            } catch (RuntimeException exception) {
                System.err.println("Unable to close browser cleanly: " + exception.getMessage());
            }
        }
    }
}
