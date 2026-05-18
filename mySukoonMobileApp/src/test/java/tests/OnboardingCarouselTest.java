package tests;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.CarousalScreenPage;
import framework.reports.ReportStep;
import framework.utils.LoggerUtils;
import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.File;

public class OnboardingCarouselTest extends BaseTest {

        private static final Logger logger = LoggerUtils.getLogger(OnboardingCarouselTest.class);
        private CarousalScreenPage carouselPage;
        private JsonNode testData;

        // ================================
        // AC1: APP LAUNCH AND CAROUSEL DISPLAY
        // ================================

        @Test(groups = { "functional001" }, description = "Req: 267677 | AC1, AC2 | Validation of all the Carousal Behaviours")
        public void testAppLaunchAndCarouselDisplay() throws InterruptedException, Exception {
                // start of AC 1
                AppiumDriver driver = DriverManager.getDriver();
                System.out.println(driver);
                carouselPage = new CarousalScreenPage(driver);

                // Load test data
                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/carouselData.json");
                testData = mapper.readTree(dataFile);

                ReportStep.infoWithScreenshot("Validation AC1 is success: App launch and carousel displayed","carousel screen");

                // start of AC2
                Assert.assertTrue(carouselPage.isCarouselScreenDisplayed(),
                                testData.get("carouselMessages").get("errorMessages").get("appLaunchFailed").asText());
                // ReportStep.infoWithScreenshot("Carouel Page Displayed", "Carouselpage");
                ReportStep.infoWithScreenshot("Validation of AC2 is success: carousel screen is displayed", "carousel");
                ;

        }

        // ================================
        // AC2: SLIDE CONTENT VALIDATION
        // ================================

        @Test(groups = { "functional001" }, description = "Req: 267677 | AC3 - AC10 | Validations of auto scroll Carousal Functions")
        public void testSlideContentValidation() throws Exception {

                AppiumDriver driver = DriverManager.getDriver();
                System.out.println(driver);
                carouselPage = new CarousalScreenPage(driver);

                // Load test data
                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/carouselData.json");
                testData = mapper.readTree(dataFile);

                // Validate indicator for each slide position
                Assert.assertTrue(carouselPage.validateVisualIndicatorForSlide(0),
                                testData.get("carouselMessages").get("errorMessages")
                                                .get("firstVisualIndicatorNotDisplayed").asText());
                Assert.assertTrue(carouselPage.validateVisualIndicatorForSlide(1),
                                testData.get("carouselMessages").get("errorMessages")
                                                .get("secondVisualIndicatorNotDisplayed").asText());
                Assert.assertTrue(carouselPage.validateVisualIndicatorForSlide(2),
                                testData.get("carouselMessages").get("errorMessages")
                                                .get("thirdVisualIndicatorNotDisplayed").asText());
                ReportStep.info("Validatio of AC3 is success :  The visual indicator dots for three screens/slides displayed");

                // end of AC 3
                // AC 4 will be covered in Visual test
                // Auto Scroll functionality
                Assert.assertTrue(carouselPage.isGetStartedButtonDisplayed(),
                                testData.get("carouselMessages").get("errorMessages").get("getStartedNavigationFailed")
                                                .asText());
                // Start of AC 5

                Assert.assertTrue(carouselPage.validateAutoScrollBehavior(),
                                testData.get("carouselMessages").get("errorMessages").get("autoScrollNotWorking")
                                                .asText());

                // Wait and validate transitions
                carouselPage.waitForAutoScrollTransition();
                carouselPage.waitForAutoScrollTransition();
                carouselPage.waitForAutoScrollTransition();

                ReportStep.info("Validation of AC5 is success : Carousel screens are validated");
                // end of AC 5
                // AC 6 is out of scope
                // start of AC 7
                // slide
                Assert.assertTrue(carouselPage.validateCyclicLoopBehavior(),
                                testData.get("carouselMessages").get("errorMessages").get("cyclicLoopFailed").asText());

                // AC7 Validation 1: Tap on first screen, hold for 8 seconds, validate contents
                // remain same

                // logger.info("hold the first slide for 8 sec validated successfully");
                ReportStep.info("Validation of AC7 is success :  auto scroll loops back to first slide are validated ");
                // End of AC 7

                // Start of AC 8
                // Fix

                carouselPage.tapAndHoldReleaseFirstSlide(8);
                String expectedButtonText = testData.get("carouselContent").get("getStartedButtonText").asText();
                String actualButtonText = carouselPage.getGetStartedButtonText();
                Assert.assertEquals(actualButtonText, expectedButtonText,
                                testData.get("carouselMessages").get("errorMessages").get("getStartedMatchFailed")
                                                .asText());
                // end of AC 8
                ReportStep.info("Validation AC8 is success:Tap and hold functionality is validated");

                // AC 9 is missing - release the tap and hold and wait for slide auto scroll

                // start of AC 10

                carouselPage.waitForSlideTransition(); // Wait for navigation
                carouselPage.clickGetStartedButton();
                Assert.assertTrue(carouselPage.isHomePageDisplayed(),
                                testData.get("carouselMessages").get("errorMessages").get("homePageNotDisplayed")
                                                .asText());

                String expectedCustomerButtonText = testData.get("carouselContent").get("homePageCustomerButtonText")
                                .asText();
                String actualCustomerButtonText = carouselPage.getSukoonCustomerButtonText();
                Assert.assertEquals(actualCustomerButtonText, expectedCustomerButtonText,
                                testData.get("carouselMessages").get("errorMessages").get("customerButtonMismatch")
                                                .asText());
                ReportStep.info("Validation of AC10 is success :Auto slide transition validation completed");
                // end of AC 10

                // AC 11 is not in scope
        }

}
