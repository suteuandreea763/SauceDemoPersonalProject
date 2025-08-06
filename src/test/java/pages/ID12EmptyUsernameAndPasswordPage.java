package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID12EmptyUsernameAndPasswordLocators;

public class ID12EmptyUsernameAndPasswordPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID12EmptyUsernameAndPasswordPage(WebDriver driver){
        this.driver=driver;
        elementHelper=new ElementHelper(driver);
    }

    public void fillUsername(String usernameValue) {
        elementHelper.fillLocator(ID12EmptyUsernameAndPasswordLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("Campul username a ramas necompletat");
    }

    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID12EmptyUsernameAndPasswordLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("Campul password a ramas necompletat");
    }

    public void clickLogin() {
        elementHelper.clickLocator(ID12EmptyUsernameAndPasswordLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login");
    }

    public String getLoginErrorMessage() {
        return elementHelper.getTextFromLocator(ID12EmptyUsernameAndPasswordLocators.loginErrorMessage);
    }

}
