package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.DriverFactory;

/**
 * Parent class for all test classes. It gives every test a fresh browser session.
 */
public abstract class BaseTest {
    protected WebDriver driver;

    /** Creates the browser before each independent test method. */
    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createChromeDriver();
    }

    /** Closes the browser after each test, even if an assertion fails. */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver(driver);
    }
}
