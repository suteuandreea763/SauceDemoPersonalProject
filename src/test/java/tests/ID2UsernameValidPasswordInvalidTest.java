package tests;

import org.testng.annotations.Test;
import pages.ID2UsernameValidPasswordInvalidPage;
import sharedData.SharedData;


public class ID2UsernameValidPasswordInvalidTest extends SharedData {

    @Test
    public void MetodaTest(){

        ID2UsernameValidPasswordInvalidPage ID2UsernameValidPasswordInvalidPage
                = new ID2UsernameValidPasswordInvalidPage(driver);

        String usernameValue = "standard_user";
        String passwordValue = "abc34";

        ID2UsernameValidPasswordInvalidPage.fillUsername(usernameValue);
        ID2UsernameValidPasswordInvalidPage.fillPassword(passwordValue);
        ID2UsernameValidPasswordInvalidPage.clickLogin();

    }
}
