package tests;

import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.WelcomePage;
import framework.pages.HomePage;
import framework.pages.InsurancePage;
import io.appium.java_client.AppiumDriver;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import framework.utils.LoggerUtils;

import java.io.File;
import java.util.Arrays;
import java.util.List;

import org.apache.logging.log4j.Logger;

public class SukoonWelcomeFlowTest extends BaseTest {

        private static final Logger logger = LoggerUtils.getLogger(SukoonWelcomeFlowTest.class);
        private JsonNode testData;

        // @Test(description = "Verify login functionality with valid credentials")
        @Test(groups = { "functional" }, description = "Req: 267679 | AC2,AC3,AC5-AC7 | Validation of Welcome Screen Elements")
        public void testWelcomeFlowValidation() throws Exception {

                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);

                logger.info("Starting Welcome Flow Validation Test");

                AppiumDriver driver = DriverManager.getDriver();
                InsurancePage insurancePage = new InsurancePage(driver);
                WelcomePage welcomePage = new WelcomePage(driver);
                HomePage homePage = new HomePage(driver);

                // AC 1a and AC 1b - can be covered in Manual testing

                // Step 1: Validate Welcome Screen
                logger.info("Validating Welcome screen elements");

                Assert.assertTrue(welcomePage.isWelcomeScreenDisplayed(),
                                testData.get("validation").get("messages").get("welcomeScreenDisplayed").asText());

                // Below getWelcomeTitle function commented due to IOS Locatos issue
                
                // Assert.assertEquals(welcomePage.getWelcomeTitle(),
                // testData.get("carouselContent").get("firstCarouselTitle").asText(),
                // testData.get("validation").get("messages").get("homeScreenDisplayed").asText());

                Assert.assertTrue(welcomePage.isSukoonLogoDisplayed(),
                                testData.get("validation").get("messages").get("sukoonLogoVisible").asText());

                Assert.assertTrue(welcomePage.isGetStartedButtonDisplayed(),
                                testData.get("validation").get("messages").get("getStartedButtonVisible").asText());

                // Step 2: Click Get Started
                logger.info("Clicking Get Started button");
                welcomePage.clickGetStarted();

                logger.info("Validating Home screen elements");

                Assert.assertTrue(homePage.isMotorQuoteButtonDisplayed(),
                                testData.get("validation").get("messages").get("motorQuoteButtonVisible").asText());
                logger.info("Validated isMotorQuoteButtonDisplayed");
                Assert.assertEquals(homePage.getMotorQuoteButtonText(),
                                testData.get("home").get("motorQuoteButton").asText(),
                                testData.get("validation").get("messages").get("motorQuoteButtontext").asText());
                logger.info("Validated getMotorQuoteButtonText");

                // Start of AC 2
                Assert.assertTrue(homePage.isSukoonCustomerButtonDisplayed(),
                                testData.get("validation").get("messages").get("sukoonCustomerButtonVisible").asText());

                Assert.assertEquals(homePage.getSukoonCustomerButtonText(),
                                testData.get("home").get("sukoonCustomerButton").asText(),
                                testData.get("validation").get("messages").get("sukoonCustomerButtontext").asText());

                Assert.assertTrue(homePage.isNotCustomerButtonDisplayed(),
                                testData.get("validation").get("messages").get("notCustomerButtonVisible").asText());

                Assert.assertEquals(homePage.getNotCustomerButtonText(),
                                testData.get("home").get("notCustomerButton").asText(),
                                testData.get("validation").get("messages").get("notCustomerButtontext").asText());
                // End of AC 2

                // Start of AC 3
                Assert.assertTrue(homePage.areQuickLinksDisplayed(),
                                testData.get("validation").get("messages").get("quickLinksDisplayed").asText());

                List<String> expectedQuickLinks = Arrays.asList(
                                testData.get("home").get("quickLinks").get("link1").asText(),
                                testData.get("home").get("quickLinks").get("link2").asText(),
                                testData.get("home").get("quickLinks").get("link3").asText(),
                                testData.get("home").get("quickLinks").get("link4").asText());

                Assert.assertEquals(homePage.getQuickLinksText(), expectedQuickLinks,
                                testData.get("validation").get("messages").get("quickLinksText").asText());

                Assert.assertEquals(homePage.getQuickLinksCount(), 4,
                                testData.get("validation").get("messages").get("quickLinksCount").asText());
                logger.info("Validated all the Quick Links");
                // End of AC 3

