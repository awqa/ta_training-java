package com.epam.training.student_mark_artemenko.practical_task_3.pt_2_pom;

import com.epam.training.student_mark_artemenko.sites.epam.CareersPage;
import com.epam.training.student_mark_artemenko.sites.epam.EpamHomePage;
import com.epam.training.student_mark_artemenko.sites.epam.JobSearchPage;
import com.epam.training.student_mark_artemenko.util.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class LocatorsTest {

    private WebDriver driver;

    private EpamHomePage homePage;
    private CareersPage careersPage;
    private JobSearchPage jobSearchPage;

    @BeforeMethod
    public void setUp(@Optional("chrome") String browser) {
        driver = DriverFactory.createDriver(browser);
        driver.manage().window().maximize();

        homePage = new EpamHomePage(driver);
        careersPage = new CareersPage(driver);
        jobSearchPage = new JobSearchPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(description = "Validate that the user can search for a position based on criteria")
    public void userCanSearchForPositionByCriteria() {
        homePage
                .openPage()
                .clickAcceptAllCookieButton()
                .navigateToCareersPage();

        careersPage
                .navigateToJobSearchPage();

        jobSearchPage
                .selectAllAvailableCountries();
    }
}
