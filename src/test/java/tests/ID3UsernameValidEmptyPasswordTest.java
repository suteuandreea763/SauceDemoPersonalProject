package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ID3UsernameValidEmptyPasswordPage;
import sharedData.SharedData;

public class ID3UsernameValidEmptyPasswordTest extends SharedData {

    @Test
    public void MetodaTest(){

        ID3UsernameValidEmptyPasswordPage ID3UsernameValidEmptyPasswordPage
                = new ID3UsernameValidEmptyPasswordPage(driver);

        String usernameValue = "standard_user";
        String passwordValue = "";

        ID3UsernameValidEmptyPasswordPage.fillUsername(usernameValue);
        ID3UsernameValidEmptyPasswordPage.fillPassword(passwordValue);
        ID3UsernameValidEmptyPasswordPage.clickLogin();
        
    }
}
