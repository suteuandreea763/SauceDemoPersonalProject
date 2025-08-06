package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID4UsernameInvalidPasswordValidLocators;

public class ID4UsernameInvalidPasswordValidPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID4UsernameInvalidPasswordValidPage(WebDriver driver) {
        this.driver = driver;
        elementHelper = new ElementHelper(driver);
    }

    public void fillUsername(String usernameValue) {
        elementHelper.fillLocator(ID4UsernameInvalidPasswordValidLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("A fost completat user-ul: " + usernameValue);
    }

    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID4UsernameInvalidPasswordValidLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("A fost completată parola.");
    }

    public void clickLogin() {
        elementHelper.clickLocator(ID4UsernameInvalidPasswordValidLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login.");
    }

}

