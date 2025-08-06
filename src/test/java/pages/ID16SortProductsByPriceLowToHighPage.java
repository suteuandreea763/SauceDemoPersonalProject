package pages;

import helpMethods.ElementHelper;
import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import pageLocators.ID16SortProductsByPriceLowToHighLocators;

public class ID16SortProductsByPriceLowToHighPage {
    private WebDriver driver;
    private ElementHelper elementHelper;

    public ID16SortProductsByPriceLowToHighPage(WebDriver driver) {
        this.driver = driver;
        this.elementHelper = new ElementHelper(driver);
    }

    public void login(String username, String password) {
        elementHelper.fillLocator(ID16SortProductsByPriceLowToHighLocators.usernameField, username);
        elementHelper.fillLocator(ID16SortProductsByPriceLowToHighLocators.passwordField, password);
        elementHelper.clickLocator(ID16SortProductsByPriceLowToHighLocators.loginButton);
        LoggerUtility.infoTest("Utilizatorul s-a logat cu succes.");
    }

    public void sortByPriceLowToHigh() {
        elementHelper.clickLocator(ID16SortProductsByPriceLowToHighLocators.sortDropdown);
        elementHelper.clickLocator(ID16SortProductsByPriceLowToHighLocators.lowToHighOption);
        LoggerUtility.infoTest("S-a selectat sortarea: Price (low to high).");
    }
}

