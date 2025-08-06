package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID3UsernameValidEmptyPasswordLocators;

public class ID3UsernameValidEmptyPasswordPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID3UsernameValidEmptyPasswordPage(WebDriver driver) {
        this.driver = driver;
        elementHelper = new ElementHelper(driver);
    }

    public void fillUsername(String usernameValue) {
        elementHelper.fillLocator(ID3UsernameValidEmptyPasswordLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("A fost completat user-ul: " + usernameValue);
    }

    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID3UsernameValidEmptyPasswordLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("A fost completată parola.");
    }

    public void clickLogin() {
        elementHelper.clickLocator(ID3UsernameValidEmptyPasswordLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login.");
    }

}
