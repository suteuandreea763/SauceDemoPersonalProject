package tests;

import org.testng.annotations.Test;
import pages.ID16SortProductsByPriceLowToHighPage;
import sharedData.SharedData;

public class ID16SortProductsByPriceLowToHighTest extends SharedData {

    @Test
    public void MetodaTest() {
        ID16SortProductsByPriceLowToHighPage sortPage
                = new ID16SortProductsByPriceLowToHighPage(driver);

        String username = "standard_user";
        String password = "secret_sauce";

        sortPage.login(username, password);
        sortPage.sortByPriceLowToHigh();

        System.out.println("Sortarea după preț (de la mic la mare) a fost realizată.");
    }
}

