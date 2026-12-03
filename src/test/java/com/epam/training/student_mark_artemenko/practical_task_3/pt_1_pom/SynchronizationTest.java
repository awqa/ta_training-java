package com.epam.training.student_mark_artemenko.practical_task_3.pt_1_pom;

import com.epam.training.student_mark_artemenko.sites.herokuapp.HerokuHomePage;
import com.epam.training.student_mark_artemenko.util.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;


import static com.epam.training.student_mark_artemenko.data.Constants.HELLO_WORLD_TEXT;

public class SynchronizationTest {
    private WebDriver driver;

    private HerokuHomePage homePage;

    @BeforeMethod
    public void setUp(@Optional("chrome") String browser) {
        driver = DriverFactory.createDriver(browser);
        driver.manage().window().maximize();

        homePage = new HerokuHomePage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void helloWorldTextIsDisplayedAfterLoadingFinishes() {
        String helloWorldText = homePage
                .openPage()
                .clickStartButton()
                .getHelloWorldText();

        Assert.assertEquals(helloWorldText, HELLO_WORLD_TEXT,
                "Unexpected text after dynamic loading finished");
    }
}