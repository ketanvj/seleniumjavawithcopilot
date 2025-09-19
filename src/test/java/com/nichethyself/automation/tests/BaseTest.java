package com.nichethyself.automation.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import com.nichethyself.automation.utils.LoggerUtil;
import com.nichethyself.automation.utils.ExtentReportManager;

public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeClass
    public void setUpBase() {
        LoggerUtil.info("Initializing WebDriver");
        driver = new ChromeDriver();
        ExtentReportManager.initReport("test-output/ExtentReport.html");
        LoggerUtil.info("ExtentReport initialized");
    }

    @AfterClass
    public void tearDownBase() {
        if (driver != null) {
            driver.quit();
            LoggerUtil.info("WebDriver quit");
        }
        ExtentReportManager.flushReport();
        LoggerUtil.info("ExtentReport flushed");
    }
}
