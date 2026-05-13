package tests;

import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.WelcomePage;
import framework.utils.LoggerUtils;
import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WelcomePageTest extends BaseTest {

        private static final Logger logger = LoggerUtils.getLogger(WelcomePageTest.class);
        private AppiumDriver driver;
        private WelcomePage welcomePage;

        @Test(groups = { "functional" }, description = "Req: 267680 | AC1, AC2, AC4 | Validation of Welcome Screen Elements with Email SignIn Options")
        public void testWelcomeScreenDisplayElements() {
                logger.info("Starting AC1 - Welcome screen display elements test");

                driver = DriverManager.getDriver();

                welcomePage = new WelcomePage(driver);
                logger.info("Clicking Get Started button");
                welcomePage.clickGetStarted();
                welcomePage.waitForiamSukoonCustomerScreenToLoad();
                logger.info("Clicking iam sukoon customer ");

                // Validating AC 1
                welcomePage.clickIamSukoonCustomer();

                welcomePage.waitForWelcomeScreenToLoad();

                // String subtitleText = welcomePage.getSubtitleText();
                // Assert.assertEquals(subtitleText, "Sign in with your preferred method",
                // "Subtitle text should match expected value");
                // logger.info("✓ Subtitle text is correct: " + subtitleText);

                // Wait for welcome screen to load
                // welcomePage.waitForWelcomeScreenToLoad();

                // Assert.assertTrue(welcomePage.isSukoonLogoDisplayed(),
                // "Sukoon logo component should be present");
                Assert.assertTrue(welcomePage.isWelcomeTitleDisplayed(),
                                "Welcome title component should be present");

                // need to add assert.equals for WelcomeTitle text

                Assert.assertTrue(welcomePage.isAnimatedImageDisplayed(),
                                "Animated image component should be present");

                // end of AC 1 validation
                // *******

                // start of AC 2
                Assert.assertTrue(welcomePage.isSubtitleTextDisplayed(),
                                "Subtitle component should be present");

                welcomePage.waitForWelcomeScreenToLoad();

                // need to enhance below assert
                String subtitleText = welcomePage.getSubtitleText();
                Assert.assertEquals(subtitleText, "Sign in with your preferred method",
                                "Subtitle text should match expected value");
                logger.info("✓ Subtitle text is correct: " + subtitleText);

                Assert.assertTrue(welcomePage.isSignInEmailButtonDisplayed(),
                                "Email sign-in component should be present");
                Assert.assertTrue(welcomePage.isSignInUaePassButtonDisplayed(),
                                "UAE Pass sign-in component should be present");

                // need to add assert.equals function for isSignInEmailButtonDisplayed and
                // isSignInUaePassButtonDisplayed

                // Assert.assertEquals(welcomePage.getSubtitleText(), "Sign in with your
                // preferred method",
                // "Subtitle text mismatch");

                logger.info("All assertions has beeb passed");

                // End of AC 2
                // AC 3 is covered in Visual testing

                // Start of AC 4
                // Click SIGN IN WITH EMAIL button
                welcomePage.clickSignInWithEmail();
                logger.info("✓ Clicked SIGN IN WITH EMAIL button");
                // need to add some function here to confirm the screen navigated to next
                // screen.
                // End of AC 4
        }

        @Test(groups = { "functional" }, description = "Req: 267680 | AC5 - AC6 | Validation of SignIn with UAE Pass ")
        public void testSignInWithUaePassAction() {
                logger.info("Starting AC5 - SIGN IN WITH UAE PASS button action test");

                driver = DriverManager.getDriver();
                welcomePage = new WelcomePage(driver);
                logger.info("Clicking Get Started button");
                welcomePage.clickGetStarted();
                welcomePage.waitForiamSukoonCustomerScreenToLoad();
                logger.info("Clicking iam sukoon customer ");
                welcomePage.clickIamSukoonCustomer();

                // Wait for welcome screen to load
                welcomePage.waitForWelcomeScreenToLoad();

                // Start of AC 5
                // Click SIGN IN WITH UAE PASS button
                welcomePage.clickSignInWithUaePass();
                logger.info("✓ Clicked SIGN IN WITH UAE PASS button");
                // end of AC 5

                // Start of AC 6
                // Click back button
                welcomePage.clickBackButton();
                logger.info("✓ Clicked back button");
                welcomePage.waitForiamSukoonCustomerScreenToLoad();

                // End of AC 6
        }
}