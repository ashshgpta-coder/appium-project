package framework.reports;

import framework.base.BaseTest;
import framework.utils.LoggerUtils;
import framework.utils.ScreenshotUtils;

import io.appium.java_client.AppiumDriver;

import java.io.File;

import org.apache.logging.log4j.Logger;

public class ReportStep {

    private static final Logger logger = LoggerUtils.getLogger(ReportStep.class);

    // =====================================
    // INFO ONLY
    // =====================================

    public static void info(String message) {

        logger.info(message);

        ExtentTestManager
                .getTest()
                .info(message);
    }

    // =====================================
    // INFO + SCREENSHOT
    // =====================================

    public static void infoWithScreenshot(

            String message,
            String screenshotName) {

        try {

            logger.info(message);

            AppiumDriver driver = BaseTest.getDriver();

            String screenshotPath = ScreenshotUtils.captureScreenshot(

                    driver,
                    screenshotName,
                    true);

            //ExtentTestManager.getTest().info(message).addScreenCaptureFromPath(screenshotPath);
            String relativePath = "screenshots/" + new File(screenshotPath).getName();
            ExtentTestManager.getTest().info(message).addScreenCaptureFromPath(relativePath);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to attach step screenshot",
                    e);
        }
    }

    private ReportStep() {
    }
}
