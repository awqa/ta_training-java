package com.epam.training.student_mark_artemenko.sites;

import com.epam.training.student_mark_artemenko.config.ConfigurationManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public abstract class BasePage {
    protected final Logger log = (Logger) LoggerFactory.getLogger(getClass());
    protected final WebDriver driver;
    private final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, ConfigurationManager.explicitWait());
        PageFactory.initElements(driver, this);
    }

    protected void open(String url) {
        log.info("Navigating to {}", url);
        driver.get(url);
    }

    protected void click(WebElement element, String name) {
        log.info("Click: {}", name);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void type(WebElement element, String text, String name) {
        log.info("Type '{}' into: {}", text, name);
        enter(element, text);
    }

    protected void typeSecret(WebElement element, String text, String name) {
        log.info("Type '****' into: {}", name);
        enter(element, text);
    }

    protected String getText(WebElement element, String name) {
        String text = wait.until(ExpectedConditions.visibilityOf(element)).getText();
        log.info("Read text of {}: '{}'", name, text);
        return text;
    }

    protected void waitUntilInvisible(WebElement element, String name) {
        log.info("Wait until invisible: {}", name);
        wait.until(ExpectedConditions.invisibilityOf(element));
    }

    private void enter(WebElement element, String text) {
        WebElement visible = wait.until(ExpectedConditions.visibilityOf(element));
        visible.clear();
        visible.sendKeys(text);
    }
}