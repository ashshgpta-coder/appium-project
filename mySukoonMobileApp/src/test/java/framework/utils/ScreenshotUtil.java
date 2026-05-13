package framework.utils;
 
import org.apache.commons.io.FileUtils;
 
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
 
import java.io.File;
 
public class ScreenshotUtil {
 
    public static String capture(
            TakesScreenshot driver,
            String outputPath
    ) throws Exception {
 
        FileUtil.ensureParentDirectory(outputPath);
 
        File source =
                driver.getScreenshotAs(
                        OutputType.FILE
                );
 
        File destination =
                new File(outputPath);
 
        FileUtils.copyFile(
                source,
                destination
        );
 
        return destination.getAbsolutePath();
    }
 
    private ScreenshotUtil() {
    }
}