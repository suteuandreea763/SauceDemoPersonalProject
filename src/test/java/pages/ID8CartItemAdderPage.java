package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID8CartItemAdderLocators;

public class ID8CartItemAdderPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public  ID8CartItemAdderPage(WebDriver driver){
        this.driver=driver;
        elementHelper=new ElementHelper(driver);
    }

    public void fillUsername(String usernameValue) {
        elementHelper.fillLocator(ID8CartItemAdderLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("A fost completat user-ul " + usernameValue);
    }

    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID8CartItemAdderLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("A fost completată parola.");
    }

    public void clickLogin() {
        elementHelper.clickLocator(ID8CartItemAdderLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login");
    }

    public void addToCart1(){
        elementHelper.clickLocator(ID8CartItemAdderLocators.addToCart1);
        LoggerUtility.infoTest("S-a adaugat primul produs in cos");
    }

    public void addToCart2(){
        elementHelper.clickLocator(ID8CartItemAdderLocators.addToCart2);
        LoggerUtility.infoTest("S-a adaugat al doilea produs in cos");
    }

    public void addToCart3(){
        elementHelper.clickLocator(ID8CartItemAdderLocators.addToCart3);
        LoggerUtility.infoTest("S-a adaugat al treilea produs in cos");
    }

    public void addToCart4(){
        elementHelper.clickLocator(ID8CartItemAdderLocators.addToCart4);
        LoggerUtility.infoTest("S-a adaugat al patrulea produs in cos");
    }

    public void addToCart5(){
        elementHelper.clickLocator(ID8CartItemAdderLocators.addToCart5);
        LoggerUtility.infoTest("S-a adaugat al cincilea produs in cos");
    }

    public void addToCart6(){
        elementHelper.clickLocator(ID8CartItemAdderLocators.addToCart6);
        LoggerUtility.infoTest("S-a adaugat al saselea produs in cos");
    }

    public void cartBadgeClick(){
        elementHelper.clickLocator(ID8CartItemAdderLocators.cartBadge);
        LoggerUtility.infoTest("S-a dat click pe cosul de cumparaturi");
    }

    public int getCartProductCount() {
        String badgeText = elementHelper.getTextFromLocator(ID8CartItemAdderLocators.cartBadge);
        try {
            return Integer.parseInt(badgeText);
        } catch (NumberFormatException e) {
            LoggerUtility.errorTest("Nu s-a putut converti badge-ul în număr!");
            return 0;
        }
    }

}


