package framework.utils;
 
import io.appium.java_client.AppiumDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
 
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
 
public class ScreenshotUtils {
 
    // ================================
    // CAPTURE SCREENSHOT
    // ================================
 
    public static String captureScreenshot(
            AppiumDriver driver,
            String testName
    ) {
 
        try {
 
            // Timestamp for unique file names
            String timestamp =
                    new SimpleDateFormat(
                            "yyyyMMdd_HHmmss"
                    ).format(new Date());
 
            // Screenshot folder
            String screenshotDir =
                    System.getProperty("user.dir")
                            + "/reports/screenshots/";
 
            // Create folder if not exists
            new File(screenshotDir).mkdirs();
 
            // Final file path
            String screenshotPath =
                    screenshotDir
                            + testName
                            + "_"
                            + timestamp
                            + ".png";
 
            // Capture screenshot
            File sourceFile =
                    ((TakesScreenshot) driver)
                            .getScreenshotAs(
                                    OutputType.FILE
                            );
 
            // Destination file
            File destinationFile =
                    new File(screenshotPath);
 
            // Copy screenshot
            FileUtils.copyFile(
                    sourceFile,
                    destinationFile
            );
 
            return screenshotPath;
 
        } catch (Exception e) {
 
            throw new RuntimeException(
                    "Failed to capture screenshot",
                    e
            );
        }
    }
}