package pages;

import org.openqa.selenium.WebDriver;
import pageLocators.ID14MainPagesLoadTimeLocators;

    public class ID14MainPagesLoadTimePage {
        WebDriver driver;

        public ID14MainPagesLoadTimePage(WebDriver driver) {
            this.driver = driver;
        }

        public void login(String username, String password) {
            driver.findElement(ID14MainPagesLoadTimeLocators.username).sendKeys(username);
            driver.findElement(ID14MainPagesLoadTimeLocators.password).sendKeys(password);
            driver.findElement(ID14MainPagesLoadTimeLocators.loginButton).click();
        }
    }



