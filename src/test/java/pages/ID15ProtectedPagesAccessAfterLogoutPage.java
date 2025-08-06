package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pageLocators.ID15ProtectedPagesAccessAfterLogoutLocators;

public class ID15ProtectedPagesAccessAfterLogoutPage {
    private WebDriver driver;

    public ID15ProtectedPagesAccessAfterLogoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String username, String password) {
        driver.findElement(ID15ProtectedPagesAccessAfterLogoutLocators.usernameField).sendKeys(username);
        driver.findElement(ID15ProtectedPagesAccessAfterLogoutLocators.passwordField).sendKeys(password);
        driver.findElement(ID15ProtectedPagesAccessAfterLogoutLocators.loginButton).click();
    }

    public void logout() {
        driver.findElement(ID15ProtectedPagesAccessAfterLogoutLocators.menuButton).click();
        WebElement logoutBtn = driver.findElement(ID15ProtectedPagesAccessAfterLogoutLocators.logoutButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", logoutBtn);
    }
}

