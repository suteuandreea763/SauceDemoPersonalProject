package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import pageLocators.ID11EmptyDeliveryFormLocators;
import pageLocators.ID21ThankYouMessageLocators;
import pageLocators.ID22PlaceOrderWithoutItemsLocators;

public class ID22PlaceOrderWithoutItemsPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID22PlaceOrderWithoutItemsPage(WebDriver driver){
        this.driver=driver;
        elementHelper=new ElementHelper(driver);
    }


    public void fillUsername(String usernameValue) {
        elementHelper.fillLocator(ID22PlaceOrderWithoutItemsLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("A fost completat user-ul " + usernameValue);
    }

    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID22PlaceOrderWithoutItemsLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("A fost completată parola");
    }

    public void clickLogin() {
        elementHelper.clickLocator(ID22PlaceOrderWithoutItemsLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login");
    }

    public void shoppingCartClick(){
        elementHelper.clickLocator(ID22PlaceOrderWithoutItemsLocators.shoppingCart);
        LoggerUtility.infoTest("S-a dat click pe cosul de cumparaturi");
    }

    public void checkoutButton(){
        elementHelper.clickLocator(ID22PlaceOrderWithoutItemsLocators.checkoutButton);
        LoggerUtility.infoTest("S-a dat click pe checkout");
    }

    public void fillFirstName(String firstNameValue) {
        elementHelper.fillLocator(ID22PlaceOrderWithoutItemsLocators.firstName, firstNameValue);
        LoggerUtility.infoTest("A fost completat campul first name " + firstNameValue);
    }

    public void fillLastName(String lastNameValue) {
        elementHelper.fillLocator(ID22PlaceOrderWithoutItemsLocators.lastName, lastNameValue);
        LoggerUtility.infoTest("A fost completat campul last name " + lastNameValue);
    }

    public void fillPostalCode(String postalCodeValue) {
        elementHelper.fillLocator(ID22PlaceOrderWithoutItemsLocators.postalCode,postalCodeValue);
        LoggerUtility.infoTest("A fost completat campul postal code" + postalCodeValue);
    }

    public void continueButton(){
        elementHelper.clickLocator(ID22PlaceOrderWithoutItemsLocators.continueButton);
        LoggerUtility.infoTest("S-a dat click pe continue");
    }

    public void finishButton(){
        elementHelper.clickLocator(ID22PlaceOrderWithoutItemsLocators.finishButton);
        LoggerUtility.infoTest("S-a dat click pe butonul finish");
    }

    public void verifyErrorMessage() {
        String message = elementHelper.getTextFromElement(ID22PlaceOrderWithoutItemsLocators.errorMessage);

        // Dacă mesajul nu este corect, aruncă o eroare
        if (message.equalsIgnoreCase("The shopping cart is empty, the order cannot be placed.")) {
            LoggerUtility.infoTest("Mesajul de eroare este corect: " + message);
        } else {
            LoggerUtility.errorTest("Mesajul de eroare nu este corect sau nu a fost găsit.");
            throw new AssertionError("Test failed! Mesaj neașteptat: " + message);
        }
    }



}
