package com.epam.training.student_mark_artemenko.sites.epam;

import com.epam.training.student_mark_artemenko.sites.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JobSearchPage extends BasePage {

    @FindBy(css = "input[aria-label='Choose your country']")
    private WebElement countryDropdown;

    public JobSearchPage(WebDriver driver) {
        super(driver);
    }

    public JobSearchPage selectAllAvailableCountries() {
        click(countryDropdown);

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[text()='All available countries']")
        ));
        click(option);
        return this;
    }
}
