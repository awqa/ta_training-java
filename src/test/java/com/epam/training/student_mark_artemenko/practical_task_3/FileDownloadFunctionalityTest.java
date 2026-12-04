package com.epam.training.student_mark_artemenko.practical_task_3;

import com.epam.training.student_mark_artemenko.sites.epam.EpamHomePage;
import com.epam.training.student_mark_artemenko.util.DriverFactory;
import com.epam.training.student_mark_artemenko.util.FileDownloadHelper;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.File;

import static com.epam.training.student_mark_artemenko.data.Constants.DOWNLOAD_DIRECTORY;

public class FileDownloadFunctionalityTest {

    private WebDriver driver;

    private EpamHomePage homePage;

    @BeforeMethod
    @Parameters({"browser"})
    public void setUp(@Optional("chrome") String browser) {

        driver = DriverFactory.createDriver(browser);

        driver.manage().window().maximize();

        homePage = new EpamHomePage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }

    @DataProvider(name = "downloadFiles")
    public Object[][] downloadFiles() {

        return new Object[][]{
                {"Code_of_Ethical_Conduct.pdf"}
        };
    }

    @Test(dataProvider = "downloadFiles")
    public void shouldDownloadCodeOfEthicalConduct(String expectedFileName) {

        homePage
                .openPage()
                .clickAcceptAllCookieButton()
                .scrollToFooter()
                .clickCodeOfEthicalConductLink();

        File downloadedFile = FileDownloadHelper.waitForDownload(
                DOWNLOAD_DIRECTORY,
                expectedFileName
        );

        Assert.assertTrue(
                downloadedFile.exists(),
                "Expected file was not downloaded: " + expectedFileName
        );

        Assert.assertTrue(
                downloadedFile.length() > 0,
                "Downloaded file is empty: " + expectedFileName
        );
    }
}