package framework.reports;

import framework.utils.TestNameBuilder;
import framework.service.ExtentAttachmentUtil;

import com.aventstack.extentreports.Status;

import framework.base.BaseTest;

import framework.utils.ScreenshotUtils;

import io.appium.java_client.AppiumDriver;



import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class TestListener implements ITestListener {

    // ================================
    // TEST START
    // ================================

    @Override
    public void onTestStart(ITestResult result) {

        String description = result.getMethod().getDescription();

        String testName = (description != null && !description.isBlank()) ? description : result.getMethod().getMethodName();

        ExtentTestManager.setTest(

                //ExtentManager.getInstance().createTest(testName)
                ExtentManager.getInstance().createTest(TestNameBuilder.build(result)));
    }

    // ================================
    // TEST SUCCESS
    // ================================

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTestManager.getTest().log(Status.PASS, "Test Passed");
    }

    // ================================
    // TEST FAILURE
    // ================================

    @Override
public void onTestFailure(ITestResult result) {

    try {

        AppiumDriver driver = BaseTest.getDriver();

        String screenshotPath =
                ScreenshotUtils.captureScreenshot(
                        driver,
                        result.getMethod().getMethodName());

        ExtentAttachmentUtil.attachImage(

                ExtentTestManager.getTest(),
                screenshotPath,
                "Failure Screenshot");

        ExtentTestManager.getTest().fail(result.getThrowable());

    } catch (Exception e) {

        ExtentTestManager.getTest().fail(
                "Failed to capture screenshot : "
                        + e.getMessage());
    }
}

    // ================================
    // TEST SKIPPED
    // ================================

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTestManager.getTest().log(Status.SKIP, "Test Skipped");
    }

    // ================================
    // FINISH
    // ================================

    @Override
    public void onFinish(ITestContext context) {

        // Write everything to report
        ExtentManager.getInstance().flush();

        // Cleanup thread
        ExtentTestManager.unload();
    }
}