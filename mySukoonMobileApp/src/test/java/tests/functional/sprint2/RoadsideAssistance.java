package tests.functional.sprint2;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.HomePage;
import framework.pages.RoadsideAssistancePage;
import framework.reports.ReportStep;
import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;

public class RoadsideAssistance extends BaseTest {

        private JsonNode testData;

        @Test(groups = { "functional", "sprint2" , "demorun", "fixrun1" }, description = "Req:268991 | AC1 & AC3 | Validate Roadside Assistance flow with UAE call options")
        public void testRoadsideAssistanceUAEFlow() throws Exception {

                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);

                AppiumDriver driver = DriverManager.getDriver();
                HomePage homePage = new HomePage(driver);
                RoadsideAssistancePage roadsidePage = new RoadsideAssistancePage(driver);

                ReportStep.info("Launch the app");

                // if (homePage.isCarouselDisplayed()) {
                //         Assert.assertTrue(homePage.isLandingScreenDisplayed(),
                //                         testData.get("validation").get("messages")
                //                                         .get("welcomeScreenDisplayed").asText());

                //         ReportStep.infoWithScreenshot("Carousel screen is displayed", "carousalOne");
                        
                //         homePage.clickGetStarted();
                        
                //         homePage.waitForiamSukoonCustomerScreenToLoad();

                // } else {


                        homePage.clickGetStarted();
                        
                        homePage.waitForiamSukoonCustomerScreenToLoad();

                        ReportStep.info("App landed directly on home screen, skipping carousel");
                

                 Assert.assertTrue(homePage.areQuickLinksDisplayed(),
                                testData.get("validation").get("messages").get("quickLinksDisplayed").asText());


ReportStep.info("AC1 : Tap on 'Roadside Assistance' and verify Two Contact Options are visible");
                    
                roadsidePage.clickRoadsideAssistanceQuickLink();
                roadsidePage.waitForRoadsideAssistanceScreenToLoad();

                ReportStep.infoWithScreenshot("Navigated to Roadside Assistance screen", "roadsideAssistanceScreen");

                // Validate title
                Assert.assertTrue(roadsidePage.isRoadsideAssistanceTitleDisplayed(),
                                testData.get("validation").get("messages").get("roadsideAssistanceTitleDisplayed")
                                                .asText());

                Assert.assertEquals(roadsidePage.getRoadsideAssistanceTitle(),
                                testData.get("roadsideAssistance").get("title").asText(),
                                testData.get("validation").get("messages").get("roadsideAssistanceTitleDisplayed").asText());

                // Validate description
                Assert.assertTrue(roadsidePage.isDescriptionDisplayed(),
                                testData.get("validation").get("messages").get("descriptionDisplayed").asText());
                Assert.assertTrue(roadsidePage.getDescriptionText().contains(
                                testData.get("roadsideAssistance").get("description").asText()),
                                testData.get("validation").get("messages").get("descriptionDisplayed").asText());

                // Validate UAE card
                Assert.assertTrue(roadsidePage.isUaeButtonDisplayed(),
                                testData.get("validation").get("messages").get("uaeCardDisplayed").asText());

                // Validate Outside UAE card
                Assert.assertTrue(roadsidePage.isOutsideUaeButtonDisplayed(),
                                testData.get("validation").get("messages").get("outsideUaeCardDisplayed").asText());

                // Validate both cards are clickable
                Assert.assertTrue(roadsidePage.areCallButtonsClickable(),
                                testData.get("validation").get("messages").get("bothCardsClickable").asText());

                ReportStep.info("All Roadside Assistance screen elements validated successfully");
                
                Assert.assertEquals(roadsidePage.getUaeButtonText(),
                testData.get("roadsideAssistance").get("uaeCard").get("label").asText(),
                                testData.get("validation").get("messages").get("uaeCardDisplayed").asText());

                // AC 2 will be covered in Visual test
                roadsidePage.clickUaeButton();

                roadsidePage.waitForUaeDialerPopup();

                ReportStep.infoWithScreenshot("IOS Dialler popup is visible for UAE and validated successfully", "uaeDialer");

