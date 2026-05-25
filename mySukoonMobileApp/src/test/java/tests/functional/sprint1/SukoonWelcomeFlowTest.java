package tests.functional.sprint1;

import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.reports.ReportStep;
import framework.pages.HomePage;
import framework.pages.InsurancePage;
import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class SukoonWelcomeFlowTest extends BaseTest {

        private JsonNode testData;

        @Test(groups = { "functional", "sprint1" }, description = "Req: 267679 | AC2,AC3,AC5-AC7 | Validation of Welcome Screen Elements")
        public void testWelcomeFlowValidation() throws Exception {

                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);

                AppiumDriver driver = DriverManager.getDriver();
                InsurancePage insurancePage = new InsurancePage(driver);
                HomePage homePage = new HomePage(driver);

                // Below getWelcomeTitle function commented due to IOS Locatos issue
                // Assert.assertEquals(homePage.getLandingScreenTitle(),
                // testData.get("carouselContent").get("firstCarouselTitle").asText(),
                // testData.get("validation").get("messages").get("homeScreenDisplayed").asText());

                // Start of AC1
                if (homePage.isCarouselDisplayed()) {

                        Assert.assertTrue(homePage.isLandingScreenDisplayed(),
                                        testData.get("validation").get("messages")
                                                        .get("welcomeScreenDisplayed").asText());

                        Assert.assertTrue(homePage.isSukoonLogoDisplayed(),
                                        testData.get("validation").get("messages")
                                                        .get("sukoonLogoVisible").asText());

                        Assert.assertTrue(homePage.isGetStartedButtonDisplayed(),
                                        testData.get("validation").get("messages")
                                                        .get("getStartedButtonVisible").asText());

                        homePage.clickGetStarted();

                } else {

                        System.out.println(
                                        "Carousel screen not displayed. App landed directly on Welcome Screen.");
                }
                // End of AC 1

                Assert.assertTrue(homePage
                                .isMotorQuoteButtonDisplayed(),
                                testData.get("validation").get("messages").get("motorQuoteButtonVisible").asText());

                Assert.assertEquals(homePage.getMotorQuoteButtonText(),
                                testData.get("home").get("motorQuoteButton").asText(),
                                testData.get("validation").get("messages").get("motorQuoteButtontext").asText());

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

                ReportStep.infoWithScreenshot(
                                "Validation of AC2 is success : I'M A SUKOON CUSTOMER and I'M NOT YET A CUSTOMER buttons are Displayed",
                                "Screenshot of HomeScreen");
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

                ReportStep.info("Validation of AC3 is success : All the four Quicks are Displayed and Validated");
                // End of AC 3

                // AC 4 will be covered in Visual Test

                // Start of AC 5
                Assert.assertTrue(homePage.isSukoonLogoWelcomeDisplayed(),
                                testData.get("validation").get("messages").get("sukoonLogoVisible").asText());

                Assert.assertTrue(homePage.isAnimatedImageDisplayed(),
                                testData.get("validation").get("messages").get("brandedIllustration").asText());

                ReportStep.info("Validation of AC5 is success : Sukoon Logo and Illustrated Images are Displayed");

                // Validate AC6
                homePage.clickSukoonCustomer();
                homePage.waitForWelcomeScreenToLoad();
                ReportStep.infoWithScreenshot("Validation of AC6 is success : Clicked on I'M A SUKOON CUSTOMER Button",
                                "Screenshot of Welcome Screen");
                homePage.clickBackButton();
                homePage.waitForiamSukoonCustomerScreenToLoad();

                // Validate AC7
                homePage.clickNotCustomer();
                homePage.waitForExploreProductScreenToLoad();
                Assert.assertTrue(insurancePage.isScreenTitleDisplayed(),
                                testData.get("validation").get("messages").get("insuranceScreenDisplayed").asText());

                ReportStep.infoWithScreenshot("Validation of AC7 is success : Clicked on I'M NOT YET A CUSTOMER Button",
                                "Screenshot of Product Explore Screen");

                homePage.clickBackButton();
                homePage.waitForiamSukoonCustomerScreenToLoad();
        }

        @Test(groups = { "functional", "sprint1" }, description = "Req: 267225 | AC1 - AC3, AC 5 & AC6 | Validation of Explore Our Products Screen")
        public void testNonCustomerFlowValidation() throws Exception {

                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);

                AppiumDriver driver = DriverManager.getDriver();
                HomePage homePage = new HomePage(driver);
                InsurancePage insurancePage = new InsurancePage(driver);

                if (homePage.isCarouselDisplayed()) {
                        homePage.clickGetStarted();

                } else {
                        System.out.println("Carousel screen not displayed. App landed directly on Welcome Screen.");
                }

                // Start of AC 1
                homePage.clickNotCustomer();
                homePage.waitForExploreProductScreenToLoad();

                Assert.assertTrue(insurancePage.isScreenTitleDisplayed(),
                                testData.get("validation").get("messages").get("insuranceScreenDisplayed").asText());

                Assert.assertEquals(insurancePage.getScreenTitleText(),
                                testData.get("insurance").get("mainTitle").asText(),
                                testData.get("validation").get("messages").get("insuranceScreenTitleText").asText());

                ReportStep.infoWithScreenshot("Validation of AC1 is success : Product Screen Title Displayed",
                                "Screenshot for AC1");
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

                ReportStep.info("Validation of AC2 is success : All the six product cards are Displayed");

                // Below areAllArrowCTAsDisplayed function commented due to IOS Locatos issue

                // Assert.assertTrue(insurancePage.areAllArrowCTAsDisplayed(),
                // testData.get("validation").get("messages").get("ArrowCTADisplayed").asText());

                // ReportStep.info("Arrow CTA is available in all Product cards");

                // Start of AC 3
                Assert.assertTrue(insurancePage.isTwoColumnGridLayoutDisplayed(),
                                testData.get("validation").get("messages").get("toColoumnGridProducts").asText());

                ReportStep.info("Validation of AC3 : All the Product Cards are aranged in Two coloumn grid");
                // End of AC 3

                // AC 4 - not in current sprint scope

                // Start of AC 6
                Assert.assertTrue(insurancePage.validatePromotionalOffers(),
                                testData.get("validation").get("messages").get("validatePromotionalOffers").asText());

                ReportStep.info("Validation of AC6 : Promotional Offers are verfied in all Product cards");

                // end of AC 6
                // AC 7 is missing in the story
                // AC 8 will be covered in Visual test

                String platform = driver.getCapabilities()
                                .getPlatformName()
                                .toString();

                Map<String, String> products =

                                platform.equalsIgnoreCase("android")

                                                ? Map.of(
                                                                "Motor", "car-insurance",
                                                                "Travel", "travel-insurance",
                                                                "Health", "sukoon-purple",
                                                                "Home", "home-insurance",
                                                                "Life", "life-insurance",
                                                                "Personal Accident", "personal-accident")

                                                : Map.of(
                                                                "Motor", "car insurance",
                                                                "Travel", "travel insurance",
                                                                // "Health", "tailor-made",
                                                                "Health", "purple",
                                                                "Home", "home insurance",
                                                                "Life", "life insurance",
                                                                "Personal Accident", "personal accident");

                products.forEach((productName, expectedKeyword) -> {

                        boolean isOpened = insurancePage.clickProductAndValidateWebView(
                                        productName,expectedKeyword);

                        Assert.assertTrue(isOpened,productName + " webpage validation failed");

                        ReportStep.infoWithScreenshot("Validated that "+ productName+ " product card opened successfully in mobile browser",
                        "Screenshot of "+ productName+ " browser view");

                        insurancePage.navigateBackFromWebView();
                });

        }
}