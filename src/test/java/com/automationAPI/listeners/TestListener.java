package com.automationAPI.listeners;

import com.automationAPI.base.BaseTest;
import com.automationAPI.utils.ExtentManager;
import com.automationAPI.utils.ExtentTestManager;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    public void onStart(ITestContext context) { System.out.println("Suite Started"); }

    public void onFinish(ITestContext context) {
        ExtentManager.getInstance().flush(); // Rationale: Writes everything to the HTML file
    }

    public void onTestStart(ITestResult result) {
        ExtentTestManager.startTest(result.getMethod().getMethodName());
    }

    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().log(Status.PASS, "Test Passed");
    }

    public void onTestFailure(ITestResult result) {
        // 1. Get the driver for the current failing thread
        Object testClass = result.getInstance();
        var driver = ((BaseTest) testClass).getDriver();

        // 2. Capture Screenshot as Base64 (Corporate preference: No extra files to manage)
        String base64Code = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);

        // 3. Log failure and attach screenshot to the report
        ExtentTestManager.getTest().log(Status.FAIL, "Test Failed: " + result.getThrowable());
        ExtentTestManager.getTest().addScreenCaptureFromBase64String(base64Code, "Failure Screenshot");
    }
}