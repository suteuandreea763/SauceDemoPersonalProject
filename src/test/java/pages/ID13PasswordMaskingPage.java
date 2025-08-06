package pages;


import org.openqa.selenium.WebDriver;
import pageLocators.ID13PasswordMaskingLocators;

public class ID13PasswordMaskingPage {
    private WebDriver driver;

    public ID13PasswordMaskingPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPasswordFieldType() {
        return driver.findElement(ID13PasswordMaskingLocators.passwordField).getAttribute("type");
    }
}
