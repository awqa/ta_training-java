package com.epam.training.student_mark_artemenko.practical_task_3.pt_1_pom;

import com.epam.training.student_mark_artemenko.base.BaseTest;
import com.epam.training.student_mark_artemenko.config.ConfigurationManager;
import com.epam.training.student_mark_artemenko.sites.herokuapp.DynamicLoadingPage;
import org.testng.annotations.Test;

public class DynamicLoadingTest extends BaseTest {
    private static final String EXPECTED_TEXT = "Hello World!";

    @Test(description = "Hello World text appears after loading finishes")
    public void helloWorldIsDisplayedAfterLoading() {
        String text = new DynamicLoadingPage(driver)
                .openPage(ConfigurationManager.baseUrl())
                .start()
                .getResultText();

        assertEquals(text, EXPECTED_TEXT, "Text after dynamic loading");
    }
}
