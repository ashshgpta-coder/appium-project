package tests.visual;

import framework.pages.CarousalScreenPage;
import framework.pages.HomePage;
import framework.pages.RoadsideAssistancePage;
import framework.reports.ReportStep;
import framework.pages.FindSupportPage;

import org.testng.annotations.Test;

import com.aventstack.extentreports.model.Report;

import framework.base.BaseVisualTest;
import framework.model.BaselineType;

public class Sprint_1 extends BaseVisualTest {

        @Test(groups = { "visualsss" }, description = "Onboarding Screen Carousal One")

        public void carousalOne() throws Exception {

                // Normal flow
                CarousalScreenPage carousalScreenPage = new CarousalScreenPage(getDriver());
                carousalScreenPage.waitForSlideTransition();

                // Standard visual validation
                // assertVisualMatch(true,"Design team approved","carousalOneAndroid","carousalOneIos");

               // ReportStep.infoWithScreenshot("onboardingCarousal1", "onboardingCarousal1");

                //assertVisualMatch("onboardingCarousal1Android", "onboardingCarousal1Ios");
                assertVisualMatch(BaselineType.REAL,"onboardingCarousal1android","onboardingCarousal1Ios");
        }

        @Test(groups = { "visuals1" }, description = "Onboarding Screen Carousal Two")
        public void carousalTwo() throws Exception {

                // Normal flow
                CarousalScreenPage carousalScreenPage = new CarousalScreenPage(getDriver());
                carousalScreenPage.waitForAutoScrollTransition();
                // Standard visual validation
                ReportStep.infoWithScreenshot("onboardingCarousal2", "onboardingCarousal2");


                //assertVisualMatch("onboardingCarousal2Android", "onboardingCarousal2Ios");

        }

        @Test(groups = { "visuals1" }, description = "Onboarding Screen Carousal Three")
        public void carousalThree() throws Exception {

                // Normal flow
                CarousalScreenPage carousalScreenPage = new CarousalScreenPage(getDriver());
                carousalScreenPage.waitForAutoScrollTransition();
                carousalScreenPage.waitForAutoScrollTransition();
                // Standard visual validation
                
                ReportStep.infoWithScreenshot("onboardingCarousal3", "onboardingCarousal3");

               // assertVisualMatch("onboardingCarousal3Android", "onboardingCarousal3Ios");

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

        @Test(groups = { "visuals1" }, description = "Welcome Screen")
        public void welcomePageScreen() throws Exception {

                // Normal flow
                HomePage homePage = new HomePage(getDriver());
                homePage.clickGetStarted();
                homePage.waitForiamSukoonCustomerScreenToLoad();

                // Standard visual validation
                ReportStep.infoWithScreenshot("welcomeScreen", "welcomeScreen");

                
               //assertVisualMatch("welcomeScreenAndroid", "welcomeScreenIos");
        }

        @Test(groups = { "visuals1" }, description = "Sign-In Welcome Screen")
        public void signInWelcomeScreen() throws Exception {

                // Normal flow
                HomePage homePage = new HomePage(getDriver());
                homePage.clickGetStarted();
                homePage.waitForiamSukoonCustomerScreenToLoad();
                homePage.clickSukoonCustomer();
                homePage.waitForWelcomeScreenToLoad();
                ReportStep.infoWithScreenshot("signinWelcome", "signinWelcome");


                // Standard visual validation
       // assertVisualMatch("signinWelcomeAndroid", "signinWelcomeIos");
        }

        @Test(groups = { "visuals1" }, description = "Explore Products Screen")
        public void exploreProductsScreen() throws Exception {

                // Normal flow
                HomePage homePage = new HomePage(getDriver());
                homePage.clickGetStarted();
                homePage.waitForiamSukoonCustomerScreenToLoad();
                homePage.clickNotCustomer();
                homePage.waitForExploreProductScreenToLoad();
                ReportStep.infoWithScreenshot("exploreProducts", "exploreProducts");


                // Standard visual validation
                //assertVisualMatch("exploreProductsAndroid", "exploreProductsIos");
        }

        @Test(groups = { "visuals1" }, description = "Roadside Assistance Screen")
        public void roadsideAssistanceScreen() throws Exception {

                // Normal flow
                HomePage homePage = new HomePage(getDriver());
                RoadsideAssistancePage roadsidePage = new RoadsideAssistancePage(getDriver());
                homePage.clickGetStarted();
                homePage.waitForiamSukoonCustomerScreenToLoad();
                roadsidePage.clickRoadsideAssistanceQuickLink();
                ReportStep.infoWithScreenshot("WelcomeScreen", "WelcomeScreen");


                // Standard visual validation
               // assertVisualMatch("WelcomeScreenAndroid", "WelcomeScreenIos");
        }

        // @Test(groups = { "visual" }, description = "Find Support Screen")
        // public void findSupportScreen() throws Exception {

        //         // Normal flow
        //         HomePage homePage = new HomePage(getDriver());
        //         FindSupportPage supportPage =new FindSupportPage(getDriver());
                
        //         homePage.clickGetStarted();
        //         homePage.waitForiamSukoonCustomerScreenToLoad();

        //         supportPage.clickFindSupport();
        //         Thread.sleep(10000);
        //         ReportStep.infoWithScreenshot("findSupport", "findSupport");


        //         // Standard visual validation
        //        //assertVisualMatch("findSupportAndroid", "findSupportIOS");
        // }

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
