package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import opencart_pages.DashboardPage;
import opencart_pages.RegistrationPage;

public class TestMissingPrivacyPolicy extends TestBase {

    @Test
    public void testMissingPrivacyPolicy() {
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.openMyAccountMenu();
        dashboard.goToRegisterPage();

        RegistrationPage registration = new RegistrationPage(driver);
        registration.enterFirstName("Test");
        registration.enterLastName("Testing");
        registration.enterEmail("admin" + System.currentTimeMillis() + "@example.com");
        registration.enterPassword("Password123");
        registration.clickContinue();

        Assert.assertTrue(
                registration.getWarningMessage().contains("You must agree to the Privacy Policy"),
                "Expected privacy policy warning not displayed."
        );
    }
}
