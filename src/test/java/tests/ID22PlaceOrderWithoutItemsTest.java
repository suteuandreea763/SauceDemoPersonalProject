package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ID22PlaceOrderWithoutItemsPage;
import sharedData.SharedData;

public class ID22PlaceOrderWithoutItemsTest extends SharedData {

    @Test
    public void TestMethod() {
        ID22PlaceOrderWithoutItemsPage page
                = new ID22PlaceOrderWithoutItemsPage(driver);

        String usernameValue = "standard_user";
        String passwordValue = "secret_sauce";
        String firstNameValue = "Andreea";
        String lastNameValue = "User";
        String postalCodeValue = "1234";

        page.fillUsername(usernameValue);
        page.fillPassword(passwordValue);
        page.clickLogin();
        page.shoppingCartClick();
        page.checkoutButton();
        page.fillFirstName(firstNameValue);
        page.fillLastName(lastNameValue);
        page.fillPostalCode(postalCodeValue);
        page.continueButton();
        page.finishButton();
        page.verifyErrorMessage();





    }
}

