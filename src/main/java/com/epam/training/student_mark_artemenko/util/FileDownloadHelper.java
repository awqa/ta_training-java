package com.epam.training.student_mark_artemenko.util;

import org.openqa.selenium.support.ui.FluentWait;

import java.io.File;
import java.nio.file.Path;
import java.time.Duration;

public class FileDownloadHelper {

    private static final Duration TIMEOUT = Duration.ofSeconds(30);
    private static final Duration POLLING_INTERVAL = Duration.ofMillis(500);

    public static File waitForDownload(Path downloadDirectory, String expectedFileName) {

        return new FluentWait<>(downloadDirectory)
                .withTimeout(TIMEOUT)
                .pollingEvery(POLLING_INTERVAL)
                .until(directory -> {

                    File expectedFile = directory.resolve(expectedFileName).toFile();

                    File[] partialFiles = directory.toFile()
                            .listFiles((dir, name) ->
                                    name.endsWith(".crdownload") ||
                                            name.endsWith(".tmp"));

                    boolean noPartialFiles = partialFiles == null || partialFiles.length == 0;

                    if (expectedFile.exists()
                            && expectedFile.length() > 0
                            && noPartialFiles) {

                        return expectedFile;
                    }

                    return null;
                });
    }
}