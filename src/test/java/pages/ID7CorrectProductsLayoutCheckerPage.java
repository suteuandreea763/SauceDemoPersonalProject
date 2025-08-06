package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pageLocators.ID6SessionLogoutRedirectLocators;
import pageLocators.ID7CorrectProductsLayoutCheckerLocators;

import java.util.List;

public class ID7CorrectProductsLayoutCheckerPage {
    private WebDriver driver;
    private ElementHelper elementHelper;


    public ID7CorrectProductsLayoutCheckerPage(WebDriver driver) {
        this.driver = driver;
        elementHelper = new ElementHelper(driver);
    }

    public void fillUsername(String usernameValue) {
        elementHelper.fillLocator(ID6SessionLogoutRedirectLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("A fost completat user-ul " + usernameValue);
    }

    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID6SessionLogoutRedirectLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("A fost completată parola.");
    }

    public void clickLogin() {
        elementHelper.clickLocator(ID6SessionLogoutRedirectLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login");
    }

    public int getProductCount() {
        return driver.findElements(ID7CorrectProductsLayoutCheckerLocators.productItems).size();
    }

    public boolean allProductsAreDisplayed() {
        List<WebElement> products = driver.findElements(ID7CorrectProductsLayoutCheckerLocators.productItems);
        for (WebElement product : products) {
            if (!product.isDisplayed()) {
                return false;
            }
        }
        return true;
    }

}
