package tests;

import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.HomePage;
import framework.pages.SupportPage;
import framework.reports.ReportStep;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.WebDriver.Navigation;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserStackFAQNavigationTest extends BaseTest {

    @Test(
            groups = {"hybrid123"},
            description =
                   "Req: 268993 | Validation of FAQ WebView Navigation Flow and website navigation flow"
    )
    public void validateFaqWebViewNavigationFlow() throws InterruptedException {

        AppiumDriver driver =
                DriverManager.getDriver();
   

        HomePage homePage =
                new HomePage(driver);

        SupportPage supportPage =
                new SupportPage(driver);

        // ================================
        // STEP 1
        // Launch App
        // ================================

        Assert.assertTrue(
                homePage.isLandingScreenDisplayed(),
                "Landing screen not displayed"
        );

        ReportStep.infoWithScreenshot(
                "Application launched successfully",
                "App Launch"
        );

        // ================================
        // STEP 2
        // Tap Get Started
        // ================================

        homePage.clickGetStarted();

        homePage.waitForiamSukoonCustomerScreenToLoad();

        ReportStep.infoWithScreenshot(
                "Clicked on GET STARTED",
                "Get Started"
        );

        // ================================
        // STEP 3
        // Tap Find Support
        // ================================

        supportPage.clickFindSupport();

        ReportStep.infoWithScreenshot(
                "Find Support button is clicked",
                "Find Support"
        );

        // ================================
        // STEP 4
        // Loader Validation
        // ================================

        /*
        Assert.assertTrue(
                supportPage.isLoaderDisplayed(),
                "Loader not displayed before GET IN TOUCH screen"
        );
        */

        // ================================
        // STEP 5
        // Validate GET IN TOUCH Screen
        // ================================

        Assert.assertTrue(
                supportPage.isGetInTouchScreenDisplayed(),
                "GET IN TOUCH screen not displayed"
        );

        ReportStep.infoWithScreenshot(
                "GET IN TOUCH screen displayed",
                "GET IN TOUCH"
        );

        // ================================
        // STEP 6
        // Click Browse FAQs
        // ================================

        supportPage.clickBrowseFaqs();
        ReportStep.infoWithScreenshot(
                "Browse FAQs is clicked",
                "Browse FAQs"
        );
        Thread.sleep(8000);
         Assert.assertTrue(
                supportPage.webViewScreenDisplayed(),
                "webViewScreen not displayed"
        );
        

        
        supportPage.navigateBack();
        Assert.assertTrue(
                supportPage.isGetInTouchScreenDisplayed(),
                "GET IN TOUCH screen not displayed"
        );
        supportPage.clickOnWebsite();
        ReportStep.infoWithScreenshot(
                "Clicked on WebsiteButton",
                "Website"
        );
        Thread.sleep(8000);
        
        
        supportPage.navigateBack();
        Assert.assertTrue(
                supportPage.isGetInTouchScreenDisplayed(),
                "GET IN TOUCH screen not displayed"
        );




        // ================================
        // STEP 7
        // Loader Validation
        // ================================

        /*
        Assert.assertTrue(
                supportPage.isLoaderDisplayed(),
                "Loader not displayed before FAQ WebView screen"
        );
        */

        // ================================
        // STEP 8
        // Switch To WebView
        // ================================
        
        // String contextInfo =
        //         supportPage.switchToWebView();

        // ReportStep.info(
        //         contextInfo
        // );

        // // ================================
        // // STEP 9
        // // Accept Popup
        // // ================================

        // supportPage.clickAcceptAndClose();

        // ReportStep.infoWithScreenshot(
        //         "Handled ACCEPT & CLOSE popup",
        //         "FAQ Popup"
        // );

        // // ================================
        // // STEP 10
        // // Validate FAQ Screen
        // // ================================

        // Assert.assertTrue(
        //         supportPage.isFaqPageDisplayed(),
        //         "FAQ page not displayed"
        // );

        // ReportStep.infoWithScreenshot(
        //         "FAQ WebView screen displayed",
        //         "FAQ Screen"
        // );

        // // ================================
        // // STEP 11
        // // Navigate Back
        // // ================================

        // supportPage.navigateBack();

        // supportPage.switchToNativeApp();

        // // ================================
        // // STEP 12
        // // Validate Native Screen
        // // ================================

        // Assert.assertTrue(
        //         supportPage.isGetInTouchScreenDisplayed(),
        //         "Failed to navigate back to native screen"
        // );

        // ReportStep.infoWithScreenshot(
        //         "Successfully navigated back to native screen",
        //         "Native Screen"
        // );
    }
}
