package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import opencart_pages.RegistrationPage;
import opencart_pages.DashboardPage;

public class Logout extends TestBase {

    @Test
    public void testUserLogout() {
        driver.get("http://localhost/opencartProject/index.php?route=account/register");

        // Step 1: Register new account
        RegistrationPage registration = new RegistrationPage(driver);
        registration.enterFirstName("Alaa");
        registration.enterLastName("NourEldien");
        registration.enterEmail("alaa" + System.currentTimeMillis() + "@example.com");
        registration.enterPassword("Password123");
        registration.acceptPrivacyPolicy();
        registration.clickContinue();
        registration.clickFinalContinue();

        // Step 2: Open My Account menu
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.openMyAccountMenu();

        // Step 3: Logout
        dashboard.clickLogout();

        // Step 4: Assert by exact URL
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl, "http://localhost/opencartProject/index.php?route=account/logout&language=en-gb","");


    }
}
