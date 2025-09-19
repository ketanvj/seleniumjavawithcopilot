package com.nichethyself.automation.tests;

import com.nichethyself.automation.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginLiveTest {
    private WebDriver driver;
    private static final String LIVE_URL = "https://nichethyself.com/tourism/home.html";

    @BeforeMethod
    public void setUp() {
        // You may need to set the ChromeDriver path if not in system PATH
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"testuser", "testpass"} // Replace with valid credentials if available
        };
    }

    @Test(dataProvider = "loginData", groups = {"Regression"})
    public void testLoginLiveSite(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, LIVE_URL);
        loginPage.load();
        loginPage.login(username, password);
        // Assert login success (will fail if credentials are invalid)
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login should succeed and navigate to myaccount.html");
    }
}
