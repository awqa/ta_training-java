package com.epam.training.student_mark_artemenko.sites.epam;

import com.epam.training.student_mark_artemenko.sites.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.epam.training.student_mark_artemenko.data.Constants.EPAM_URL;

public class EpamHomePage extends BasePage {

    @FindBy(id = "onetrust-accept-btn-handler")
    private WebElement acceptAllCookieButton;

    @FindBy(linkText = "Careers")
    private WebElement careersPage;

    public EpamHomePage(WebDriver driver) {
        super(driver);
    }

    public EpamHomePage openPage() {
        driver.get(EPAM_URL);
        return this;
    }

    public EpamHomePage clickAcceptAllCookieButton() {
        click(acceptAllCookieButton);
        return this;
    }

    public CareersPage navigateToCareersPage() {
        click(careersPage);
        return new CareersPage(driver);
    }
}