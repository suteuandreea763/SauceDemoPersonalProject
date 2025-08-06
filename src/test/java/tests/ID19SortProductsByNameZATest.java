package tests;

import org.testng.annotations.Test;
import pages.ID19SortProductsByNameZAPage;
import sharedData.SharedData;

public class ID19SortProductsByNameZATest extends SharedData {

    @Test
    public void TestMethod(){
        ID19SortProductsByNameZAPage sortPage
                = new ID19SortProductsByNameZAPage(driver);

        String username = "standard_user";
        String password = "secret_sauce";

        sortPage.login(username, password);
        sortPage.sortByNameZA();

        System.out.println("Sortarea produselor după nume (Z-A) a fost realizată.");
    }
}
