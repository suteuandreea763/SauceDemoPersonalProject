package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID17SortProductsByPriceHighToLowLocators;

public class ID17SortProductsByPriceHighToLowPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID17SortProductsByPriceHighToLowPage(WebDriver driver){
        this.driver = driver;
        this.elementHelper = new ElementHelper(driver);
    }

    public void login(String username, String password) {
        elementHelper.fillLocator(ID17SortProductsByPriceHighToLowLocators.usernameField, username);
        elementHelper.fillLocator(ID17SortProductsByPriceHighToLowLocators.passwordField, password);
        elementHelper.clickLocator(ID17SortProductsByPriceHighToLowLocators.loginButton);
        LoggerUtility.infoTest("Utilizatorul s-a logat cu succes.");
    }

    public void sortByPriceHighToLow() {
        elementHelper.clickLocator(ID17SortProductsByPriceHighToLowLocators.sortDropdown);
        elementHelper.clickLocator(ID17SortProductsByPriceHighToLowLocators.highToLowOption);
        LoggerUtility.infoTest("S-a selectat sortarea: Price (high to low).");
    }


}
