package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import opencart_pages.DashboardPage;
import opencart_pages.RegistrationPage;

public class TestInvalidEmailFormat extends TestBase {

    @Test
    public void testInvalidEmailFormat() {
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.openMyAccountMenu();
        dashboard.goToRegisterPage();

        RegistrationPage registration = new RegistrationPage(driver);
        registration.enterFirstName("Alaa");
        registration.enterLastName("NourEldien");
        registration.enterEmail("abc@mgail"); // invalid email format
        registration.enterPassword("Password123");
        registration.acceptPrivacyPolicy();
        registration.clickContinue();


        Assert.assertTrue(
                registration.getEmailWarning().contains("E-Mail Address does not appear to be valid"),
                "Expected invalid email warning not displayed."
        );
    }
}
