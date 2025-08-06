package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID6SessionLogoutRedirectLocators;

public class ID6SessionLogoutRedirectPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID6SessionLogoutRedirectPage(WebDriver driver){
        this.driver=driver;
        elementHelper=new ElementHelper(driver);
    }

    public void fillUsername (String usernameValue){
        elementHelper.fillLocator(ID6SessionLogoutRedirectLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("A fost completat user-ul " + usernameValue);
    }

    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID6SessionLogoutRedirectLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("A fost completată parola.");
    }

    public void clickLogin(){
        elementHelper.clickLocator(ID6SessionLogoutRedirectLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login");
    }

    public void clickBurgerMenuElement(){
        elementHelper.clickLocator(ID6SessionLogoutRedirectLocators.burgerMenuElement);
        LoggerUtility.infoTest("S-a dat click pe burger Menu");
    }

    public void logoutElement(){
        elementHelper.clickLocator(ID6SessionLogoutRedirectLocators.logoutElement);
        LoggerUtility.infoTest("S-a dat click pe logout");
    }
}
