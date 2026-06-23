package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.BaseTest;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() throws InterruptedException {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("Admin", "admin123");

        Thread.sleep(3000);

        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @Test
    public void invalidLoginTest() throws InterruptedException {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("Admin", "wrongpassword");

        Thread.sleep(3000);

        Assert.assertTrue(driver.getPageSource().contains("Invalid"));
    }
}