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
    private String url;

    // Username input field (live site uses input[type='text'] in the login section)
    @FindBy(css = "#loginsection input[type='text']")
    private WebElement usernameField;

    // Password input field (live site uses input[type='password'] in the login section)
    @FindBy(css = "#loginsection input[type='password']")
    private WebElement passwordField;

    // Login button in the login form (live site uses button with text 'Submit' in the login section)
    @FindBy(css = "#loginsection button")
    private WebElement loginButton;

    /**
     * Constructor initializes the page elements and allows custom URL.
     * @param driver WebDriver instance
     * @param url URL to load (local or live)
     */
    public LoginPage(WebDriver driver, String url) {
        super(driver);
        this.url = url;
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