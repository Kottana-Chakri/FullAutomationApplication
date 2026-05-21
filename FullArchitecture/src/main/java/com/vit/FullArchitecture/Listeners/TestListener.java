package com.vit.FullArchitecture.Listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.vit.FullArchitecture.Base.BaseTest;
import com.vit.FullArchitecture.Utils.ScreenshotUtils;
import com.vit.FullArchitecture.reports.extentManager;

public class TestListener implements ITestListener {

    ExtentReports extent =
            extentManager.getReport();

    ExtentTest test;

    @Override
    public void onTestStart(
            ITestResult result) {

        test =
        extent.createTest(
                result.getName());

        System.out.println(
                "Test Started : "
                + result.getName());
    }

    @Override
    public void onTestSuccess(
            ITestResult result) {

        test.pass("TEST PASSED");

        System.out.println(
                "Test Passed : "
                + result.getName());
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        System.out.println(
                "Test Failed : "
                + result.getName());

        BaseTest base =
                (BaseTest) result.getInstance();

        WebDriver driver =
                base.getDriver();

        String screenshotPath =
                ScreenshotUtils.captureScreenshot(
                        driver,
                        result.getName());

        test.fail(result.getThrowable());

        try {

            test.addScreenCaptureFromPath(
                    "../" + screenshotPath);

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(
            ITestContext context) {

        extent.flush();
    }
}