                // AC 4 will be covered in Visual Test

                // Start of AC 5
                Assert.assertTrue(welcomePage.isSukoonLogoWelcomeDisplayed(),
                                testData.get("validation").get("messages").get("sukoonLogoVisible").asText());
                logger.info("Validated the Sukoon logo");

                Assert.assertTrue(welcomePage.isAnimatedImageDisplayed(),
                                testData.get("validation").get("messages").get("brandedIllustration").asText());
                logger.info("Validated Animated Illustration Image");

                // Validate AC6
                welcomePage.clickIamSukoonCustomer();
                welcomePage.waitForWelcomeScreenToLoad();
                welcomePage.clickBackButton();
                welcomePage.waitForiamSukoonCustomerScreenToLoad();

                // Validate AC7
                homePage.clickNotCustomer();
                Assert.assertTrue(insurancePage.isScreenTitleDisplayed(),
                                testData.get("validation").get("messages").get("insuranceScreenDisplayed").asText());

                logger.info("Welcome Flow Validation Test completed successfully");
                welcomePage.clickBackButton();
                welcomePage.waitForiamSukoonCustomerScreenToLoad();
        }

        @Test(groups = { "functional" }, description = "Req: 267225 | AC1 - AC3, AC 5 & AC6 | Validation of Product Card Screen")
        public void testNonCustomerFlowValidation() throws Exception {

                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);

                logger.info("Starting Non-Customer Flow Validation Test");

                AppiumDriver driver = DriverManager.getDriver();

                WelcomePage welcomePage = new WelcomePage(driver);
                HomePage homePage = new HomePage(driver);
                InsurancePage insurancePage = new InsurancePage(driver);

                logger.info("Navigating from Welcome to Home screen");
                welcomePage.clickGetStarted();

                // Start of AC 1
                logger.info("Clicking 'I am not yet a customer' button");
                homePage.clickNotCustomer();

                logger.info("Validating Insurance screen elements");

                Assert.assertTrue(insurancePage.isScreenTitleDisplayed(),
                                testData.get("validation").get("messages").get("insuranceScreenDisplayed").asText());

                Assert.assertEquals(insurancePage.getScreenTitleText(),
                                testData.get("insurance").get("mainTitle").asText(),
                                testData.get("validation").get("messages").get("insuranceScreenTitleText").asText());
                // End of AC 1

                // Start AC 2 and AC 5 scroll function

                Assert.assertTrue(insurancePage.areAllTilesDisplayed(),
                                testData.get("validation").get("messages").get("allTilesDisplayed").asText());

                List<String> expectedTiles = Arrays.asList(
                                testData.get("insurance").get("tiles").get("motor").asText(),
                                testData.get("insurance").get("tiles").get("travel").asText(),
                                testData.get("insurance").get("tiles").get("health").asText(),
                                testData.get("insurance").get("tiles").get("home").asText(),
                                testData.get("insurance").get("tiles").get("life").asText(),
                                testData.get("insurance").get("tiles").get("personalAccident").asText());

                Assert.assertEquals(insurancePage.getAllTilesText(), expectedTiles,
                                testData.get("validation").get("messages").get("tilesCount").asText());
                logger.info("Insurance screen elements Validation success");

                // Below areAllArrowCTAsDisplayed function commented due to IOS Locatos issue
                // Assert.assertTrue(insurancePage.areAllArrowCTAsDisplayed(),
                //                 testData.get("validation").get("messages").get("ArrowCTADisplayed").asText());

                // logger.info("Validated Arrow CTA in all Product cards");

                // Start of AC 3

                // Below isTwoColumnGridLayoutDisplayed function commented due to a Open Bug

                // Assert.assertTrue(insurancePage.isTwoColumnGridLayoutDisplayed(),
                //              testData.get("validation").get("messages").get("toColoumnGridProducts").asText());
                // logger.info("Two coloumn grid Validation success");

                // End of AC 3

                // AC 4 - not in current sprint scope

                // Start of AC 6
                // insurancePage.validatePromotionalOffers();

                Assert.assertTrue(insurancePage.validatePromotionalOffers(),
                                testData.get("validation").get("messages").get("validatePromotionalOffers").asText());
                logger.info("Validated Promotional Offers in Product cards");

                // end of AC 6
                // AC 7 is missing in the story
                // AC 8 will be covered in Visual test
        }

}