package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID1ValidLoginLocators;
import pageLocators.ID2UsernameValidPasswordInvalidLocators;

public class ID2UsernameValidPasswordInvalidPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID2UsernameValidPasswordInvalidPage(WebDriver driver){
        this.driver= driver;
        elementHelper=new ElementHelper(driver);
    }

    public void fillUsername(String usernameValue) {
        elementHelper.fillLocator(ID2UsernameValidPasswordInvalidLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("A fost completat user-ul: " + usernameValue);
    }

    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID2UsernameValidPasswordInvalidLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("A fost completată parola.");
    }

    public void clickLogin() {
        elementHelper.clickLocator(ID2UsernameValidPasswordInvalidLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login.");
    }
}
