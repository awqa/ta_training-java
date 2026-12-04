package com.epam.training.student_mark_artemenko.sites.epam;

import com.epam.training.student_mark_artemenko.sites.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import static com.epam.training.student_mark_artemenko.data.Constants.EPAM_URL;

public class EpamHomePage extends BasePage {

    @FindBy(id = "onetrust-accept-btn-handler")
    private WebElement acceptAllCookieButton;

    @FindBy(linkText = "Careers")
    private WebElement careersPage;

    @FindBy(linkText = "Code of Ethical Conduct (PDF)")
    private WebElement codeOfEthicalConductLink;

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

    public EpamHomePage scrollToFooter() {

        new Actions(driver)
                .scrollToElement(codeOfEthicalConductLink)
                .perform();

        return this;
    }

    public EpamHomePage clickCodeOfEthicalConductLink() {
        click(codeOfEthicalConductLink);
        return this;
    }

    public CareersPage navigateToCareersPage() {
        click(careersPage);
        return new CareersPage(driver);
    }
}