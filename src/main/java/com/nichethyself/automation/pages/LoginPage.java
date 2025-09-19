package com.nichethyself.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.LoadableComponent;
import java.time.Duration;

// Page Object Model for the local tourism login page
public class LoginPage extends BasePage<LoginPage> {
    // URL for the local tourism home page
    private String url = "file:///C:/Users/ketan/OneDrive%20-%20Paratus%20Systems%20Pvt.%20Ltd/aiworkspace/seleniumjavawithcopilot/src/main/resources/tourism/home.html";

    // Username input field
    @FindBy(name = "username")
    private WebElement usernameField;

    // Password input field
    @FindBy(name = "password")
    private WebElement passwordField;

    // Login button in the login form
    @FindBy(css = "form[name='loginform'] button[type='submit']")
    private WebElement loginButton;

    /**
     * Constructor initializes the page elements.
     * @param driver WebDriver instance
     */
    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Loads the login page using the specified URL.
     */
    @Override
    public void load() {
        driver.get(url);
    }

    /**
     * Checks if the login page is loaded by waiting for the username field.
     */
    @Override
    protected void isLoaded() throws Error {
        wait.until(ExpectedConditions.visibilityOf(usernameField));
    }

    /**
     * Performs login action using provided credentials.
     * @param username Username string
     * @param password Password string
     */
    public void login(String username, String password) {
        usernameField.clear();
        usernameField.sendKeys(username);
        passwordField.clear();
        passwordField.sendKeys(password);
        loginButton.click();
    }

    /**
     * Checks if login was successful by verifying navigation to myaccount.html.
     * @return true if login succeeded, false otherwise
     */
    public boolean isLoginSuccessful() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(d -> d.getCurrentUrl().contains("myaccount.html"));
    }
}