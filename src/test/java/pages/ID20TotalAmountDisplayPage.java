package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID20TotalAmountDisplayLocators;

public class ID20TotalAmountDisplayPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID20TotalAmountDisplayPage(WebDriver driver){
        this.driver=driver;
        elementHelper=new ElementHelper(driver);
    }

    public void fillUsername(String usernameValue) {
        elementHelper.fillLocator(ID20TotalAmountDisplayLocators.usernameElement, usernameValue);
        LoggerUtility.infoTest("A fost completat user-ul " + usernameValue);
    }


    public void fillPassword(String passwordValue) {
        elementHelper.fillLocator(ID20TotalAmountDisplayLocators.passwordElement, passwordValue);
        LoggerUtility.infoTest("A fost completată parola");
    }

    public void clickLogin() {
        elementHelper.clickLocator(ID20TotalAmountDisplayLocators.loginButton);
        LoggerUtility.infoTest("S-a dat click pe butonul de login");
    }

    public void addToCart1(){
        elementHelper.clickLocator(ID20TotalAmountDisplayLocators.addToCart1);
        LoggerUtility.infoTest("S-a adaugat un produs in cos");
    }

    public void shoppingCartClick(){
        elementHelper.clickLocator(ID20TotalAmountDisplayLocators.shoppingCart);
        LoggerUtility.infoTest("S-a dat click pe cosul de cumparaturi");
    }

    public void checkoutButton(){
        elementHelper.clickLocator(ID20TotalAmountDisplayLocators.checkoutButton);
        LoggerUtility.infoTest("S-a dat click pe checkout");
    }

    public void fillFirstName(String firstNameValue) {
        elementHelper.fillLocator(ID20TotalAmountDisplayLocators.firstName, firstNameValue);
        LoggerUtility.infoTest("A fost completat campul first name " + firstNameValue);
    }

    public void fillLastName(String lastNameValue) {
        elementHelper.fillLocator(ID20TotalAmountDisplayLocators.lastName, lastNameValue);
        LoggerUtility.infoTest("A fost completat campul last name " + lastNameValue);
    }

    public void fillPostalCode(String postalCodeValue) {
        elementHelper.fillLocator(ID20TotalAmountDisplayLocators.postalCode,postalCodeValue);
        LoggerUtility.infoTest("A fost completat campul postal code" + postalCodeValue);
    }

    public void continueButton(){
        elementHelper.clickLocator(ID20TotalAmountDisplayLocators.continueButton);
        LoggerUtility.infoTest("S-a dat click pe continue");
    }

    public String getTotalAmountText() {
        String totalAmount = elementHelper.getTextFromElement(ID20TotalAmountDisplayLocators.totalAmountElement);
        LoggerUtility.infoTest("Suma totală afișată este: " + totalAmount);
        return totalAmount;
    }

}
