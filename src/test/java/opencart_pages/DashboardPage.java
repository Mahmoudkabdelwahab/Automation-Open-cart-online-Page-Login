package opencart_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class DashboardPage {
     WebDriver driver;
     WebDriverWait wait;

    //Constructor
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
     By myAccountMenu = By.xpath("//span[text()='My Account']");
     By registerLink = By.linkText("Register");
     By logoutLink = By.xpath("//*[@id='top']/div/div/div[2]/ul/li[2]/div/ul/li[5]/a");

    // Actions
    public void openMyAccountMenu() {
        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(myAccountMenu));
        menu.click();
    }

    public void goToRegisterPage() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(registerLink));
        link.click();
    }

    public void clickLogout() {
        WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        logout.click();
    }
}
