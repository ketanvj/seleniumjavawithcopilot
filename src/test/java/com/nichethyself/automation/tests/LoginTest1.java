package com.nichethyself.automation.tests;

import com.nichethyself.automation.pages.LoginPage1;
import com.nichethyself.automation.utils.LoggerUtil;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

// TestNG test class for remote tourism login functionality
public class LoginTest1 extends BaseTest {
    private LoginPage1 loginPage1;

    /**
     * Setup method to initialize WebDriver and LoginPage1 before tests.
     */
    @BeforeClass
    public void setUp() {
        super.setUpBase();
        loginPage1 = new LoginPage1(driver);
        loginPage1.load();
    }

    /**
     * DataProvider for remote login credentials.
     */
    @DataProvider(name = "remoteLoginCredentials")
    public Object[][] remoteLoginCredentials() {
        return new Object[][] {
            {"stc123", "12345", true},
            {"wronguser", "wrongpass", false}
        };
    }

    /**
     * Test for remote login functionality with data-driven approach.
     */
    @Test(dataProvider = "remoteLoginCredentials", groups = "Regression")
    public void testRemoteLogin(String username, String password, boolean shouldSucceed) {
        LoggerUtil.info("Testing remote login with username: " + username);
        loginPage1.load();
        loginPage1.login(username, password);
        if (shouldSucceed) {
            Assert.assertTrue(loginPage1.isLoginSuccessful(), "Remote login should be successful with valid credentials");
        } else {
            boolean stillOnHome = driver.getCurrentUrl().contains("home.html");
            Assert.assertTrue(stillOnHome, "Remote login should fail and stay on home.html with invalid credentials");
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