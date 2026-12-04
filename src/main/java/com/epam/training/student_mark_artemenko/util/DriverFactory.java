package com.epam.training.student_mark_artemenko.util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;

import static com.epam.training.student_mark_artemenko.data.Constants.DOWNLOAD_DIRECTORY;

public class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver createDriver(String browser) {

        try {
            Files.createDirectories(DOWNLOAD_DIRECTORY);
        } catch (IOException e) {
            throw new RuntimeException("Could not create download directory", e);
        }

        return switch (browser.toLowerCase()) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();

                Map<String, Object> preferences = new HashMap<>();

                preferences.put(
                        "download.default_directory",
                        DOWNLOAD_DIRECTORY.toAbsolutePath().toString()
                );

                preferences.put("download.prompt_for_download", false);
                preferences.put("download.directory_upgrade", true);

                options.setExperimentalOption("prefs", preferences);

                yield new ChromeDriver(options);
            }

            case "firefox" -> new FirefoxDriver();

            case "edge" -> new EdgeDriver();

            default -> throw new IllegalArgumentException(
                    "Unsupported browser: " + browser
            );
        };
    }
}