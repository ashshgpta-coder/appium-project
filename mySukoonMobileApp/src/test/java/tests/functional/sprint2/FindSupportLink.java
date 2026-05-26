package tests.functional.sprint2;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.HomePage;
import framework.pages.FindSupportPage;
import framework.reports.ReportStep;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;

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

        @Test(groups = { "functional", "sprint2" }, description = "Req: 268993 | AC1: Validate Find Support screen components - title, working hours, contact options, FAQs card")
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

                // ================================
                // STEP 4: AC1 - Validate Screen Title
                // ================================

                String ac1LogMessage = testData.get("findSupport").get("logMessages").get("ac1Validation").asText();
                ReportStep.info(ac1LogMessage);

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("screenTitleDisplayed")
                                                .asText());

                // ================================
                // STEP 5: AC1 - Validate Working Hours
                // ================================

                Assert.assertTrue(
                                supportPage.isWorkingHoursDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("workingHoursDisplayed")
                                                .asText());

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

                // ================================
                // STEP 7: AC1 - Validate Browse FAQs Card
                // ================================
                // WebElement faq=driver.findElement(supportPage.browseFaqsButtonAndroid);
                // supportPage.scrollToElement(driver, faq);
                // Thread.sleep(2000);

                // String platform = driver.getCapabilities().getPlatformName().name();
                // if (platform == "android") {
                //         supportPage.scrollToText("Browse FAQs");
                // } else {
                //         HashMap<String, Object> swipeObject = new HashMap<>();
                //         swipeObject.put("direction", "up");
                //         // driver.executeScript("mobile: swipe", swipeObject);
                //         driver.executeScript("mobile: swipeGesture", swipeObject);

                // }

                String platform = driver.getCapabilities().getPlatformName().name();

                if (platform.equalsIgnoreCase("android")) {

                        supportPage.scrollToText("Browse FAQs");

                }

                Assert.assertTrue(
                                supportPage.isBrowseFaqsCardDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("browseFaqsCardDisplayed")
                                                .asText());

                Assert.assertTrue(
                                supportPage.isBrowseFaqsDescriptionDisplayed(),
                                testData.get("findSupport").get("validationMessages")
                                                .get("browseFaqsDescriptionDisplayed").asText());

        }

        @Test(groups = { "functional", "sprint2" }, description = "Req: 268993 | AC2: Validate loader display for dynamic content")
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

                // ================================
                // STEP 4: Verify Content Loaded
                // ================================

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("screenTitleDisplayed")
                                                .asText());

        }

        @Test(groups = { "functional90" }, description = "Req: 268993 | AC5: Validate contact option actions - Call UAE")
        public void validateCallUAEOptionActions() throws IOException, InterruptedException {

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
                                homePage.isGetStartedButtonDisplayed(),
                                "GET Started not displayed");

                homePage.clickGetStarted();
                homePage.waitForiamSukoonCustomerScreenToLoad();
                supportPage.clickFindSupport();

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("screenTitleDisplayed")
                                                .asText());

                // ================================
                // STEP 2: AC5 - Validate Call UAE Toll Free
                // ================================

                String ac5LogMessage = testData.get("findSupport").get("logMessages").get("ac5Validation").asText();
                ReportStep.info(ac5LogMessage);

                supportPage.clickCallUaeTollFree();
                Thread.sleep(2000);

                WebElement alert = driver.findElement(AppiumBy.className("XCUIElementTypeAlert"));
                Assert.assertTrue(alert.isDisplayed(), "popup not displayed");

                // Assert Call button
                WebElement callButton = driver.findElement(AppiumBy.accessibilityId("Call 80078 5666"));
                Assert.assertTrue(callButton.isDisplayed(), "number not displayed");

                supportPage.clickOnCall();
                Thread.sleep(2000);

                ReportStep.infoWithScreenshot(
                                "Call UAE Toll Free clicked - Note: Dialer validation limited by platform restrictions",
                                "Call UAE Action");

                // // Navigate back to Find Support screen
                

        }

        // ================================
        // STEP 3: AC6 - Validate Call Outside UAE Toll Free
        // ================================

        @Test(groups = { "functional91" }, description = "Req: 268993 | AC6: Validate contact option actions - Call Outside UAE")
        public void validateCallOutsideUAEOptionActions() throws IOException, InterruptedException {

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
                                homePage.isGetStartedButtonDisplayed(),
                                "GET Started not displayed");
                homePage.clickGetStarted();
                homePage.waitForiamSukoonCustomerScreenToLoad();
                supportPage.clickFindSupport();

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("screenTitleDisplayed")
                                                .asText());

                supportPage.isCallOutsideUaeTollFreeDisplayed();
                supportPage.clickCallOutsideUaeTollFree();
                Thread.sleep(2000);
                
                WebElement alertofCallOutSideUAE = driver.findElement(AppiumBy.className("XCUIElementTypeAlert"));
                Assert.assertTrue(alertofCallOutSideUAE.isDisplayed(), "popup not displayed");

                // Assert Call button
                WebElement callOutsideUAEButton = driver.findElement(AppiumBy.accessibilityId("Call +971 4 230 2599"));
                Assert.assertTrue(callOutsideUAEButton.isDisplayed(), "number not displayed");
                supportPage.clickOnCallOutSideUAE();
                Thread.sleep(2000);

                ReportStep.infoWithScreenshot(
                                "Call Outside UAE Toll Free clicked - Note: Dialer validation limited by platform restrictions",
                                "Call Outside UAE Action");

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

                // String ac7LogMessage =
                // testData.get("findSupport").get("logMessages").get("ac7Validation").asText();
                // ReportStep.infoWithScreenshot(ac7LogMessage, "ac7");

                // supportPage.clickChatWithUs();

                // // Navigate back to Find Support screen
                // // supportPage.navigateBack();
                // // Thread.sleep(2000);

                // Assert.assertTrue(
                // supportPage.isGetInTouchScreenDisplayed(),
                // testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
                // .asText());

                // }

                // ================================
                // STEP 5: AC8 - Validate Email
                // ================================

        }

        @Test(groups = { "functionalFS" }, description = "Req: 268993 | AC7-AC10: Validate contact option actions - Email, Website, Browse FAQs")
        public void validateWebOptionActions() throws IOException, InterruptedException {

                AppiumDriver driver = DriverManager.getDriver();
                HomePage homePage = new HomePage(driver);
                supportPage = new FindSupportPage(driver);
                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);

                 Assert.assertTrue(
                                homePage.isGetStartedButtonDisplayed(),
                                "GET Started not displayed");
                homePage.clickGetStarted();
                homePage.waitForiamSukoonCustomerScreenToLoad();
                supportPage.clickFindSupport();

                 Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("screenTitleDisplayed")
                                                .asText());




                supportPage.clickChatWithUs();

                // // Navigate back to Find Support screen
                 supportPage.navigateBack();

                String ac8LogMessage = testData.get("findSupport").get("logMessages").get("ac8Validation").asText();
                ReportStep.info(ac8LogMessage);

                supportPage.clickEmail();

                // Navigate back to Find Support screen
                supportPage.navigateBack();
                Thread.sleep(2000);

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
                                                .asText());

                // Browse FAQ:

                String ac9LogMessage = testData.get("findSupport").get("logMessages").get("ac9Validation").asText();
                ReportStep.info(ac9LogMessage);

                String platform = driver.getCapabilities().getPlatformName().name();

                if (platform == "android") {
                        supportPage.scrollToText("Browse FAQs");

                }

                supportPage.clickBrowseFaqs();

                Assert.assertTrue(
                                supportPage.webViewScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("faqWebViewOpened").asText());

                // Navigate back to Find Support screen
                Thread.sleep(2000);
                supportPage.clickBackButton();
                if (platform == "android") {
                        supportPage.scrollUpToText("GET IN TOUCH");
                } else {
                        HashMap<String, Object> swipeObject = new HashMap<>();
                        swipeObject.put("direction", "down");
                        driver.executeScript("mobile: swipe", swipeObject);

                }

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
                                                .asText());

                // ================================
                // STEP 6: AC9 - Validate Website
                // ================================

                supportPage.clickOnWebsite();
                // page>XML
                // screenshhot ,xml ,slignshot and assert the webview

                Thread.sleep(3000);

                // Navigate back to Find Support screen

                Assert.assertTrue(
                                supportPage.isBuyOnlineDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
                                                .asText());
                // Thread.sleep(3000);
                // supportPage.navigateBack();

                ReportStep.infoWithScreenshot(
                                "All contact option actions validated successfully",
                                "Contact Options Validation Complete");
        }

        // ================================
        // STEP 7: AC10 - Validate Browse FAQs
        // ================================

        // String ac10LogMessage =
        // testData.get("findSupport").get("logMessages").get("ac10Validation").asText();
        // ReportStep.info(ac10LogMessage);

        // String platform = driver.getCapabilities().getPlatformName().name();

        // if (platform =="android") {
        // supportPage.scrollToText("Browse FAQs");
        // } else {
        // HashMap<String, Object> swipeObject = new HashMap<>();
        // swipeObject.put("direction", "up");
        // driver.executeScript("mobile: swipe", swipeObject);

        // }
        // Thread.sleep(2000);
        // supportPage.clickBrowseFaqs();

        // Assert.assertTrue(
        // supportPage.webViewScreenDisplayed(),
        // testData.get("findSupport").get("validationMessages").get("faqWebViewOpened").asText());

        // // Navigate back to Find Support screen
        // supportPage.navigateBack();
        // if (platform =="android") {
        // supportPage.scrollUpToText("GET IN TOUCH");
        // } else {
        // HashMap<String, Object> swipeObject = new HashMap<>();
        // swipeObject.put("direction", "down");
        // driver.executeScript("mobile: swipe", swipeObject);

        // }

        // Assert.assertTrue(
        // supportPage.isGetInTouchScreenDisplayed(),
        // testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
        // .asText());

        // ReportStep.infoWithScreenshot(
        // "All contact option actions validated successfully",
        // "Contact Options Validation Complete");
        // }
}
