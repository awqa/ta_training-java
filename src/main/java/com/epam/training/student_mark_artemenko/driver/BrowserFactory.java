package com.epam.training.student_mark_artemenko.driver;

import com.epam.training.student_mark_artemenko.config.Browser;
import com.epam.training.student_mark_artemenko.config.ConfigurationManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public final class BrowserFactory {
    private BrowserFactory() {}

    public static WebDriver create(Browser browser) {
        Path downloads = ConfigurationManager.downloadDir();
        try {
            Files.createDirectories(downloads);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not create download directory", e);
        }
        return switch (browser) {
            case CHROME -> new ChromeDriver(chromeOptions(downloads));
            case FIREFOX -> new FirefoxDriver(firefoxOptions(downloads));
        };
    }

    private static ChromeOptions chromeOptions(Path downloads) {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloads.toString());
        prefs.put("download.prompt_for_download", false);
        prefs.put("download.directory_upgrade", true);
        prefs.put("plugins.always_open_pdf_externally", true);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--window-size=" + ConfigurationManager.windowWidth()
                + "," + ConfigurationManager.windowHeight());
        if (ConfigurationManager.headless()) options.addArguments("--headless=new");
        return options;
    }

    private static FirefoxOptions firefoxOptions(Path downloads) {
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("browser.download.folderList", 2);
        options.addPreference("browser.download.dir", downloads.toString());
        options.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf");
        options.addPreference("pdfjs.disabled", true);
        options.addArguments("--width=" + ConfigurationManager.windowWidth(),
                "--height=" + ConfigurationManager.windowHeight());
        if (ConfigurationManager.headless()) options.addArguments("-headless");
        return options;
    }
}