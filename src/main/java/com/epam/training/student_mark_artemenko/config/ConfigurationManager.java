package com.epam.training.student_mark_artemenko.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Properties;

public final class ConfigurationManager {
    private static final Properties PROPS = load();

    private ConfigurationManager() {}

    private static Properties load() {
        try (InputStream in = ConfigurationManager.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (in == null) throw new IllegalStateException("config.properties not found on classpath");
            Properties p = new Properties();
            p.load(in);
            return p;
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read config.properties", e);
        }
    }

    private static String get(String key) {
        String value = System.getProperty(key, PROPS.getProperty(key));
        if (value == null || value.isBlank()) throw new IllegalStateException("Missing config key: " + key);
        return value.trim();
    }

    public static String baseUrl()          { return get("base.url"); }
    public static String herokuappUrl()     { return get("herokuapp.url"); }
    public static Browser browser()         { return Browser.from(get("browser")); }
    public static boolean headless()        { return Boolean.parseBoolean(get("headless")); }
    public static int windowWidth()         { return Integer.parseInt(get("window.width")); }
    public static int windowHeight()        { return Integer.parseInt(get("window.height")); }
    public static Duration explicitWait()   { return Duration.ofSeconds(Long.parseLong(get("explicit.wait.seconds"))); }
    public static Path downloadDir()        { return Path.of(get("download.dir")).toAbsolutePath(); }
    public static Path screenshotDir()      { return Path.of(get("screenshot.dir")).toAbsolutePath(); }
}
