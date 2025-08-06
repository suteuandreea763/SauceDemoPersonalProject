package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.ID14MainPagesLoadTimePage;

public class ID14MainPagesLoadTimeTest {

    WebDriver driver;
    ID14MainPagesLoadTimePage loginPage;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        loginPage = new ID14MainPagesLoadTimePage(driver);
    }

    public void doLogin() {
        driver.get("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void verifyLoginPageLoadTime() {
        long start = System.nanoTime();
        driver.get("https://www.saucedemo.com/");
        long end = System.nanoTime();
        long loadTimeSec = (end - start) / 1_000_000_000;

        System.out.println("Timpul de încărcare al paginii de login: " + loadTimeSec + " secunde");
        Assert.assertTrue(loadTimeSec < 2, "Timpul depășește 2 secunde!");
    }

    @Test
    public void verifyProductsPageLoadTime() {
        doLogin();
        long start = System.nanoTime();
        driver.get("https://www.saucedemo.com/inventory.html");
        long end = System.nanoTime();
        long loadTimeSec = (end - start) / 1_000_000_000;

        System.out.println("Timpul de încărcare al paginii de produse: " + loadTimeSec + " secunde");
        Assert.assertTrue(loadTimeSec < 2, "Timpul depășește 2 secunde!");
    }

    @Test
    public void verifyCartPageLoadTime() {
        doLogin();
        long start = System.nanoTime();
        driver.get("https://www.saucedemo.com/cart.html");
        long end = System.nanoTime();
        long loadTimeSec = (end - start) / 1_000_000_000;

        System.out.println("Timpul de încărcare al paginii de coș: " + loadTimeSec + " secunde");
        Assert.assertTrue(loadTimeSec < 2, "Timpul depășește 2 secunde!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
