package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ID1ValidLoginPage;
import sharedData.SharedData;

import java.util.Objects;

public class ID1ValidLoginTest extends SharedData {

    @Test
    public void MetodaTest(){

        ID1ValidLoginPage ID1ValidLoginPage = new ID1ValidLoginPage(driver);

            String usernameValue = "standard_user";
            String passwordValue = "secret_sauce";

        ID1ValidLoginPage.fillUsername(usernameValue);
        ID1ValidLoginPage.fillPassword(passwordValue);
        ID1ValidLoginPage.clickLogin();

            Assert.assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("inventory"),
                    "Login-ul NU a fost efectuat cu succes.");
        }
    }

