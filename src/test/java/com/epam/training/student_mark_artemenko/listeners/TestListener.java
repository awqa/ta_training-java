package com.epam.training.student_mark_artemenko.listeners;

import com.epam.training.student_mark_artemenko.reporting.ReportManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final Logger log = LoggerFactory.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        log.info("=== START: {} ===", result.getMethod().getMethodName());
        ReportManager.startTest(result.getMethod().getMethodName(), result.getMethod().getDescription());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("=== PASSED: {} ===", result.getMethod().getMethodName());
        ReportManager.pass();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("=== FAILED: {} ===", result.getMethod().getMethodName(), result.getThrowable());
        ReportManager.fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("=== SKIPPED: {} ===", result.getMethod().getMethodName());
        ReportManager.skip(result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        ReportManager.flush();
    }
}