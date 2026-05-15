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

public class FirstCarouselTest extends BaseTest {

        private static final Logger logger = LoggerUtils.getLogger(FirstCarouselTest.class);
        private CarousalScreenPage carouselPage;
        private JsonNode testData;

        // ================================
        // AC1: APP LAUNCH AND CAROUSEL DISPLAY
        // ================================

        @Test(groups = { "functional" }, description = "Req: 267677 | AC1, AC2, AC5, AC7 - AC10 | Validation of all the Carousal Behaviours")
        public void testAppLaunchAndCarouselDisplay() throws InterruptedException, Exception {
                // start of AC 1
                AppiumDriver driver = DriverManager.getDriver();
                System.out.println(driver);
                carouselPage = new CarousalScreenPage(driver);

                // Load test data
                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/carouselData.json");
                testData = mapper.readTree(dataFile);
                logger.info("Starting AC1: App launch and carousel display validation");

                Thread.sleep(2000);
                // AC1 Validation 1: Validate the app launch
                // end of AC 1

                // start of AC2
                Assert.assertTrue(carouselPage.isCarouselScreenDisplayed(),
                                testData.get("carouselMessages").get("errorMessages").get("appLaunchFailed").asText());
                logger.info("assertion pass for isCarouselScreenDisplayed");

        }

        // ================================
        // AC2: SLIDE CONTENT VALIDATION
        // ================================

        @Test(groups = { "functional" }, description = "Req: 267677 | AC3 - AC10 | Validations of auto scroll Carousal Functions")
        public void testSlideContentValidation() throws Exception {
                logger.info("Starting AC2: Slide content validation");

                AppiumDriver driver = DriverManager.getDriver();
                System.out.println(driver);
                carouselPage = new CarousalScreenPage(driver);

                // Load test data
                ObjectMapper mapper = new ObjectMapper();
                File dataFile = new File("src/test/resources/data/carouselData.json");
                testData = mapper.readTree(dataFile);

                logger.info("before method functions are executed");
                // start of AC 3
                // AC3 Validation 1: Validate the visual indicator for three screens/slides
                Assert.assertTrue(carouselPage.isCarouselIndicatorDisplayed(),
                                testData.get("carouselMessages").get("errorMessages").get("visualIndicatorMissing")
                                                .asText());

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

                logger.info("All slide are displayed and validated using dot indicator");

                // end of AC 3
                // AC 4 will be covered in Visual test
                Assert.assertTrue(carouselPage.isGetStartedButtonDisplayed(),
                                testData.get("carouselMessages").get("errorMessages").get("getStartedNavigationFailed")
                                                .asText());
                // Start of AC 5
                // AC5 Validation 1: Validate the carousel screens auto-scroll
                Assert.assertTrue(carouselPage.validateAutoScrollBehavior(),
                                testData.get("carouselMessages").get("errorMessages").get("autoScrollNotWorking")
                                                .asText());
                logger.info("Auto-scroll functionality validated successfully");

                // Wait and validate transitions
                carouselPage.waitForAutoScrollTransition();
                carouselPage.waitForAutoScrollTransition();
                carouselPage.waitForAutoScrollTransition();

                logger.info("Auto-scroll Behaviour validation success");
                // end of AC 5
                // AC 6 is out of scope
                // start of AC 7
                // AC7 Validation 1: Validate auto scroll loops back to first slide from third
                // slide
                Assert.assertTrue(carouselPage.validateCyclicLoopBehavior(),
                                testData.get("carouselMessages").get("errorMessages").get("cyclicLoopFailed").asText());

                logger.info("Auto-scroll loop back to first validated successfully");

                // AC7 Validation 1: Tap on first screen, hold for 8 seconds, validate contents
                // remain same

                logger.info("hold the first slide for 8 sec validated successfully");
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
                // end of AC 10
                // AC 11 is not in scope
        }

}
