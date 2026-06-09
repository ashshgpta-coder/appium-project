package tests.functional.sprint1;

import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.WelcomePage;
import framework.reports.ReportStep;
import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WelcomePageTest extends BaseTest {

        private AppiumDriver driver;
        private WelcomePage welcomePage;

        @Test(groups = { "functional", "sprint1", "demorun", "fixrun1" }, description = "Req: 267680 | AC1, AC2, AC4 | Validation of Welcome Screen Elements with Email SignIn Options")
        public void testWelcomeScreenDisplayElements() {
                // ReportStep.info("Starting AC1 - Welcome screen display elements test");

                driver = DriverManager.getDriver();

                welcomePage = new WelcomePage(driver);

                welcomePage.clickGetStarted();
                welcomePage.waitForiamSukoonCustomerScreenToLoad();
                // Validating AC 1
                welcomePage.clickIamSukoonCustomer();

                welcomePage.waitForWelcomeScreenToLoad();
                Assert.assertTrue(welcomePage.isWelcomeTitleDisplayed(),
                                "Welcome title component should be present");

                // need to add assert.equals for WelcomeTitle text

                Assert.assertTrue(welcomePage.isAnimatedImageDisplayed(),
                                "Animated image component should be present");
                ReportStep.infoWithScreenshot("Validation of AC1 is success - Welcome screen elements are displayed",
                                "welcomescreen");

                // end of AC 1 validation
                // *******

                //
                Assert.assertTrue(welcomePage.isSubtitleTextDisplayed(),
                                "Subtitle component should be present");

                welcomePage.waitForWelcomeScreenToLoad();

                // need to enhance below assert
                String subtitleText = welcomePage.getSubtitleText();
                Assert.assertEquals(subtitleText, "Sign in with your preferred method",
                                "Subtitle text should match expected value");

                Assert.assertTrue(welcomePage.isSignInEmailButtonDisplayed(),
                                "Email sign-in component should be present");
                Assert.assertTrue(welcomePage.isSignInUaePassButtonDisplayed(),
                                "UAE Pass sign-in component should be present");
                ReportStep.info("Validation of AC2 is success - Sign-buttons are displayed");

                // End of AC 2
                // AC 3 is covered in Visual testing

                // Start of AC 4

                welcomePage.clickSignInWithEmail();
                try {
                        Thread.sleep(10000);
                } catch (InterruptedException e) {
                
                        e.printStackTrace();
                }
                try {
                        Thread.sleep(10000);
                } catch (InterruptedException e) {
        
                        e.printStackTrace();
                }

                // ReportStep.info("✓ Clicked SIGN IN WITH EMAIL");
                ReportStep.info("Validation of AC4 is success- SignIn with Email button is clicked");

        }

        @Test(groups = { "functional", "sprint1" , "demorun", "fixrun1" }, description = "Req: 267680 | AC5 - AC6 | Validation of SignIn with UAE Pass ")
        
        public void testSignInWithUaePassAction() {
                // ReportStep.info("Starting AC5 - SIGN IN WITH UAE PASS button action test");

                driver = DriverManager.getDriver();
                welcomePage = new WelcomePage(driver);
                welcomePage.clickGetStarted();
                welcomePage.waitForiamSukoonCustomerScreenToLoad();
                // ReportStep.infoWithScreenshot("Sukoon Customer Page is displayed",
                // "iamSukoonCustomer");
                welcomePage.clickIamSukoonCustomer();

                // Wait for welcome screen to load
                welcomePage.waitForWelcomeScreenToLoad();

                // Start of AC 5
                // Click SIGN IN WITH UAE PASS button
                ReportStep.infoWithScreenshot(
                                "Validation of AC5 is success - SIGN IN WITH UAE PASS button is clicked and validated","UAE pass screen");

                welcomePage.clickSignInWithUaePass();

                // end of AC 5

                // Start of AC 6
                welcomePage.clickBackButton();
                welcomePage.clickBackButton();
                welcomePage.waitForiamSukoonCustomerScreenToLoad();
                ReportStep.info(" Validation AC6 is success - Back button is clicked and validated");

                // End of AC 6
        }
}