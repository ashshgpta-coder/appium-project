package tests;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.HomePage;
import framework.pages.FindSupportPage;
import framework.reports.ReportStep;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver.Navigation;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class FindSupportLink extends BaseTest {

        private JsonNode testData;
        private FindSupportPage supportPage;

        // @Test(
        // groups = {"hybrid123"},
        // description =
        // "Req: 268993 | Validation of FAQ WebView Navigation Flow and website
        // navigation flow"
        // )
        // public void validateFaqWebViewNavigationFlow() throws InterruptedException {

        // AppiumDriver driver =
        // DriverManager.getDriver();

        // HomePage homePage =
        // new HomePage(driver);

        // SupportPage supportPage =
        // new SupportPage(driver);

        // // ================================
        // // STEP 1
        // // Launch App
        // // ================================

        // Assert.assertTrue(
        // homePage.isLandingScreenDisplayed(),
        // "Landing screen not displayed"
        // );

        // ReportStep.infoWithScreenshot(
        // "Application launched successfully",
        // "App Launch"
        // );

        // // ================================
        // // STEP 2
        // // Tap Get Started
        // // ================================

        // homePage.clickGetStarted();

        // homePage.waitForiamSukoonCustomerScreenToLoad();

        // ReportStep.infoWithScreenshot(
        // "Clicked on GET STARTED",
        // "Get Started"
        // );

        // // ================================
        // // STEP 3
        // // Tap Find Support
        // // ================================

        // supportPage.clickFindSupport();

        // ReportStep.infoWithScreenshot(
        // "Find Support button is clicked",
        // "Find Support"
        // );

        // // ================================
        // // STEP 4
        // // Loader Validation
        // // ================================

        // /*
        // Assert.assertTrue(
        // supportPage.isLoaderDisplayed(),
        // "Loader not displayed before GET IN TOUCH screen"
        // );
        // */

        // // ================================
        // // STEP 5
        // // Validate GET IN TOUCH Screen
        // // ================================

        // Assert.assertTrue(
        // supportPage.isGetInTouchScreenDisplayed(),
        // "GET IN TOUCH screen not displayed"
        // );

        // ReportStep.infoWithScreenshot(
        // "GET IN TOUCH screen displayed",
        // "GET IN TOUCH"
        // );

        // // ================================
        // // STEP 6
        // // Click Browse FAQs
        // // ================================

        // supportPage.clickBrowseFaqs();
        // ReportStep.infoWithScreenshot(
        // "Browse FAQs is clicked",
        // "Browse FAQs"
        // );
        // Thread.sleep(8000);
        // Assert.assertTrue(
        // supportPage.webViewScreenDisplayed(),
        // "webViewScreen not displayed"
        // );

        // supportPage.navigateBack();
        // Assert.assertTrue(
        // supportPage.isGetInTouchScreenDisplayed(),
        // "GET IN TOUCH screen not displayed"
        // );
        // supportPage.clickOnWebsite();
        // ReportStep.infoWithScreenshot(
        // "Clicked on WebsiteButton",
        // "Website"
        // );
        // Thread.sleep(8000);

        // supportPage.navigateBack();
        // Assert.assertTrue(
        // supportPage.isGetInTouchScreenDisplayed(),
        // "GET IN TOUCH screen not displayed"
        // );

        // // ================================
        // // STEP 7
        // // Loader Validation
        // // ================================

        // /*
        // Assert.assertTrue(
        // supportPage.isLoaderDisplayed(),
        // "Loader not displayed before FAQ WebView screen"
        // );
        // */

        // // ================================
        // // STEP 8
        // // Switch To WebView
        // // ================================

        // // String contextInfo =
        // // supportPage.switchToWebView();

        // // ReportStep.info(
        // // contextInfo
        // // );

        // // // ================================
        // // // STEP 9
        // // // Accept Popup
        // // // ================================

        // // supportPage.clickAcceptAndClose();

        // // ReportStep.infoWithScreenshot(
        // // "Handled ACCEPT & CLOSE popup",
        // // "FAQ Popup"
        // // );

        // // // ================================
        // // // STEP 10
        // // // Validate FAQ Screen
        // // // ================================

        // // Assert.assertTrue(
        // // supportPage.isFaqPageDisplayed(),
        // // "FAQ page not displayed"
        // // );

        // // ReportStep.infoWithScreenshot(
        // // "FAQ WebView screen displayed",
        // // "FAQ Screen"
        // // );

        // // // ================================
        // // // STEP 11
        // // // Navigate Back
        // // // ================================

        // // supportPage.navigateBack();

        // // supportPage.switchToNativeApp();

        // // // ================================
        // // // STEP 12
        // // // Validate Native Screen
        // // // ================================

        // // Assert.assertTrue(
        // // supportPage.isGetInTouchScreenDisplayed(),
        // // "Failed to navigate back to native screen"
        // // );

        // // ReportStep.infoWithScreenshot(
        // // "Successfully navigated back to native screen",
        // // "Native Screen"
        // // );
        // }

        @Test(groups = { "functiona" }, description = "Req: 268993 | AC1: Validate Find Support screen components - title, working hours, contact options, FAQs card")
        public void validateFindSupportScreenComponents() throws IOException, InterruptedException {

                AppiumDriver driver = DriverManager.getDriver();
                HomePage homePage = new HomePage(driver);
                supportPage = new FindSupportPage(driver);

                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);

                // ================================
                // STEP 1: Launch App
                // ================================

                Assert.assertTrue(
                                homePage.isLandingScreenDisplayed(),
                                "Landing screen not displayed");

                ReportStep.infoWithScreenshot(
                                "Application launched successfully",
                                "App Launch");

                // ================================
                // STEP 2: Tap Get Started
                // ================================

                homePage.clickGetStarted();
                homePage.waitForiamSukoonCustomerScreenToLoad();

                ReportStep.infoWithScreenshot(
                                "Clicked on GET STARTED",
                                "Get Started");

                // ================================
                // STEP 3: Tap Find Support
                // ================================

                supportPage.clickFindSupport();

                ReportStep.infoWithScreenshot(
                                "Find Support button is clicked",
                                "Find Support");

                // ================================
                // STEP 4: AC1 - Validate Screen Title
                // ================================

                String ac1LogMessage = testData.get("findSupport").get("logMessages").get("ac1Validation").asText();
                ReportStep.info(ac1LogMessage);

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("screenTitleDisplayed")
                                                .asText());

                ReportStep.infoWithScreenshot(
                                "GET IN TOUCH screen title validated",
                                "Screen Title");

                // ================================
                // STEP 5: AC1 - Validate Working Hours
                // ================================

                Assert.assertTrue(
                                supportPage.isWorkingHoursDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("workingHoursDisplayed")
                                                .asText());

                ReportStep.infoWithScreenshot(
                                "Working hours text displayed and validated",
                                "Working Hours");

                // ================================
                // STEP 6: AC1 - Validate All Contact Options
                // ================================

                Assert.assertTrue(
                                supportPage.isCallUaeTollFreeDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("callUaeTollFreeDisplayed")
                                                .asText());

                Assert.assertTrue(
                                supportPage.isCallOutsideUaeTollFreeDisplayed(),
                                testData.get("findSupport").get("validationMessages")
                                                .get("callOutsideUaeTollFreeDisplayed").asText());

                Assert.assertTrue(
                                supportPage.isChatWithUsDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("chatWithUsDisplayed")
                                                .asText());

                Assert.assertTrue(
                                supportPage.isEmailDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("emailDisplayed").asText());

                Assert.assertTrue(
                                supportPage.isWebsiteDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("websiteDisplayed").asText());

                ReportStep.infoWithScreenshot(
                                "All contact options validated successfully",
                                "Contact Options");

                // ================================
                // STEP 7: AC1 - Validate Browse FAQs Card
                // ================================
                // WebElement faq=driver.findElement(supportPage.browseFaqsButtonAndroid);
                // supportPage.scrollToElement(driver, faq);
                // Thread.sleep(2000);
                supportPage.scrollToText("Browse FAQs");

                Assert.assertTrue(
                                supportPage.isBrowseFaqsCardDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("browseFaqsCardDisplayed")
                                                .asText());

                Assert.assertTrue(
                                supportPage.isBrowseFaqsDescriptionDisplayed(),
                                testData.get("findSupport").get("validationMessages")
                                                .get("browseFaqsDescriptionDisplayed").asText());

                ReportStep.infoWithScreenshot(
                                "Browse FAQs card and description validated",
                                "Browse FAQs Card");
        }

        @Test(groups = { "functional" }, description = "Req: 268993 | AC2: Validate loader display for dynamic content")
        public void validateLoaderForDynamicContent() throws IOException {

                AppiumDriver driver = DriverManager.getDriver();
                HomePage homePage = new HomePage(driver);
                supportPage = new FindSupportPage(driver);
                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);

                // ================================
                // STEP 1: Launch App and Navigate
                // ================================

                Assert.assertTrue(
                                homePage.isLandingScreenDisplayed(),
                                "Landing screen not displayed");

                homePage.clickGetStarted();
                homePage.waitForiamSukoonCustomerScreenToLoad();

                // ================================
                // STEP 2: Click Find Support
                // ================================

                supportPage.clickFindSupport();

                // ================================
                // STEP 3: AC2 - Validate Loader Behavior
                // ================================

                String ac2LogMessage = testData.get("findSupport").get("logMessages").get("ac2Validation").asText();
                ReportStep.info(ac2LogMessage);

                boolean loaderBehaviorValid = supportPage.validateLoaderBehavior(10);

                Assert.assertTrue(
                                loaderBehaviorValid,
                                testData.get("findSupport").get("validationMessages")
                                                .get("loaderDisplayedAndDisappeared").asText());

                ReportStep.infoWithScreenshot(
                                "Loader behavior validated - displayed and disappeared after content load",
                                "Loader Validation");

                // ================================
                // STEP 4: Verify Content Loaded
                // ================================

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("screenTitleDisplayed")
                                                .asText());

                ReportStep.infoWithScreenshot(
                                "Content loaded successfully after loader disappeared",
                                "Content Loaded");
        }

        @Test(groups = { "functional" }, description = "Req: 268993 | AC5-AC10: Validate contact option actions - Call UAE, Call Outside UAE, Chat, Email, Website, Browse FAQs")
        public void validateContactOptionActions() throws IOException, InterruptedException {

                AppiumDriver driver = DriverManager.getDriver();
                HomePage homePage = new HomePage(driver);
                supportPage = new FindSupportPage(driver);
                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);

                // ================================
                // STEP 1: Launch App and Navigate to Find Support
                // ================================

                Assert.assertTrue(
                                homePage.isLandingScreenDisplayed(),
                                "Landing screen not displayed");

                homePage.clickGetStarted();
                homePage.waitForiamSukoonCustomerScreenToLoad();
                supportPage.clickFindSupport();

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("screenTitleDisplayed")
                                                .asText());

                ReportStep.infoWithScreenshot(
                                "Navigated to Find Support screen",
                                "Find Support Screen");

                // ================================
                // STEP 2: AC5 - Validate Call UAE Toll Free
                // ================================

                // String ac5LogMessage = testData.get("findSupport").get("logMessages").get("ac5Validation").asText();
                // ReportStep.info(ac5LogMessage);

                // supportPage.clickCallUaeTollFree();

                // ReportStep.infoWithScreenshot(
                //                 "Call UAE Toll Free clicked - Note: Dialer validation limited by platform restrictions",
                //                 "Call UAE Action");

                // // Navigate back to Find Support screen
                // // supportPage.navigateBack();
                // // Thread.sleep(2000);

                // Assert.assertTrue(
                //                 supportPage.isGetInTouchScreenDisplayed(),
                //                 testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
                //                                 .asText());

                // ================================
                // STEP 3: AC6 - Validate Call Outside UAE Toll Free
                // ================================

                // String ac6LogMessage = testData.get("findSupport").get("logMessages").get("ac6Validation").asText();
                // ReportStep.info(ac6LogMessage);

                // Not in scope

                // supportPage.clickCallOutsideUaeTollFree();

                // ReportStep.infoWithScreenshot(
                // "Call Outside UAE Toll Free clicked - Note: Dialer validation limited by
                // platform restrictions",
                // "Call Outside UAE Action");

                // Navigate back to Find Support screen
                // supportPage.navigateBack();
                // Thread.sleep(2000);

                // Assert.assertTrue(
                // supportPage.isCallOutsideUaeTollFreeClicked(),
                // testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
                // .asText());

                // ================================
                // STEP 4: AC7 - Validate Chat With Us
                // ================================

                String ac7LogMessage = testData.get("findSupport").get("logMessages").get("ac7Validation").asText();
                ReportStep.info(ac7LogMessage);

                supportPage.clickChatWithUs();

                ReportStep.infoWithScreenshot(
                                "Chat With Us clicked - Genesis chat experience should open",
                                "Chat Action");

                // Navigate back to Find Support screen
                // supportPage.navigateBack();
                // Thread.sleep(2000);

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
                                                .asText());

                // ================================
                // STEP 5: AC8 - Validate Email
                // ================================

                String ac8LogMessage = testData.get("findSupport").get("logMessages").get("ac8Validation").asText();
                ReportStep.info(ac8LogMessage);

                supportPage.clickEmail();

                ReportStep.infoWithScreenshot(
                                "Email clicked - Email client should open with service@sukoon.com",
                                "Email Action");

                // Navigate back to Find Support screen
                supportPage.navigateBack();
                // Thread.sleep(2000);

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
                                                .asText());

                // ================================
                // STEP 6: AC9 - Validate Website
                // ================================

                String ac9LogMessage = testData.get("findSupport").get("logMessages").get("ac9Validation").asText();
                ReportStep.info(ac9LogMessage);

                supportPage.clickOnWebsite();

                // Thread.sleep(8000);

                ReportStep.infoWithScreenshot(
                                "Website clicked - Sukoon website should open in external browser",
                                "Website Action");

                // Navigate back to Find Support screen

                Assert.assertTrue(
                                supportPage.isWebsiteWebViewScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
                                                .asText());
                supportPage.navigateBack();

                // ================================
                // STEP 7: AC10 - Validate Browse FAQs
                // ================================

                String ac10LogMessage = testData.get("findSupport").get("logMessages").get("ac10Validation").asText();
                ReportStep.info(ac10LogMessage);
                supportPage.scrollToText("Browse FAQs");
                

                supportPage.clickBrowseFaqs();
                // Thread.sleep(8000);

                Assert.assertTrue(
                                supportPage.webViewScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("faqWebViewOpened").asText());

                ReportStep.infoWithScreenshot(
                                "Browse FAQs clicked - FAQ WebView screen displayed",
                                "Browse FAQs Action");

                // Navigate back to Find Support screen
                supportPage.navigateBack();
                supportPage.scrollUpToText("GET IN TOUCH");

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
                                                .asText());

                ReportStep.infoWithScreenshot(
                                "All contact option actions validated successfully",
                                "Contact Options Validation Complete");
        }
}
