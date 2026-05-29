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
        public String platform;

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

        @Test(groups = { "functional01",
                        "sprint2" }, description = "Req: 268993 | AC1: Validate Find Support screen components - title, working hours, contact options, FAQs card")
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

                // ================================
                // STEP 2: Tap Get Started
                // ================================
                Assert.assertTrue(
                                homePage.isGetStartedButtonDisplayed(),
                                "GET Started not displayed");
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
                // supportPage.scrollToText("Browse FAQs");
                // } else {
                // HashMap<String, Object> swipeObject = new HashMap<>();
                // swipeObject.put("direction", "up");
                // // driver.executeScript("mobile: swipe", swipeObject);
                // driver.executeScript("mobile: swipeGesture", swipeObject);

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

        @Test(groups = { "functional01",
                        "sprint2" }, description = "Req: 268993 | AC2: Validate loader display for dynamic content")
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
                                homePage.isGetStartedButtonDisplayed(),
                                "GET Started not displayed");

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

        @Test(groups = { "functional01",
                        "sprint2" }, description = "Req: 268993 | AC5: Validate contact option actions - Call UAE")
        public void validateCallUAEOptionActions() throws IOException, InterruptedException {

                AppiumDriver driver = DriverManager.getDriver();
                HomePage homePage = new HomePage(driver);
                supportPage = new FindSupportPage(driver);
                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);
                platform = driver.getCapabilities().getPlatformName().name();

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

                supportPage.clickCallUaeTollFree();
                if (platform == "ios") {
                        Assert.assertTrue(supportPage.isAlertDisplayed(), "popup not displayed");
                        Assert.assertTrue(supportPage.isCallButtonDisplayed(), "number not displayed");

                        supportPage.clickOnCall();
                        // Sleep for screenshot
                        Thread.sleep(2000);
                        String ac5LogMessage = testData.get("findSupport").get("logMessages").get("ac5Validation")
                                        .asText();
                        ReportStep.info(ac5LogMessage);

                        ReportStep.infoWithScreenshot(
                                        "Call UAE Toll Free clicked - Note: Dialer validation limited by platform restrictions",
                                        "Call UAE Action");
                } else {
                        // issue with Android

                        // Assert.assertTrue(supportPage.isCallButtonDisplayed(), "number not
                        // displayed");
                        ReportStep.infoWithScreenshot(
                                        "Call UAE Toll Free clicked - Note: Dialer validation limited by platform restrictions",
                                        "Call UAE Action");
                        String ac5LogMessage = testData.get("findSupport").get("logMessages").get("ac5Validation")
                                        .asText();
                        ReportStep.info(ac5LogMessage);
                }

        }

        // ================================
        // STEP 3: AC6 - Validate Call Outside UAE Toll Free
        // ================================

        @Test(groups = { "functional01",
                        "sprint2" }, description = "Req: 268993 | AC6: Validate contact option actions - Call Outside UAE")
        public void validateCallOutsideUAEOptionActions() throws IOException, InterruptedException {
                AppiumDriver driver = DriverManager.getDriver();
                HomePage homePage = new HomePage(driver);
                supportPage = new FindSupportPage(driver);
                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);
                platform = driver.getCapabilities().getPlatformName().name();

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
                if (platform == "ios") {
                        Assert.assertTrue(supportPage.alertofCallOutSideUAEIsDisplayed(), "popup not displayed");

                        Assert.assertTrue(supportPage.callOutsideUAEButtonisDisplayed(), "number not displayed");
                        supportPage.clickOnCallOutSideUAE();
                        // Sleep added for screenshot
                        Thread.sleep(2000);
                        String ac6LogMessage = testData.get("findSupport").get("logMessages").get("ac5Validation")
                                        .asText();
                        ReportStep.info(ac6LogMessage);

                        ReportStep.infoWithScreenshot(
                                        "Call Outside UAE Toll Free clicked - Note: Dialer validation limited byplatform restrictions",
                                        "Call Outside UAE Action");
                } else {
                        String ac6LogMessage = testData.get("findSupport").get("logMessages").get("ac5Validation")
                                        .asText();
                        ReportStep.info(ac6LogMessage);
                        Thread.sleep(2000);
                        ReportStep.infoWithScreenshot(
                                        "Call Outside UAE Toll Free clicked - Note: Dialer validation limited by platform restrictions",
                                        "Call Outside UAE Action");
                }

        }

        @Test(groups = { "functional01",
                        "sprint2" }, description = "Req: 268993 | AC7:Validate contact option actions - Chat")
        public void validateChatandEmailActions() throws IOException, InterruptedException {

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

        }
        // new @test

        @Test(groups = { "functional01",
                        "sprint2" }, description = "Req: 268993 | AC7-AC8: Validate contact option actions - Email")
        public void validateEmailActions() throws IOException, InterruptedException {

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

                supportPage.clickEmail();

                // Navigate back to Find Support screen
                supportPage.navigateBack();
                

                Assert.assertTrue(
                                supportPage.isGetInTouchScreenDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
                                                .asText());

        }

        @Test(groups = { "functional010",
                        "sprint2" }, description = "Req: 268993 | AC9-AC10: Validate contact option actions - Website, Browse FAQs")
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

                String ac9LogMessage = testData.get("findSupport").get("logMessages").get("ac9Validation").asText();
                ReportStep.info(ac9LogMessage);

                String platform = driver.getCapabilities().getPlatformName().name();

                if (platform == "android") {
                        supportPage.scrollToText("Browse FAQs");

                }

                // Browse FAQ Test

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

                Assert.assertTrue(
                                supportPage.isBuyOnlineDisplayed(),
                                testData.get("findSupport").get("validationMessages").get("backNavigationSuccessful")
                                                .asText());

                ReportStep.infoWithScreenshot(
                                "All contact option actions validated successfully",
                                "Contact Options Validation Complete");
        }

}
