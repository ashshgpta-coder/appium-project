package tests.visual;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import framework.base.BaseTest;
import framework.media.MediaContext;
import framework.media.MediaPreparer;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.WelcomePage;
import framework.driver.DriverManager;
import io.appium.java_client.ios.IOSDriver;
import framework.pages.WelcomePage;
import framework.reports.ReportStep;
import framework.utils.EmailUtils;
import framework.utils.UserDataUtils;

public class UploadTest extends BaseTest {
 
    /*@Override
    protected void prepareTestMedia() {
 
        MediaPreparer.prepareFile(
          "uploads/test.pdf");

          //MediaPreparer.prepareImage(
          //"uploads/test.png");
          
    }*/
 
    @Test(
            groups = { "upload1" },
            description = "Onboarding Screen Carousal One")
    public void verifyMediaInjection() {
 
        byte[] fileContent =
        ((AndroidDriver)
                DriverManager.getDriver())
                .pullFile(
                        "/sdcard/Download/test.pdf");
 
/*System.out.println(
        fileContent.length > 0);*/
        System.out.println(
        "Injected file verified successfully. Bytes length : "
                + fileContent.length);
}

@Test(groups = { "upload1" }, description = "Android Image Injection Verification")
public void verifyImageInjection() {

        AndroidDriver driver = (AndroidDriver) DriverManager.getDriver();

        String[] paths = {

                        "/sdcard/DCIM/test.png",

                        "/sdcard/Pictures/test.png",

                        "/sdcard/Download/test.png",

                        "/storage/emulated/0/DCIM/test.png",

                        "/storage/emulated/0/Pictures/test.png"
        };

        for (String path : paths) {

                try {

                        byte[] content = driver.pullFile(path);

                        System.out.println(
                                        "FOUND IMAGE : "
                                                        + path
                                                        + " Size : "
                                                        + content.length);

                        break;

                } catch (Exception e) {

                        System.out.println(
                                        "NOT FOUND : "
                                                        + path);
                }
        }
}


@Test(groups = { "upload1" }, description = "iOS Image Injection Verification")
public void verifyImageInjectionIphone() {

        IOSDriver driver = (IOSDriver) DriverManager.getDriver();

        String[] paths = {

                        "@com.apple.Photos/DCIM/test.png",

                        "@com.apple.mobileslideshow/DCIM/test.png",

                        "@com.apple.Photos/Pictures/test.png"
        };

        for (String path : paths) {

                try {

                        byte[] content = driver.pullFile(path);

                        System.out.println(
                                        "FOUND IMAGE : "
                                                        + path
                                                        + " Size : "
                                                        + content.length);

                        break;

                } catch (Exception e) {

                        System.out.println(
                                        "NOT FOUND : "
                                                        + path);
                }
        }
}

@Test(
        groups = { "upload1" },
        description = "iOS File Injection Verification")
public void verifyFileInjection() {
 
    IOSDriver driver =
            (IOSDriver)
                    DriverManager.getDriver();
 
    String[] paths = {
 
            "@com.apple.DocumentsApp/Documents/test.pdf",
 
            "@com.apple.DocumentsApp/tmp/test.pdf",
 
            "@com.apple.DocumentsApp/test.pdf",
 
            "@com.apple.DocumentsApp/Documents/Downloads/test.pdf"
    };
 
    for (String path : paths) {
 
        try {
 
            byte[] content =
                    driver.pullFile(path);
 
            System.out.println(
                    "FOUND FILE : "
                            + path
                            + " Size : "
                            + content.length);
 
            break;
 
        } catch (Exception e) {
 
            System.out.println(
                    "NOT FOUND : "
                            + path);
        }
    }
}
}

/*public void verifyMediaPreparation() {
 
    MediaPreparer.prepareFile(
            "uploads/test.png");
 
    System.out.println(
            MediaContext.getUploadedMedia());
 
    System.out.println(
            MediaContext.getDisplayFileName());
 
    System.out.println(
            MediaContext.getUploadType());
}*/
    

