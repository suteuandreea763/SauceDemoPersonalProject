package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ID11EmptyDeliveryFormPage;
import sharedData.SharedData;

public class ID11EmptyDeliveryFormTest extends SharedData {

    @Test
    public void TestMethod(){
        ID11EmptyDeliveryFormPage ID11EmptyDeliveryFormPage
                = new ID11EmptyDeliveryFormPage(driver);

        String usernameValue = "standard_user";
        String passwordValue = "secret_sauce";
        String firstNameValue= "";
        String lastNameValue="";
        String postalCodeValue="";

        ID11EmptyDeliveryFormPage.fillUsername(usernameValue);
        ID11EmptyDeliveryFormPage.fillPassword(passwordValue);
        ID11EmptyDeliveryFormPage.clickLogin();
        ID11EmptyDeliveryFormPage.addToCart1();
        ID11EmptyDeliveryFormPage.shoppingCartClick();
        ID11EmptyDeliveryFormPage.checkoutButton();
        ID11EmptyDeliveryFormPage.fillFirstName(firstNameValue);
        ID11EmptyDeliveryFormPage.fillLastName(lastNameValue);
        ID11EmptyDeliveryFormPage.fillPostalCode(postalCodeValue);
        ID11EmptyDeliveryFormPage.continueButton();

        String expectedErrorMessage = "Error: [First Name/Last Name/Zip/PostalCode] is required";
        String actualErrorMessage = ID11EmptyDeliveryFormPage.getErrorMessageText();

        Assert.assertEquals(actualErrorMessage, expectedErrorMessage,
                "Mesajul de eroare este incorect!");

    }
}
