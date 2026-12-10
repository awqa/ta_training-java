package com.epam.training.student_mark_artemenko.base;

import com.epam.training.student_mark_artemenko.config.Browser;
import com.epam.training.student_mark_artemenko.config.ConfigurationManager;
import com.epam.training.student_mark_artemenko.driver.BrowserFactory;
import com.epam.training.student_mark_artemenko.reporting.ReportManager;
import com.epam.training.student_mark_artemenko.util.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public abstract class BaseTest {
    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        cleanDownloadDirectory();
        Browser browser = ConfigurationManager.browser();
        log.info("Starting {} (headless={})", browser, ConfigurationManager.headless());
        driver = BrowserFactory.create(browser);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (driver != null && result.getStatus() == ITestResult.FAILURE) {
                byte[] png = ScreenshotUtil.capture(driver);
                Path file = ScreenshotUtil.save(png, result.getMethod().getMethodName());
                ReportManager.attachScreenshot(png);
                log.error("Screenshot saved: {}", file);
            }
        } catch (RuntimeException e) {
            log.error("Could not capture screenshot", e);
        } finally {
            if (driver != null) driver.quit();
        }
    }

    protected void assertTrue(boolean condition, String message) {
        try {
            Assert.assertTrue(condition, message);
            log.info("ASSERT PASSED: {}", message);
        } catch (AssertionError e) {
            log.error("ASSERT FAILED: {}", message);
            throw e;
        }
    }

    protected <T> void assertEquals(T actual, T expected, String message) {
        try {
            Assert.assertEquals(actual, expected, message);
            log.info("ASSERT PASSED: {} (actual='{}')", message, actual);
        } catch (AssertionError e) {
            log.error("ASSERT FAILED: {} (expected='{}', actual='{}')", message, expected, actual);
            throw e;
        }
    }

    private void cleanDownloadDirectory() {
        Path dir = ConfigurationManager.downloadDir();
        if (!Files.isDirectory(dir)) return;
        try (Stream<Path> files = Files.list(dir)) {
            files.filter(Files::isRegularFile).forEach(p -> p.toFile().delete());
        } catch (IOException e) {
            throw new UncheckedIOException("Could not clean download directory", e);
        }
    }
}