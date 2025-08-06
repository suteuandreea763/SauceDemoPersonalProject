package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ID7CorrectProductsLayoutCheckerPage;
import sharedData.SharedData;

public class ID7CorrectProductsLayoutCheckerTest extends SharedData {

   @Test
    public void TestMethod(){

       ID7CorrectProductsLayoutCheckerPage ID7CorrectProductsLayoutCheckerPage
               = new ID7CorrectProductsLayoutCheckerPage(driver);

       String usernameValue="standard_user";
       String passwordValue="secret_sauce";


       ID7CorrectProductsLayoutCheckerPage.fillUsername(usernameValue);
       ID7CorrectProductsLayoutCheckerPage.fillPassword(passwordValue);
       ID7CorrectProductsLayoutCheckerPage.clickLogin();


      int count = ID7CorrectProductsLayoutCheckerPage.getProductCount();
      System.out.println("Număr produse: " + count);
      Assert.assertTrue(count > 0, "Nu s-au găsit produse pe pagină!");

      boolean allDisplayed = ID7CorrectProductsLayoutCheckerPage.allProductsAreDisplayed();
      System.out.println("Toate produsele sunt afișate corect: " + allDisplayed);
      Assert.assertTrue(allDisplayed, "Unele produse nu sunt afișate corect!");
   }

}
