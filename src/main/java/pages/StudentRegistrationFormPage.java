package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for DemoQA's student registration form.
 */
public class StudentRegistrationFormPage extends BasePage {
    private static final String FORM_URL = "https://demoqa.com/automation-practice-form";

    private final By firstNameField = By.id("firstName");
    private final By lastNameField = By.id("lastName");
    private final By emailField = By.id("userEmail");
    private final By maleGenderLabel = By.cssSelector("label[for='gender-radio-1']");
    private final By mobileField = By.id("userNumber");
    private final By submitButton = By.id("submit");
    private final By successModalTitle = By.id("example-modal-sizes-title-lg");

    /** Creates a registration page object for the supplied browser. */
    public StudentRegistrationFormPage(WebDriver driver) {
        super(driver);
    }

    /** Opens the registration form and waits for the first required field. */
    public StudentRegistrationFormPage open() {
        driver.get(FORM_URL);
        waitForVisible(firstNameField);
        return this;
    }

    /** Attempts to submit without mandatory values to trigger client-side validation. */
    public void submitBlankForm() {
        clickWithOverlayFallback(submitButton);
    }

    /** Completes the minimum mandatory fields and submits the form. */
    public void submitValidRegistration(String firstName, String lastName, String email, String mobile) {
        waitForVisible(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(emailField).sendKeys(email);
        waitForClickable(maleGenderLabel).click();
        driver.findElement(mobileField).sendKeys(mobile);
        clickWithOverlayFallback(submitButton);
    }

    /** Returns true when DemoQA visually marks the first required field invalid. */
    public boolean isFirstNameMarkedInvalid() {
        return waitForVisible(firstNameField).getAttribute("class").contains("is-invalid");
    }

    /** Reads the browser-provided validation message for the required first-name field. */
    public String getFirstNameValidationMessage() {
        return (String) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validationMessage;", waitForVisible(firstNameField));
    }

    /** Returns the success message from the submitted-registration modal. */
    public String getSubmissionSuccessMessage() {
        return waitForVisible(successModalTitle).getText();
    }
}
