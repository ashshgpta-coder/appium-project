package tests;

import framework.pages.WelcomePage;
import org.testng.annotations.Test;
import framework.base.BaseVisualTest;
import framework.model.BaselineType;

public class Carousal extends BaseVisualTest {

        @Test(groups = { "visualdebug" }, description = "Onboarding Screen Carousal One")

        public void carousalOne() throws Exception {

                // Normal flow

                WelcomePage welcomePage = new WelcomePage(
                                getDriver());

                welcomePage.staticWait(3);

                // Standard visual validation
                // assertVisualMatch(
                // true,
                // "Design team approved",
                // "carousalOneAndroid", "carousalOneIos");
                assertVisualMatch("onboardingCarousal1Android", "onboardingCarousal1Ios");
                //assertVisualMatch(BaselineType.REAL,"onboardingCarousal1Android", "onboardingCarousal1Ios");
        }

        @Test(groups = { "visualdebug" }, description = "Onboarding Screen Carousal Two")
        public void carousalTwo() throws Exception {

                // Normal flow

                WelcomePage welcomePage = new WelcomePage(
                                getDriver());

                welcomePage.staticWait(7);

                // Standard visual validation

                assertVisualMatch(
                                "onboardingCarousal2Android", "onboardingCarousal2Ios");

        }

        @Test(groups = { "visualdebug" }, description = "Onboarding Screen Carousal Three")
        public void carousalThree() throws Exception {

                // Normal flow

                WelcomePage welcomePage = new WelcomePage(
                                getDriver());

                welcomePage.staticWait(13);

                // Standard visual validation

                assertVisualMatch(
                                "onboardingCarousal3Android", "onboardingCarousal3Ios");

                // Future examples

                /*
                 * assertVisualMatch(
                 * "carousalOneAndroid",
                 * "carousalOneIos"
                 * );
                 */

                /*
                 * assertVisualMatch(
                 * true,
                 * "Design team approved",
                 * "carousalOneAndroid"
                 * );
                 */

                /*
                 * assertVisualMatch(
                 * 12.0,
                 * true,
                 * "Approved responsive variance",
                 * "carousalOneAndroid"
                 * );
                 */
        }
}

/*
 * public void carousalOneAndroid() throws Exception {
 * 
 * // --------------------------------
 * // NORMAL FLOW
 * // --------------------------------
 * 
 * WelcomePage welcomePage =
 * new WelcomePage(
 * getDriver()
 * );
 * 
 * welcomePage.staticWait(3);
 * 
 * // --------------------------------
 * // VISUAL VALIDATION
 * // --------------------------------
 * 
 * 
 * VisualService visualService = new VisualService();
 * 
 * VisualResult result = visualService.compareFullScreen(
 * DriverManager.getDriver(),
 * "carousalOneAndroid_Mobile");
 * 
 * double mismatch = result.getMismatchPercentage();
 * 
 * // --------------------------------
 * // ALWAYS ATTACH
 * // --------------------------------
 * 
 * ExtentAttachmentUtil.attachImage(
 * ExtentTestManager.getTest(),
 * result.getBaselinePath(),
 * "Original Baseline");
 * 
 * ExtentAttachmentUtil.attachImage(
 * ExtentTestManager.getTest(),
 * result.getActualPath(),
 * "Actual Screenshot");
 * 
 * ExtentAttachmentUtil.attachImage(
 * ExtentTestManager.getTest(),
 * result.getDiffPath(),
 * "Diff Screenshot");
 * 
 * // --------------------------------
 * // DEBUG ATTACHMENTS
 * // ONLY IF > 2.5%
 * // --------------------------------
 * 
 * if (mismatch > 2.5) {
 * 
 * ExtentAttachmentUtil.attachImage(
 * ExtentTestManager.getTest(),
 * result.getCroppedPath(),
 * "Cropped Actual");
 * 
 * ExtentAttachmentUtil.attachImage(
 * ExtentTestManager.getTest(),
 * result.getNormalizedPath(),
 * "Resized Baseline");
 * }
 * 
 * ExtentTestManager.getTest().info(
 * "Mismatch Percentage: "
 * + mismatch
 * + "%");
 * 
 * // --------------------------------
 * // PASS / REVIEW / FAIL
 * // --------------------------------
 * 
 * if (mismatch <= 2.5) {
 * 
 * ExtentTestManager.getTest().pass(
 * "PASS : Visual match is within acceptable range");
 * 
 * } else if (mismatch <= 7.5) {
 * 
 * ExtentTestManager.getTest().warning(
 * "REVIEW : Visual mismatch requires manual review");
 * 
 * } else {
 * 
 * ExtentTestManager.getTest().fail(
 * "FAIL : Visual mismatch exceeded threshold");
 * 
 * Assert.fail(
 * "Visual mismatch too high: "
 * + mismatch
 * + "%");
 * }
 * }
 * }
 */
