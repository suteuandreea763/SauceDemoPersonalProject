package pageLocators;

import org.openqa.selenium.By;

public class ID17SortProductsByPriceHighToLowLocators {
    public static final By usernameField = By.id("user-name");
    public static final By passwordField = By.id("password");
    public static final By loginButton = By.id("login-button");
    public static final By sortDropdown = By.className("product_sort_container");
    public static final By highToLowOption = By.xpath("//option[@value='hilo']");

}
