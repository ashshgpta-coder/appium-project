package tests.visual;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import data.DataLoader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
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
import framework.utils.DataReader;
import framework.utils.EmailUtils;
import framework.utils.UserDataUtils;

public class IOSGalleryUploadTest extends BaseTest {
 
    private AppiumDriver driver;
 
    private WelcomePage welcomePage;
 
    private SSOLoginRegisterForgotPasswordPage ssoPage;
 
    /*@Override
    protected void prepareTestMedia() {
         //MediaPreparer.prepareImage(
          //      "uploads/test.png");
         MediaPreparer.prepareImage(
            DataReader.get(
                    "data/healthImage.json",
                    "self.file"));



    }*/
 
    @Test(
            groups = {
                    "functionalupload",
                    "sprint2",
                    "ssotest",
                    "upload"
            },
            description = "iOS OCR Gallery Upload Flow")
    public void verifyIOSGalleryUploadFlow() {
 
        driver =
                DriverManager.getDriver();
 
        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(30));
 
        welcomePage =
                new WelcomePage(driver);
 
        ssoPage =
                new SSOLoginRegisterForgotPasswordPage(driver);
 
        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData =
                (Map<String, Object>)
                        DataLoader.get(
                                "sukoon-content.json",
                                "sso");
 
        String registeredEmail =
                (String)
                        ssoData.get(
                                "registeredEmail");
 
        String password =
                (String)
                        ssoData.get(
                                "defaultPassword");
 
        // ============================================
        // LOGIN FLOW
        // ============================================
 
        ReportStep.info(
                "Navigating to Sign In screen");
 
        welcomePage.clickGetStarted();
 
        welcomePage.clickIamSukoonCustomer();
 
        welcomePage.clickSignInWithEmail();
 
        Assert.assertTrue(
                ssoPage.isSignInHeadingDisplayed(),
                "Login heading should be displayed");
 
        ReportStep.info(
                "Entering email and password");
 
        ssoPage.enterEmail(
                registeredEmail);
 
        ssoPage.enterPassword(
                password);
 
        ssoPage.clickLoginButton();
 
        ssoPage.clickSkipForNowButton();
 
        ssoPage.clickBiometricCloseButton();
 
        Assert.assertTrue(
                ssoPage.isHomeTabDisplayed(),
                "Home tab should be displayed");
 
        // ============================================
        // OCR FLOW
        // ============================================
 
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(
                                "health-insurance-option")))
                .click();
 
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(
                                "legal-terms-preview-agree-button")))
                .click();
 
        /*wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(
                                "legal-terms-manager-bottom-sheet-close-button")))
                .click();*/
 
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(
                                "emirates-id-option")))
                .click();
 
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(
                                "Scan Emirates ID using OCR")))
                .click();
 
        // ============================================
        // SELECT GALLERY
        // ============================================
 
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(
                                "EmiratesIdScreen-document-picker-option-gallery-icon")))
                .click();
 
        // ============================================
        // WAIT FOR PHOTO PICKER
        // ============================================
 
        wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        AppiumBy.xpath(
                                "//XCUIElementTypeCollectionView")));
 
        // ============================================
        // WAIT FOR IMAGES
        // ============================================
 
        wait.until(
                driver1 ->
                        driver.findElements(
                                        AppiumBy.xpath(
                                                "//XCUIElementTypeImage[@name='PXGGridLayout-Info']"))
                                .size() > 0);
 
        List<WebElement> images =
                driver.findElements(
                        AppiumBy.xpath(
                                "//XCUIElementTypeImage[@name='PXGGridLayout-Info']"));
 
        System.out.println(
                "Total gallery images : "
                        + images.size());
 
        // ============================================
        // SELECT FIRST IMAGE
        // ============================================
 
        images.get(0).click();
 
        ReportStep.infoWithScreenshot(
                "Gallery image selected successfully",
                "IOSGalleryImageSelected");
    }
}