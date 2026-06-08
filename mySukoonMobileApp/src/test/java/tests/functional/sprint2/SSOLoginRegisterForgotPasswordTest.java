package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.WelcomePage;
import framework.reports.ReportStep;
import framework.utils.DebugUtil;
import framework.utils.EmailUtils;
import framework.utils.UserDataUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.Map;

public class SSOLoginRegisterForgotPasswordTest extends BaseTest {

        private AppiumDriver driver;
        private WelcomePage welcomePage;
        private SSOLoginRegisterForgotPasswordPage ssoPage;

        @Test(groups = { "funcnow", "sprint2",
                        "ssotest1" }, description = "SSO - Registration Flow with Email Verification, Password Setup, and Biometric Skip")
        public void testRegisterNowFlow() {

                driver = DriverManager.getDriver();
                welcomePage = new WelcomePage(driver);
                ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);

                @SuppressWarnings("unchecked")
                Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
                String password = (String) ssoData.get("defaultPassword");
                String uaeMobileNumber = (String) ssoData.get("UAEMobileNumber");

                ReportStep.info("Navigating to Sign In screen via 'I'm a Sukoon Customer'");

                welcomePage.clickGetStarted();
                welcomePage.clickIamSukoonCustomer();
                welcomePage.clickSignInWithEmail();

                Assert.assertTrue(ssoPage.isSignInHeadingDisplayed(), "Sign In screen should be displayed");

                ssoPage.clickRegisterNowLink();

                ReportStep.info("Validating Legal Terms of Use popup");

                Assert.assertTrue(ssoPage.isLegalTermsTitleDisplayed(), "Legal Terms popup title should be displayed");

                ssoPage.closeKeyboardIfVisible();

                ssoPage.clickIAgreeButton();

                String newEmail = EmailUtils.generateRandomEmail();
                ssoPage.enterRegisterEmail(newEmail);
                ssoPage.clickSendVerificationCodeButton();

                // Assert.assertTrue(ssoPage.isVerificationCodeFieldDisplayed(),
                // "Verification code field should be displayed after clicking Send Code");

                ReportStep.info("Fetching and entering OTP");

                String otp = EmailUtils.fetchOtp(newEmail);

                System.out.println("fetched otp is " + otp);
                ssoPage.enterVerificationCode(otp);
                ssoPage.clickVerifyCodeButton();

                ReportStep.info("Entering password and mobile number");

                ssoPage.enterNewPassword(password);
                ssoPage.enterReenterPassword(password);
                ssoPage.enterMobileNumber(uaeMobileNumber);

                ssoPage.clickCreateButton();

                ReportStep.info("Validating Enable Biometric Login screen");

                Assert.assertTrue(ssoPage.isEnableBiometricsHeadingDisplayed(),
                                "Enable Biometrics heading should be displayed");

                ssoPage.clickSkipForNowButton();
                ssoPage.clickBiometricCloseButton();

                Assert.assertTrue(ssoPage.isHomeTabDisplayed(), "Home tab should be displayed");
                Assert.assertTrue(ssoPage.isBuyNowTabDisplayed(), "Buy Now tab should be displayed");
                Assert.assertTrue(ssoPage.isServicesTabDisplayed(), "Services tab should be displayed");
                Assert.assertTrue(ssoPage.isClaimsTabDisplayed(), "Claims tab should be displayed");
                Assert.assertTrue(ssoPage.isSOSTabDisplayed(), "SOS tab should be displayed");

                ReportStep.infoWithScreenshot("Dashboard validated successfully", "Dashboard");

                UserDataUtils.saveUser(newEmail);

