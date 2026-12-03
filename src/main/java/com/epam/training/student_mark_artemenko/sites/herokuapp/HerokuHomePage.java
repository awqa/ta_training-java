package com.epam.training.student_mark_artemenko.sites.herokuapp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.epam.training.student_mark_artemenko.data.Constants.HEROKUAPP_DYNAMIC_LOADING_URL;

public class HerokuHomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = "#start > button")
    private WebElement startButton;

    @FindBy(xpath = "//div[@id='loading' and contains(., 'Loading...')]")
    private WebElement loadingIndicator;

    @FindBy(css = "#finish > h4")
    private WebElement helloWorldText;

    public HerokuHomePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public HerokuHomePage openPage(){
        driver.get(HEROKUAPP_DYNAMIC_LOADING_URL);
        return this;
    }

    public HerokuHomePage clickStartButton(){
        wait.until(ExpectedConditions.elementToBeClickable(startButton)).click();
        wait.until(ExpectedConditions.invisibilityOf(loadingIndicator));
        return this;
    }

    public String getHelloWorldText(){
        return wait.until(ExpectedConditions.visibilityOf(helloWorldText)).getText();
    }
}
