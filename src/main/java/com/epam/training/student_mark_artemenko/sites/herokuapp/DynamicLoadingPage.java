package com.epam.training.student_mark_artemenko.sites.herokuapp;

import com.epam.training.student_mark_artemenko.sites.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DynamicLoadingPage extends BasePage {
    @FindBy(css = "#start > button")
    private WebElement startButton;

    @FindBy(id = "loading")
    private WebElement loadingIndicator;

    @FindBy(css = "#finish h4")
    private WebElement resultText;

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    public DynamicLoadingPage openPage(String baseUrl) {
        open(baseUrl + "/dynamic_loading/1");
        return this;
    }

    public DynamicLoadingPage start() {
        click(startButton, "Start button");
        return this;
    }

    public String getResultText() {
        waitUntilInvisible(loadingIndicator, "Loading indicator");
        return getText(resultText, "Result text");
    }
}