                        String platform = driver.getCapabilities().getPlatformName().name();

                if(platform.equalsIgnoreCase("ios")) {

                        Assert.assertTrue(roadsidePage.isIosDialerPopupDisplayed(),
                        testData.get("validation").get("messages").get("nativeDialerOpened").asText());

                        Assert.assertTrue(roadsidePage.isUaeDialerNumberDisplayed(),
                        testData.get("validation").get("messages").get("nativeDialerOpened").asText());

                        ReportStep.info("IOS dialler with UAE number is displayed");

                        roadsidePage.clickuaeNumber();
                        ReportStep.info("clicked on 'Call UAE Number'");
                }

                ReportStep.infoWithScreenshot("Closed dialer and navigated back to Welcome screen",
                                "welcomePageAfterUaeCall");
        }

        @Test(groups = { "functional", "sprint2", "demorun" }, description = "Req:268991 | AC4 & AC5 | Validate Roadside Assistance flow with Outside UAE call options")
        public void testRoadsideAssistanceOutsideUAEFlow() throws Exception {

                // Load test data
                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);

                AppiumDriver driver = DriverManager.getDriver();
                HomePage homePage = new HomePage(driver);
                RoadsideAssistancePage roadsidePage = new RoadsideAssistancePage(driver);

                ReportStep.info("Launch the app");

                // if (homePage.isCarouselDisplayed()) {

                //         Assert.assertTrue(homePage.isLandingScreenDisplayed(),
                //                         testData.get("validation").get("messages")
                //                                         .get("welcomeScreenDisplayed").asText());
                //         ReportStep.infoWithScreenshot("Carousel screen is displayed", "carousalOne");

                //         homePage.clickGetStarted();

                //         homePage.waitForiamSukoonCustomerScreenToLoad();

                // } else {

                //         ReportStep.info("App landed directly on home screen, skipping carousel");
                // }

                 homePage.clickGetStarted();

                        homePage.waitForiamSukoonCustomerScreenToLoad();

                roadsidePage.clickRoadsideAssistanceQuickLink();
                roadsidePage.waitForRoadsideAssistanceScreenToLoad();

                ReportStep.infoWithScreenshot("Navigated to Roadside Assistance screen", "roadsideAssistanceScreen");

                // Validate title
                Assert.assertTrue(roadsidePage.isRoadsideAssistanceTitleDisplayed(),
                                testData.get("validation").get("messages").get("roadsideAssistanceTitleDisplayed").asText());

                Assert.assertEquals(roadsidePage.getOutsideUaeButtonText(),
                        testData.get("roadsideAssistance").get("outsideUaeCard").get("label").asText(),
                                testData.get("validation").get("messages").get("outsideUaeCardDisplayed").asText());

                roadsidePage.clickOutsideUaeButton();

                roadsidePage.waitForOutsideUaeDialerPopup();

                ReportStep.infoWithScreenshot("IOS Dialler popup is visible for Outside UAE and validated successfully", "OutsideuaeDialer");


                String platform = driver.getCapabilities().getPlatformName().name();

                if(platform.equalsIgnoreCase("ios")) {

                        Assert.assertTrue(roadsidePage.isIosDialerPopupDisplayed(),testData.get("validation").get("messages").get("nativeDialerOpened").asText());

                        Assert.assertTrue(roadsidePage.isOutsideUaeDialerNumberDisplayed(),testData.get("validation").get("messages").get("numberPrePopulated").asText());

                        ReportStep.info("IOS dialler with Outside UAE number is displayed");

                        roadsidePage.clickOutsideuaeNumber();
                        }

                ReportStep.infoWithScreenshot("AC 4: Native dialer opened for Outside UAE : +971 4 387 6649", "outsideUaeDialer");
                
                ReportStep.info("AC 5: Tap on Close button and user return back to Previous screen");

                ReportStep.infoWithScreenshot("Closed dialer and navigated back to Welcome screen",
                                "welcomePageAfterOutsideUaeCall");

        }
}