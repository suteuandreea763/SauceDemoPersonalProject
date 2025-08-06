package tests;

import org.testng.annotations.Test;
import pages.ID9IndividualProductRemoverPage;
import sharedData.SharedData;

public class ID9IndividualProductRemoverTest extends SharedData {

    @Test
    public void TestMethod(){

        ID9IndividualProductRemoverPage ID9IndividualProductRemoverPage
                = new ID9IndividualProductRemoverPage(driver);

        String usernameValue = "standard_user";
        String passwordValue = "secret_sauce";


        ID9IndividualProductRemoverPage.fillUsername(usernameValue);
        ID9IndividualProductRemoverPage.fillPassword(passwordValue);
        ID9IndividualProductRemoverPage.clickLogin();
        ID9IndividualProductRemoverPage.addToCart1();
        ID9IndividualProductRemoverPage.addToCart2();
        ID9IndividualProductRemoverPage.addToCart3();
        ID9IndividualProductRemoverPage.addToCart4();
        ID9IndividualProductRemoverPage.addToCart5();
        ID9IndividualProductRemoverPage.addToCart6();
        ID9IndividualProductRemoverPage.removeFromCart1();
        ID9IndividualProductRemoverPage.removeFromCart2();
        ID9IndividualProductRemoverPage.removeFromCart3();
        ID9IndividualProductRemoverPage.removeFromCart4();
        ID9IndividualProductRemoverPage.removeFromCart5();
        ID9IndividualProductRemoverPage.removeFromCart6();

    }

}
