package tests;

import org.testng.annotations.Test;
import pages.ID17SortProductsByPriceHighToLowPage;
import sharedData.SharedData;

public class ID17SortProductsByPriceHighToLowTest extends SharedData {

    @Test
    public void MetodaTest(){
        ID17SortProductsByPriceHighToLowPage ID17SortProductsByPriceHighToLowPage
                = new ID17SortProductsByPriceHighToLowPage(driver);

        String username = "standard_user";
        String password = "secret_sauce";

        ID17SortProductsByPriceHighToLowPage.login(username,password);
        ID17SortProductsByPriceHighToLowPage.sortByPriceHighToLow();

        System.out.println("Sortarea după preț (de la mare la mic) a fost realizată.");
    }
}
