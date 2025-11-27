package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import opencart_pages.DashboardPage;
import opencart_pages.RegistrationPage;

public class TestPasswordTooShort extends TestBase {

    @Test
    public void testPasswordTooShort() {
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.openMyAccountMenu();
        dashboard.goToRegisterPage();

        RegistrationPage registration = new RegistrationPage(driver);
        registration.enterFirstName("test");
        registration.enterLastName("testing");
        registration.enterEmail("tester" + System.currentTimeMillis() + "@example.com");
        registration.enterPassword("123"); // too short
        registration.acceptPrivacyPolicy();
        registration.clickContinue();

        Assert.assertTrue(
                registration.getPasswordWarning().contains("Password must be between 6 and 40 characters"),
                "Expected password length warning not displayed."
        );
    }
}
