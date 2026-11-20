package com.epam.training.student_mark_artemenko.practical_task_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

import static com.epam.training.student_mark_artemenko.data.Constants.EPAM_URL;

public class LocatorsTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    @Parameters({"location", "keyword"})
    @Test(description = "Validate that the user can search for a position based on criteria")
    public void userCanSearchForPositionByCriteria(
            @Optional("All Locations") String location,
            @Optional("Java") String keyword) {

        driver.get(EPAM_URL);
        click(By.id("onetrust-accept-btn-handler"));
        click(By.linkText("Careers"));
        click(By.xpath("//div[@class='pinned-button']//a[contains(@href, 'start-your-search-here')]"));

        click(By.cssSelector("input[aria-label='Choose your country']"));
        click(By.xpath("//li[normalize-space()='" + location + "']"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("search"))).sendKeys(keyword);
        click(By.xpath("//span[normalize-space()='Remote']"));
        click(By.xpath("//button//span[normalize-space()='Search']"));
        click(By.xpath("(//a[contains(@href, '/careers/job-listings/')])[1]"));
        click(By.xpath("//button//span[contains(., 'apply')]"));

        String description = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='description-content']"))).getText();

        Assert.assertTrue(description.toLowerCase().contains(keyword.toLowerCase()),
                "Job description does not mention " + keyword);
    }
}