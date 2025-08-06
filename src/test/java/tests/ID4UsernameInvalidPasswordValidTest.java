package tests;

import org.testng.annotations.Test;
import pages.ID4UsernameInvalidPasswordValidPage;
import sharedData.SharedData;

public class ID4UsernameInvalidPasswordValidTest extends SharedData {

    @Test
    public void MetodaTest(){

        ID4UsernameInvalidPasswordValidPage ID4UsernameInvalidPasswordValidPage
                = new ID4UsernameInvalidPasswordValidPage(driver);

        String usernameValue = "abc34";
        String passwordValue = "secret_sauce";

        ID4UsernameInvalidPasswordValidPage.fillUsername(usernameValue);
        ID4UsernameInvalidPasswordValidPage.fillPassword(passwordValue);
        ID4UsernameInvalidPasswordValidPage.clickLogin();

    }
}
