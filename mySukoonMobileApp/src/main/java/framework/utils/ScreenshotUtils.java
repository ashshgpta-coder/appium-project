package framework.utils;

import io.appium.java_client.AppiumDriver;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;

import java.text.SimpleDateFormat;

import java.util.Date;

public class ScreenshotUtils {

        // ================================================
        // DEFAULT MODE
        // OVERWRITE SCREENSHOT
        // ================================================

        public static String captureScreenshot(

                        AppiumDriver driver,
                        String fileName) {

                try {

                        // Screenshot folder

                        //String screenshotDir = System.getProperty("user.dir") + "/reports/screenshots/";
                        String platform = System.getProperty("platform", "android").toLowerCase();

                        String screenshotDir = System.getProperty("user.dir") + "/reports/" + platform + "/screenshots/";

                        // Create folder if not exists

                        new File(screenshotDir).mkdirs();

                        // Final screenshot path

                        String screenshotPath =

                                        screenshotDir
                                                        + fileName
                                                        + ".png";

                        // Capture screenshot

                        File sourceFile =

                                        ((TakesScreenshot) driver)

                                                        .getScreenshotAs(

                                                                        OutputType.FILE);

                        // Destination file

                        File destinationFile =

                                        new File(screenshotPath);

                        // Copy screenshot

                        FileUtils.copyFile(

                                        sourceFile,
                                        destinationFile);

                        return screenshotPath;

                } catch (Exception e) {

                        throw new RuntimeException(

                                        "Failed to capture screenshot",
                                        e);
                }
        }

        // ================================================
        // TIMESTAMP MODE
        // overwrite = false
        // ================================================

        public static String captureScreenshot(

                        AppiumDriver driver,
                        String fileName,
                        boolean overwrite) {

                // Default overwrite mode

                if (overwrite) {

                        return captureScreenshot(

                                        driver,
                                        fileName);
                }

                try {

                        // Timestamp

                        String timestamp =

                                        new SimpleDateFormat(

                                                        "yyyyMMdd_HHmmss")

                                                        .format(new Date());

                        // Screenshot folder

                        //String screenshotDir = System.getProperty("user.dir") + "/reports/screenshots/";
                        String platform = System.getProperty("platform", "android").toLowerCase();

                        String screenshotDir = System.getProperty("user.dir") + "/reports/" + platform + "/screenshots/";

                        // Create folder if not exists

                        new File(screenshotDir).mkdirs();

                        // Final screenshot path

                        String screenshotPath =

                                        screenshotDir
                                                        + fileName
                                                        + "_"
                                                        + timestamp
                                                        + ".png";

                        // Capture screenshot

                        File sourceFile =

                                        ((TakesScreenshot) driver)

                                                        .getScreenshotAs(

                                                                        OutputType.FILE);

                        // Destination file

                        File destinationFile =

                                        new File(screenshotPath);

                        // Copy screenshot

                        FileUtils.copyFile(

                                        sourceFile,
                                        destinationFile);

                        return screenshotPath;

                } catch (Exception e) {

                        throw new RuntimeException(

                                        "Failed to capture screenshot",
                                        e);
                }
        }

        private ScreenshotUtils() {
        }
}
