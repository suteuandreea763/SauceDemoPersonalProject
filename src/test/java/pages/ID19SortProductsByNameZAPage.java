package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID16SortProductsByPriceLowToHighLocators;
import pageLocators.ID19SortProductsByNameZALocators;

public class ID19SortProductsByNameZAPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID19SortProductsByNameZAPage(WebDriver driver){
        this.driver = driver;
        this.elementHelper = new ElementHelper(driver);
    }

    public void login(String username, String password) {
        elementHelper.fillLocator(ID19SortProductsByNameZALocators.usernameField, username);
        elementHelper.fillLocator(ID19SortProductsByNameZALocators.passwordField, password);
        elementHelper.clickLocator(ID19SortProductsByNameZALocators.loginButton);
        LoggerUtility.infoTest("Utilizatorul s-a logat cu succes.");
    }

    public void sortByNameZA() {
        elementHelper.clickLocator(ID19SortProductsByNameZALocators.sortDropdown);
        elementHelper.clickLocator(ID19SortProductsByNameZALocators.nameZAOption);
        LoggerUtility.infoTest("S-a selectat sortarea: Name (Z to A).");
    }
}
