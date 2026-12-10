package com.epam.training.student_mark_artemenko.util;

import com.epam.training.student_mark_artemenko.config.ConfigurationManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ScreenshotUtil {
    private ScreenshotUtil() {}

    public static byte[] capture(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    public static Path save(byte[] png, String testName) {
        try {
            Files.createDirectories(ConfigurationManager.screenshotDir());
            Path file = ConfigurationManager.screenshotDir().resolve(testName + "_" + System.currentTimeMillis() + ".png");
            return Files.write(file, png);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not save screenshot", e);
        }
    }
}