                ReportStep.info("Registration flow completed successfully");
        }

        @Test(groups = { "funcnow123", "sprint2",
                        "ssotest2" }, description = "SSO - Sign In with Email and Password Flow")
        public void testSignInWithEmailPasswordFlow() {

                driver = DriverManager.getDriver();
                welcomePage = new WelcomePage(driver);
                ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);

                @SuppressWarnings("unchecked")
                Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
                String registeredEmail = (String) ssoData.get("registeredEmail");
                String password = (String) ssoData.get("defaultPassword");

                ReportStep.info("Navigating to Sign In screen");

                welcomePage.clickGetStarted();
                welcomePage.clickIamSukoonCustomer();
                DebugUtil.pause();
                welcomePage.clickSignInWithEmail();
                DebugUtil.pause();

                ReportStep.info("Entering email and password");

                ssoPage.enterEmail(registeredEmail);

                ssoPage.enterPassword(password);

                ssoPage.clickLoginButton();

                ssoPage.clickSkipForNowButton();
                if (ssoPage.isSkipForNowButtonPresent()) {
                        ssoPage.clickBiometricCloseButton();

                } else {

                        ReportStep.info("Biometric popup screen not displayed. Continuing...");
                }

                Assert.assertTrue(ssoPage.isHomeTabDisplayed(), "Home tab should be displayed");
                Assert.assertTrue(ssoPage.isBuyNowTabDisplayed(), "Buy Now tab should be displayed");
                Assert.assertTrue(ssoPage.isServicesTabDisplayed(), "Services tab should be displayed");
                Assert.assertTrue(ssoPage.isClaimsTabDisplayed(), "Claims tab should be displayed");
                Assert.assertTrue(ssoPage.isSOSTabDisplayed(), "SOS tab should be displayed");

                ReportStep.infoWithScreenshot("Dashboard after successful login", "DashboardLogin");
        }

        @Test(groups = { "funcnow", "sprint2",
                        "ssotest3" }, description = "SSO - Forgot Password Flow with Email Verification and Password Reset")
        public void testForgotPasswordFlow() {

                driver = DriverManager.getDriver();
                welcomePage = new WelcomePage(driver);
                ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);

                @SuppressWarnings("unchecked")
                Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
                String registeredEmail = (String) ssoData.get("registeredEmail");
                String password = (String) ssoData.get("defaultPassword");

                ReportStep.info("AC1: Navigating to Forgot Password screen");

                welcomePage.clickGetStarted();
                welcomePage.clickIamSukoonCustomer();
                welcomePage.clickSignInWithEmail();

                ssoPage.closeKeyboardIfVisible();

                ssoPage.clickForgotPasswordLink();

                ReportStep.info("Entering registered email and requesting OTP");

                System.out.println("registered email used is : " + registeredEmail);

                ssoPage.enterForgotPasswordEmail(registeredEmail);

                ReportStep.info("email id entered");

                ssoPage.clickForgotPasswordSendCodeButton();

                // Assert.assertTrue(ssoPage.isVerifyCodeButtonDisplayed(),
                // "Verify Code button should be displayed");
                // Assert.assertTrue(ssoPage.isSendNewCodeButtonDisplayed(),
                // "Send New Code button should be displayed");

                ReportStep.info("Fetching and verifying OTP");

                String otp = EmailUtils.fetchOtp(registeredEmail);
                ssoPage.enterVerificationCode(otp);
                ssoPage.clickVerifyCodeButton();

                Assert.assertTrue(ssoPage.isEmailVerifiedMessageDisplayed(),
                                "Email verified message should be displayed");

                ssoPage.clickContinueButton();

                ssoPage.enterNewPassword(password);
                ssoPage.enterReenterPassword(password);

                ssoPage.clickContinueButton();

                ReportStep.info("Validating Biometric popup after password reset");

                Assert.assertTrue(ssoPage.isEnableBiometricsHeadingDisplayed(),
                                "Enable Biometrics screen should be displayed");

                ssoPage.clickSkipForNowButton();

                Assert.assertTrue(ssoPage.isBiometricNotEnabledHeadingDisplayed(),
                                "Biometrics Not Enabled popup should be displayed");

                ssoPage.clickBiometricCloseButton();

                Assert.assertTrue(ssoPage.isHomeTabDisplayed(), "Home tab should be displayed");
                Assert.assertTrue(ssoPage.isBuyNowTabDisplayed(), "Buy Now tab should be displayed");
                Assert.assertTrue(ssoPage.isServicesTabDisplayed(), "Services tab should be displayed");
                Assert.assertTrue(ssoPage.isClaimsTabDisplayed(), "Claims tab should be displayed");
                Assert.assertTrue(ssoPage.isSOSTabDisplayed(), "SOS tab should be displayed");

                ReportStep.infoWithScreenshot("Dashboard validated successfully", "Dashboard");

                ReportStep.infoWithScreenshot("Forgot Password flow completed successfully", "DashboardPasswordReset");
        }
}