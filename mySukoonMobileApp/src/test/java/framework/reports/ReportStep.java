package framework.reports;

import framework.base.BaseTest;
import framework.service.ExtentAttachmentUtil;
import framework.utils.LoggerUtils;
import framework.utils.ScreenshotUtils;

import io.appium.java_client.AppiumDriver;

import org.apache.logging.log4j.Logger;

public class ReportStep {

    private static final Logger logger =
            LoggerUtils.getLogger(ReportStep.class);

    // =====================================
    // INFO ONLY
    // =====================================

    public static void info(String message) {

        logger.info(message);

        ExtentTestManager.getTest().info(message);
    }

    // =====================================
    // INFO + SCREENSHOT
    // =====================================

    public static void infoWithScreenshot(

            String message,
            String screenshotName) {

        try {

            logger.info(message);

            AppiumDriver driver =
                    BaseTest.getDriver();

            String screenshotPath =
                    ScreenshotUtils.captureScreenshot(

                            driver,
                            screenshotName,
                            true);

            ExtentAttachmentUtil.attachImage(

                    ExtentTestManager.getTest(),
                    screenshotPath,
                    message);

        } catch (Exception e) {

            throw new RuntimeException(

                    "Failed to attach step screenshot",
                    e);
        }
    }

    private ReportStep() {
    }
}