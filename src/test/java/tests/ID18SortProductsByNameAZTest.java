package tests;

import org.testng.annotations.Test;
import pages.ID18SortProductsByNameAZPage;
import sharedData.SharedData;

public class ID18SortProductsByNameAZTest extends SharedData {

    @Test
    public void TestMethod(){
        ID18SortProductsByNameAZPage sortPage
                = new ID18SortProductsByNameAZPage(driver);

        String username = "standard_user";
        String password = "secret_sauce";

        sortPage.login(username, password);
        sortPage.sortByNameAZ();

        System.out.println("Sortarea după nume (de la A la Z) a fost realizată.");
    }
}
