package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ID13PasswordMaskingPage;
import sharedData.SharedData;

public class ID13PasswordMaskingTest extends SharedData {

    @Test
    public void verifyPasswordIsMasked() {
        ID13PasswordMaskingPage maskingPage = new ID13PasswordMaskingPage(driver);

        String fieldType = maskingPage.getPasswordFieldType();

        Assert.assertEquals(fieldType, "password",
                "Test eșuat: Parola nu este mascată (câmpul nu este de tip 'password')!");
    }
}
