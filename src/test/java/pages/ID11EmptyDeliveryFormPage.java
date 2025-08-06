package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID11EmptyDeliveryFormLocators;

public class ID11EmptyDeliveryFormPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID11EmptyDeliveryFormPage(WebDriver driver){
        this.driver=driver;
        elementHelper=new ElementHelper(driver);
    }

    public void fillUsername(String usernameValue) {
        elementHelper.fillLocator(ID11EmptyDeliveryFormLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("A fost completat user-ul " + usernameValue);
    }

    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID11EmptyDeliveryFormLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("A fost completată parola");
    }

    public void clickLogin() {
        elementHelper.clickLocator(ID11EmptyDeliveryFormLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login");
    }

    public void addToCart1(){
        elementHelper.clickLocator(ID11EmptyDeliveryFormLocators.addToCart1);
        LoggerUtility.infoTest("S-a adaugat un produs in cos");
    }

    public void shoppingCartClick(){
        elementHelper.clickLocator(ID11EmptyDeliveryFormLocators.shoppingCart);
        LoggerUtility.infoTest("S-a dat click pe cosul de cumparaturi");
    }

    public void checkoutButton(){
        elementHelper.clickLocator(ID11EmptyDeliveryFormLocators.checkoutButton);
        LoggerUtility.infoTest("S-a dat click pe checkout");
    }

    public void fillFirstName(String firstNameValue) {
        elementHelper.fillLocator(ID11EmptyDeliveryFormLocators.firstName, firstNameValue);
        LoggerUtility.infoTest("A fost completat campul first name " + firstNameValue);
    }

    public void fillLastName(String lastNameValue) {
        elementHelper.fillLocator(ID11EmptyDeliveryFormLocators.lastName, lastNameValue);
        LoggerUtility.infoTest("A fost completat campul last name " + lastNameValue);
    }

    public void fillPostalCode(String postalCodeValue) {
        elementHelper.fillLocator(ID11EmptyDeliveryFormLocators.postalCode,postalCodeValue);
        LoggerUtility.infoTest("A fost completat campul postal code" + postalCodeValue);
    }

    public void continueButton(){
        elementHelper.clickLocator(ID11EmptyDeliveryFormLocators.continueButton);
        LoggerUtility.infoTest("S-a dat click pe continue");
    }

    public String getErrorMessageText() {
        return elementHelper.getTextFromLocator(ID11EmptyDeliveryFormLocators.errorMessage);
    }
}
