package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID18SortProductsByNameAZLocators;

public class ID18SortProductsByNameAZPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID18SortProductsByNameAZPage(WebDriver driver){
        this.driver = driver;
        this.elementHelper = new ElementHelper(driver);
    }

    public void login(String username, String password) {
        elementHelper.fillLocator(ID18SortProductsByNameAZLocators.usernameField, username);
        elementHelper.fillLocator(ID18SortProductsByNameAZLocators.passwordField, password);
        elementHelper.clickLocator(ID18SortProductsByNameAZLocators.loginButton);
        LoggerUtility.infoTest("Utilizatorul s-a logat cu succes.");
    }

    public void sortByNameAZ() {
        elementHelper.clickLocator(ID18SortProductsByNameAZLocators.sortDropdown);
        elementHelper.clickLocator(ID18SortProductsByNameAZLocators.nameAZOption);
        LoggerUtility.infoTest("S-a selectat sortarea: Name (A-Z).");
    }
}
