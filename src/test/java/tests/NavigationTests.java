package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.PracticePage;

/**
 * Verifies header navigation and navigation to a functional exercise page.
 */
public class NavigationTests extends BaseTest {

    /** Users should be able to move from the site home page to the Practice page. */
    @Test(description = "Header navigation opens the Practice page")
    public void shouldNavigateToPracticePage() {
        PracticePage practicePage = new HomePage(driver).open().goToPracticePage();

        Assert.assertEquals(practicePage.getHeading(), "Practice", "Practice page heading should be displayed.");
    }

    /** Users should be able to continue from the practice catalogue to the login exercise. */
    @Test(description = "Practice page opens the login exercise")
    public void shouldNavigateFromPracticeToLoginExercise() {
        PracticePage practicePage = new HomePage(driver).open().goToPracticePage();
        LoginPage loginPage = practicePage.openLoginExercise();

        Assert.assertTrue(driver.getCurrentUrl().contains("practice-test-login"), "Login exercise URL should be opened.");
        Assert.assertNotNull(loginPage, "Navigation should return a LoginPage object.");
    }
}
