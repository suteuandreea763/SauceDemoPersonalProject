package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID10CheckoutRedirectionLocators;
import pageLocators.ID8CartItemAdderLocators;

public class ID10CheckoutRedirectionPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID10CheckoutRedirectionPage(WebDriver driver){
        this.driver=driver;
        elementHelper=new ElementHelper(driver);
    }

    public void fillUsername(String usernameValue) {
        elementHelper.fillLocator(ID10CheckoutRedirectionLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("A fost completat user-ul " + usernameValue);
    }

    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID10CheckoutRedirectionLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("A fost completată parola");
    }

    public void clickLogin() {
        elementHelper.clickLocator(ID10CheckoutRedirectionLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login");
    }

    public void addToCart1(){
        elementHelper.clickLocator(ID10CheckoutRedirectionLocators.addToCart1);
        LoggerUtility.infoTest("S-a adaugat primul produs in cos");
    }

    public void shoppingCartClick(){
        elementHelper.clickLocator(ID10CheckoutRedirectionLocators.shoppingCart);
        LoggerUtility.infoTest("S-a dat click pe cosul de cumparaturi");
    }

    public void checkoutButton(){
        elementHelper.clickLocator(ID10CheckoutRedirectionLocators.checkoutButton);
        LoggerUtility.infoTest("S-a dat click pe checkout");
    }

}
