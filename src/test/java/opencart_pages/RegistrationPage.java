package opencart_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class RegistrationPage {
     WebDriver driver;
     WebDriverWait wait;

    //Constructor
    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
     By firstNameInput = By.id("input-firstname");
     By lastNameInput = By.id("input-lastname");
     By emailInput = By.id("input-email");
     By passwordInput = By.id("input-password");
     By privacyPolicyCheckbox = By.name("agree");
     By continueButton = By.cssSelector("button.btn.btn-primary");

    // Warning locators
     By passwordWarning = By.xpath("//*[contains(text(),'Password must be between 6 and 40 characters')]");
     By emailWarning = By.xpath("//*[contains(text(),'E-Mail Address does not appear to be valid')]");

    // Actions
    public void enterFirstName(String firstName) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));
        input.clear();
        input.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameInput));
        input.clear();
        input.sendKeys(lastName);
    }

    public void enterEmail(String email) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        input.clear();
        input.sendKeys(email);
    }

    public void enterPassword(String password) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        input.clear();
        input.sendKeys(password);
    }

    public void acceptPrivacyPolicy() {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(privacyPolicyCheckbox));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkbox);

        try {
            checkbox.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
        }
    }

    public void clickContinue() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);

        try {
            button.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
        }
    }
    public void clickFinalContinue() {
        By continueAfterSuccess = By.xpath("//*[@id='content']/div/a");
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(continueAfterSuccess));
        button.click();
    }

    public String getPasswordWarning() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordWarning)).getText();
    }

    public String getEmailWarning() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emailWarning)).getText();
    }

    // Generic warning getter
    public String getWarningMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert.alert-danger.alert-dismissible")
        )).getText();
    }
}
