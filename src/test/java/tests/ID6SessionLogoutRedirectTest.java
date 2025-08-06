package tests;

import org.testng.annotations.Test;
import pages.ID6SessionLogoutRedirectPage;
import sharedData.SharedData;

public class ID6SessionLogoutRedirectTest extends SharedData {

    @Test
    public void testMethod(){

        ID6SessionLogoutRedirectPage ID6SessionLogoutRedirectPage
                = new ID6SessionLogoutRedirectPage(driver);

        String usernameValue="standard_user";
        String passwordValue="secret_sauce";

        ID6SessionLogoutRedirectPage.fillUsername(usernameValue);
        ID6SessionLogoutRedirectPage.fillPassword(passwordValue);
        ID6SessionLogoutRedirectPage.clickLogin();
        ID6SessionLogoutRedirectPage.clickBurgerMenuElement();
        ID6SessionLogoutRedirectPage.logoutElement();
    }
}
