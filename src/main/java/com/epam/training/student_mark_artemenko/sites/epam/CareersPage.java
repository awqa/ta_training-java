package com.epam.training.student_mark_artemenko.sites.epam;

import com.epam.training.student_mark_artemenko.sites.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CareersPage extends BasePage {

    @FindBy(xpath = "//div[@class='pinned-button']//a[contains(@href, 'start-your-search-here')]")
    private WebElement jobSearchPage;

    public CareersPage(WebDriver driver) {
        super(driver);
    }

    public JobSearchPage navigateToJobSearchPage(){
        click(jobSearchPage);
        return new JobSearchPage(driver);
    }
}
