package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID8CartItemAdderLocators;
import pageLocators.ID9IndividualProductRemoverLocators;

public class ID9IndividualProductRemoverPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID9IndividualProductRemoverPage(WebDriver driver){
        this.driver=driver;
        elementHelper=new ElementHelper(driver);
    }

    public void fillUsername(String usernameValue) {
        elementHelper.fillLocator(ID9IndividualProductRemoverLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("A fost completat user-ul " + usernameValue);
    }

    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID9IndividualProductRemoverLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("A fost completată parola.");
    }

    public void clickLogin() {
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login");
    }

    public void addToCart1(){
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.addToCart1);
        LoggerUtility.infoTest("S-a adaugat primul produs in cos");
    }

    public void addToCart2(){
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.addToCart2);
        LoggerUtility.infoTest("S-a adaugat al doilea produs in cos");
    }

    public void addToCart3(){
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.addToCart3);
        LoggerUtility.infoTest("S-a adaugat al treilea produs in cos");
    }

    public void addToCart4(){
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.addToCart4);
        LoggerUtility.infoTest("S-a adaugat al patrulea produs in cos");
    }

    public void addToCart5(){
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.addToCart5);
        LoggerUtility.infoTest("S-a adaugat al cincilea produs in cos");
    }

    public void addToCart6(){
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.addToCart6);
        LoggerUtility.infoTest("S-a adaugat al saselea produs in cos");
    }

    public void removeFromCart1(){
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.removeFromCart1);
        LoggerUtility.infoTest("Primul produs a fost eliminat din cosul de cumparaturi");
    }

    public void removeFromCart2(){
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.removeFromCart2);
        LoggerUtility.infoTest("Al doilea produs a fost eliminat din cosul de cumparaturi");
    }

    public void removeFromCart3(){
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.removeFromCart3);
        LoggerUtility.infoTest("Al treilea produs a fost eliminat din cosul de cumparaturi");
    }

    public void removeFromCart4(){
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.removeFromCart4);
        LoggerUtility.infoTest("Al patrulea produs a fost eliminat din cosul de cumparaturi");
    }

    public void removeFromCart5(){
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.removeFromCart5);
        LoggerUtility.infoTest("Al cincilea produs a fost eliminat din cosul de cumparaturi");
    }

    public void removeFromCart6(){
        elementHelper.clickLocator(ID9IndividualProductRemoverLocators.removeFromCart6);
        LoggerUtility.infoTest("Al saselea produs a fost eliminat din cosul de cumparaturi");
    }
}
