package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID20TotalAmountDisplayLocators;
import pageLocators.ID21ThankYouMessageLocators;

public class ID21ThankYouMessagePage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID21ThankYouMessagePage(WebDriver driver){
        this.driver=driver;
        elementHelper=new ElementHelper(driver);
    }

    public void fillUsername(String usernameValue) {
        elementHelper.fillLocator(ID21ThankYouMessageLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("A fost completat user-ul " + usernameValue);
    }

    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID21ThankYouMessageLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("A fost completată parola");
    }

    public void clickLogin() {
        elementHelper.clickLocator(ID21ThankYouMessageLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login");
    }

    public void addToCart1(){
        elementHelper.clickLocator(ID21ThankYouMessageLocators.addToCart1);
        LoggerUtility.infoTest("S-a adaugat un produs in cos");
    }

    public void shoppingCartClick(){
        elementHelper.clickLocator(ID21ThankYouMessageLocators.shoppingCart);
        LoggerUtility.infoTest("S-a dat click pe cosul de cumparaturi");
    }

    public void checkoutButton(){
        elementHelper.clickLocator(ID21ThankYouMessageLocators.checkoutButton);
        LoggerUtility.infoTest("S-a dat click pe checkout");
    }

    public void fillFirstName(String firstNameValue) {
        elementHelper.fillLocator(ID21ThankYouMessageLocators.firstName, firstNameValue);
        LoggerUtility.infoTest("A fost completat campul first name " + firstNameValue);
    }

    public void fillLastName(String lastNameValue) {
        elementHelper.fillLocator(ID21ThankYouMessageLocators.lastName, lastNameValue);
        LoggerUtility.infoTest("A fost completat campul last name " + lastNameValue);
    }

    public void fillPostalCode(String postalCodeValue) {
        elementHelper.fillLocator(ID21ThankYouMessageLocators.postalCode,postalCodeValue);
        LoggerUtility.infoTest("A fost completat campul postal code" + postalCodeValue);
    }

    public void continueButton(){
        elementHelper.clickLocator(ID21ThankYouMessageLocators.continueButton);
        LoggerUtility.infoTest("S-a dat click pe continue");
    }

    public void finishButton(){
        elementHelper.clickLocator(ID21ThankYouMessageLocators.finishButton);
        LoggerUtility.infoTest("S-a dat click pe butonul finish");
    }


    public String getThankYouMessage() {
        return elementHelper.getTextFromElement(ID21ThankYouMessageLocators.thankYouMessage);
    }

    public void verifyThankYouMessage() {
        String message = getThankYouMessage();
        if (message.equalsIgnoreCase("Thank you for your order!")) {
            LoggerUtility.infoTest("Mesajul de confirmare este afișat corect: " + message);
        } else {
            LoggerUtility.errorTest("Mesajul de confirmare nu este afișat corect.");
        }
    }
}
