package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.StudentRegistrationFormPage;

/**
 * Covers successful registration and invalid required-field validation on
 * DemoQA.
 */
public class FormValidationTests extends BaseTest {

    /** A completed form should display its submission confirmation modal. */
    @Test(description = "Valid registration form submission succeeds")
    public void shouldSubmitValidRegistrationForm() {
        StudentRegistrationFormPage formPage = new StudentRegistrationFormPage(driver).open();
        formPage.submitValidRegistration("Asha", "Sharma", "asha.sharma@example.com", "9876543210");

        Assert.assertEquals(formPage.getSubmissionSuccessMessage(), "Thanks for submitting the form",
                "Successful form submission should show its confirmation message.");
    }

    /**
     * A blank required field should be marked invalid and expose a browser
     * validation message.
     */
    @Test(description = "Blank mandatory registration fields show validation")
    public void shouldValidateBlankRequiredFields() {
        StudentRegistrationFormPage formPage = new StudentRegistrationFormPage(driver).open();
        formPage.submitBlankForm();

        String validationMessage = formPage.getFirstNameValidationMessage();

        Assert.assertFalse(validationMessage.isBlank(),
                "Browser should display a validation message for the required First Name field.");
    }
}
