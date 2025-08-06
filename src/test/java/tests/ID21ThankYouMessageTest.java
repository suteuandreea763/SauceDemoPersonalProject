package tests;

import org.testng.annotations.Test;
import pages.ID21ThankYouMessagePage;
import sharedData.SharedData;

public class ID21ThankYouMessageTest extends SharedData {

    @Test
    public void TestMethod(){
        ID21ThankYouMessagePage page
                = new ID21ThankYouMessagePage(driver);

        String usernameValue = "standard_user";
        String passwordValue = "secret_sauce";
        String firstNameValue= "Andreea";
        String lastNameValue="User";
        String postalCodeValue="1234";

        page.fillUsername(usernameValue);
        page.fillPassword(passwordValue);
        page.clickLogin();
        page.addToCart1();
        page.shoppingCartClick();
        page.checkoutButton();
        page.fillFirstName(firstNameValue);
        page.fillLastName(lastNameValue);
        page.fillPostalCode(postalCodeValue);
        page.continueButton();
        page.finishButton();
        page.verifyThankYouMessage();
    }
}
