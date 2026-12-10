package com.epam.training.student_mark_artemenko.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.util.Base64;

public final class ReportManager {
    private static final ExtentReports EXTENT = create();
    private static final ThreadLocal<ExtentTest> CURRENT = new ThreadLocal<>();

    private ReportManager() {}

    private static ExtentReports create() {
        ExtentSparkReporter spark = new ExtentSparkReporter("target/reports/extent-report.html");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);
        return extent;
    }

    public static void startTest(String name, String description) {
        CURRENT.set(EXTENT.createTest(name, description));
    }
    public static void pass()                 { CURRENT.get().pass("Test passed"); }
    public static void fail(Throwable t)      { CURRENT.get().fail(t); }
    public static void skip(Throwable t)      { CURRENT.get().skip(t); }

    public static void attachScreenshot(byte[] png) {
        String base64 = Base64.getEncoder().encodeToString(png);
        CURRENT.get().info("Screenshot on failure",
                MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
    }
    public static void flush() { EXTENT.flush(); }
}