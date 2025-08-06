package tests;

import org.testng.annotations.Test;
import pages.ID15ProtectedPagesAccessAfterLogoutPage;
import sharedData.SharedData;

public class ID15ProtectedPagesAccessAfterLogoutTest extends SharedData {

    @Test
    public void verifyCannotAccessProtectedPagesAfterLogout() {
        ID15ProtectedPagesAccessAfterLogoutPage page = new ID15ProtectedPagesAccessAfterLogoutPage(driver);

        driver.get("https://www.saucedemo.com/");
        page.login("standard_user", "secret_sauce");

        driver.get("https://www.saucedemo.com/inventory.html");
        page.logout();

        driver.get("https://www.saucedemo.com/inventory.html");

        String currentUrl = driver.getCurrentUrl();
        if (!currentUrl.equals("https://www.saucedemo.com/")) {
            System.out.println("Test eșuat: Utilizatorul poate accesa pagina protejată după delogare!");
        } else {
            System.out.println("Test trecut: Utilizatorul nu poate accesa pagina protejată după delogare.");
        }
    }
}


