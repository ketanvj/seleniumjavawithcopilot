package com.nichethyself.automation.tests;

import com.nichethyself.automation.pages.LoginPage;
import com.nichethyself.automation.utils.MathUtils;
import com.nichethyself.automation.utils.LoggerUtil;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

// TestNG test class for local tourism login functionality
public class LoginTest extends BaseTest {
    private LoginPage loginPage;

    /**
     * Setup method to initialize WebDriver and LoginPage before tests.
     */
    @BeforeClass
    public void setUp() {
        super.setUpBase();
        loginPage = new LoginPage(driver);
        loginPage.load();
    }

    /**
     * DataProvider for login credentials.
     */
    @DataProvider(name = "loginCredentials")
    public Object[][] loginCredentials() {
        return new Object[][] {
            {"stc123", "12345", true},
            {"wronguser", "wrongpass", false}
        };
    }

    /**
     * Test for login functionality with data-driven approach.
     */
    @Test(dataProvider = "loginCredentials", groups = "Regression")
    public void testLogin(String username, String password, boolean shouldSucceed) {
        LoggerUtil.info("Testing login with username: " + username);
        loginPage.load();
        loginPage.login(username, password);
        if (shouldSucceed) {
            Assert.assertTrue(loginPage.isLoginSuccessful(), "Login should be successful with valid credentials");
        } else {
            boolean stillOnHome = driver.getCurrentUrl().contains("home.html");
            Assert.assertTrue(stillOnHome, "Login should fail and stay on home.html with invalid credentials");
        }
    }

    /**
     * Cleanup method to quit WebDriver after tests.
     */
    @AfterClass
    public void tearDown() {
        super.tearDownBase();
    }
}