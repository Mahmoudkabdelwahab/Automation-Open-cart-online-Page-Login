package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import opencart_pages.DashboardPage;
import opencart_pages.RegistrationPage;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class TestSuccessfulRegistration extends TestBase {

    @Test
    public void testSuccessfulRegistration() {
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.openMyAccountMenu();
        dashboard.goToRegisterPage();

        RegistrationPage registration = new RegistrationPage(driver);
        registration.enterFirstName("Alaa");
        registration.enterLastName("NourEldien");
        registration.enterEmail("Alaa" + System.currentTimeMillis() + "@gmail.com");
        registration.enterPassword("Password123");
        registration.acceptPrivacyPolicy();
        registration.clickContinue();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.urlContains("route=account/success"));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("route=account/success"),
                "Expected success page, but got: " + currentUrl
        );
    }
}
