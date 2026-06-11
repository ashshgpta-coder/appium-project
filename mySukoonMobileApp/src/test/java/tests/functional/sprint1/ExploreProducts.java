package tests.functional.sprint1;

import java.io.File;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import framework.driver.DriverManager;
import framework.pages.HomePage;
import framework.pages.ProductExplorePage;
import framework.reports.ReportStep;
import io.appium.java_client.AppiumDriver;

public class ExploreProducts {

    private JsonNode testData;
    
     @Test(groups = { "functional", "sprint1", "demorun"  }, description = "Req: 267225 | AC1 - AC3, AC 5 & AC6 | Validation of Explore Our Products Screen (All 6 product cards and their navigation)")
        public void testNonCustomerFlowValidation() throws Exception {

                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/sukoon-content.json");
                testData = mapper.readTree(dataFile);

                AppiumDriver driver = DriverManager.getDriver();
                HomePage homePage = new HomePage(driver);
                ProductExplorePage insurancePage = new ProductExplorePage(driver);

                if (homePage.isCarouselDisplayed()) {
                        homePage.clickGetStarted();

                } else {
                        ReportStep.info("Carousel screen not displayed. App landed directly on Welcome Screen.");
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

                List<String> expectedTiles =insurancePage.getExpectedTiles(testData);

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

                Map<String, String> products =insurancePage.getProductValidationData();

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
