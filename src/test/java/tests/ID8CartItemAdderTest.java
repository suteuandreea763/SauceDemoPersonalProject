package tests;

import org.testng.annotations.Test;
import pages.ID8CartItemAdderPage;
import sharedData.SharedData;

public class ID8CartItemAdderTest extends SharedData {

    @Test
    public void TestMethod() {

        ID8CartItemAdderPage ID8CartItemAdderPage
                = new ID8CartItemAdderPage(driver);

        String usernameValue = "standard_user";
        String passwordValue = "secret_sauce";


        ID8CartItemAdderPage.fillUsername(usernameValue);
        ID8CartItemAdderPage.fillPassword(passwordValue);
        ID8CartItemAdderPage.clickLogin();
        ID8CartItemAdderPage.addToCart1();
        ID8CartItemAdderPage.addToCart2();
        ID8CartItemAdderPage.addToCart3();
        ID8CartItemAdderPage.addToCart4();
        ID8CartItemAdderPage.addToCart5();
        ID8CartItemAdderPage.addToCart6();
        ID8CartItemAdderPage.cartBadgeClick();

        int expectedProductCount = 6;
        int actualProductCount = ID8CartItemAdderPage.getCartProductCount();

        if (actualProductCount == expectedProductCount) {
            System.out.println("Test reușit: Numărul de produse din coș este corect. Produse adăugate: " +
                    actualProductCount);
        } else {
            System.out.println("Test eșuat: Numărul de produse din coș NU corespunde. Așteptat: " + expectedProductCount +
                    ", Găsit: " + actualProductCount);
        }

    }
}
