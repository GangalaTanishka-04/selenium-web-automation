package utils;

/**
 * Holds environment-independent configuration values used by the tests.
 * Keeping URLs and test data here makes later maintenance simpler.
 */
public final class ConfigReader {

    public static final String BASE_URL = "https://practicetestautomation.com";
    public static final String VALID_USERNAME = "student";
    public static final String VALID_PASSWORD = "Password123";
    public static final int EXPLICIT_WAIT_SECONDS = 10;

    private ConfigReader() {
        // Utility classes should not be instantiated.
    }
}
