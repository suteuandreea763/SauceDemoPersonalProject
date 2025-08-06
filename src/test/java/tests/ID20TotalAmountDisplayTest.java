package tests;

import org.testng.annotations.Test;
import pages.ID20TotalAmountDisplayPage;
import sharedData.SharedData;

public class ID20TotalAmountDisplayTest extends SharedData {

    @Test
    public void TestMethod(){
        ID20TotalAmountDisplayPage ID20TotalAmountDisplayPage
                = new ID20TotalAmountDisplayPage(driver);

        String usernameValue = "standard_user";
        String passwordValue = "secret_sauce";
        String firstNameValue= "Andreea";
        String lastNameValue="User";
        String postalCodeValue="1234";

        ID20TotalAmountDisplayPage.fillUsername(usernameValue);
        ID20TotalAmountDisplayPage.fillPassword(passwordValue);
        ID20TotalAmountDisplayPage.clickLogin();
        ID20TotalAmountDisplayPage.addToCart1();
        ID20TotalAmountDisplayPage.shoppingCartClick();
        ID20TotalAmountDisplayPage.checkoutButton();
        ID20TotalAmountDisplayPage.fillFirstName(firstNameValue);
        ID20TotalAmountDisplayPage.fillLastName(lastNameValue);
        ID20TotalAmountDisplayPage.fillPostalCode(postalCodeValue);
        ID20TotalAmountDisplayPage.continueButton();


        String totalAmountText = ID20TotalAmountDisplayPage.getTotalAmountText();
        System.out.println("Suma totală afișată: " + totalAmountText);
    }
}
