package tests;

import org.testng.annotations.Test;
import pages.ID10CheckoutRedirectionPage;
import sharedData.SharedData;

public class ID10CheckoutRedirectionTest extends SharedData {

    @Test
    public void TestMethod(){

        ID10CheckoutRedirectionPage ID10CheckoutRedirectionPage
                = new ID10CheckoutRedirectionPage(driver);

        String usernameValue = "standard_user";
        String passwordValue = "secret_sauce";

        ID10CheckoutRedirectionPage.fillUsername(usernameValue);
        ID10CheckoutRedirectionPage.fillPassword(passwordValue);
        ID10CheckoutRedirectionPage.clickLogin();
        ID10CheckoutRedirectionPage.addToCart1();
        ID10CheckoutRedirectionPage.shoppingCartClick();
        ID10CheckoutRedirectionPage.checkoutButton();
    }
}
