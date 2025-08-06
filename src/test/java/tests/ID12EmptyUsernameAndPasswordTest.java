package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ID12EmptyUsernameAndPasswordPage;
import sharedData.SharedData;

public class ID12EmptyUsernameAndPasswordTest extends SharedData {

    @Test
    public void TestMethod(){
        ID12EmptyUsernameAndPasswordPage ID12EmptyUsernameAndPasswordPage=
                new ID12EmptyUsernameAndPasswordPage(driver);

        String usernameValue = "";
        String passwordValue = "";

        ID12EmptyUsernameAndPasswordPage.fillUsername(usernameValue);
        ID12EmptyUsernameAndPasswordPage.fillPassword(passwordValue);
        ID12EmptyUsernameAndPasswordPage.clickLogin();

        String expectedErrorMessage = "Username and password are required";
        String actualErrorMessage = ID12EmptyUsernameAndPasswordPage.getLoginErrorMessage();

        Assert.assertEquals(actualErrorMessage, expectedErrorMessage,
                "Test eșuat: Mesajul de eroare nu este cel așteptat!");

    }
}
