package com.epam.training.student_mark_artemenko.data;

import java.nio.file.Path;
import java.nio.file.Paths;

public class Constants {
    public static final String HEROKUAPP_DYNAMIC_LOADING_URL = "https://the-internet.herokuapp.com/dynamic_loading/1";
    public static final String EPAM_URL = "https://www.epam.com";

    public static final Path DOWNLOAD_DIRECTORY =
            Paths.get("target", "downloads");

    public static final String HELLO_WORLD_TEXT = "Hello World!";
}
