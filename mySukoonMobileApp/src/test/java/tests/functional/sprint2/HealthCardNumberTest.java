package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.HealthCardNumberPage;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.WelcomePage;
import framework.reports.ReportStep;
import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class HealthCardNumberTest extends BaseTest {

        private AppiumDriver driver;
        private WelcomePage welcomePage;
        private SSOLoginRegisterForgotPasswordPage ssoPage;
        private HealthCardNumberPage healthCardNumberPage;

        // @Test(groups = { "functional", "sprint2",
        // "healthpolicy" }, description = "Health Policy - Validate Link Your Policy
        // Screen Components")
        // public void testLinkYourPolicyScreenComponents() {

        // driver = DriverManager.getDriver();
        // welcomePage = new WelcomePage(driver);
        // ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
        // healthCardNumberPage = new HealthCardNumberPage(driver);

        // @SuppressWarnings("unchecked")
        // Map<String, Object> ssoData = (Map<String, Object>)
        // DataLoader.get("sukoon-content.json", "sso");
        // String registeredEmail = (String) ssoData.get("registeredEmail");
        // String password = (String) ssoData.get("defaultPassword");

        // @SuppressWarnings("unchecked")
        // Map<String, Object> healthPolicyData = (Map<String, Object>)
        // DataLoader.get("sukoon-content.json",
        // "healthPolicy");
        // @SuppressWarnings("unchecked")
        // Map<String, Object> validationMessages = (Map<String, Object>)
        // healthPolicyData
        // .get("validationMessages");

        // ReportStep.info("Navigating to Dashboard via Sign In flow");

        // welcomePage.clickGetStarted();
        // welcomePage.clickIamSukoonCustomer();
        // welcomePage.clickSignInWithEmail();

        // Assert.assertTrue(ssoPage.isSignInDisplayed(), "signin page not displayed");
        // ssoPage.enterEmail(registeredEmail);
        // ssoPage.enterPassword(password);
        // ssoPage.clickLoginButton();
        // ssoPage.clickSkipForNowButton();

        // if (ssoPage.isSkipForNowButtonPresent()) {
        // ssoPage.clickBiometricCloseButton();
        // } else {
        // ReportStep.info("Biometric popup screen not displayed. Continuing...");
        // }

        // Assert.assertTrue(healthCardNumberPage.isDashboardDisplayed(),
        // (String) validationMessages.get("dashboardDisplayed"));

        // ReportStep.info("AC1-AC3: Validating Link Your Policy screen title, subtitle,
        // and option cards");

        // healthCardNumberPage.clickAddHealthPolicyButton();
        // healthCardNumberPage.waitForLinkPolicyScreenToLoad();

        // Assert.assertTrue(healthCardNumberPage.isLinkPolicyScreenDisplayed(),
        // (String) validationMessages.get("linkPolicyScreenDisplayed"));

        // Assert.assertTrue(healthCardNumberPage.isLinkPolicyTitleDisplayed(),
        // (String) validationMessages.get("linkPolicyTitleDisplayed"));

        // Assert.assertTrue(healthCardNumberPage.isLinkPolicySubtitleDisplayed(),
        // (String) validationMessages.get("linkPolicySubtitleDisplayed"));

        // Assert.assertTrue(healthCardNumberPage.isHealthCardNumberOptionDisplayed(),
        // (String) validationMessages.get("healthCardNumberOptionDisplayed"));

        // ReportStep.infoWithScreenshot("Link Your Policy screen validated
        // successfully", "LinkYourPolicyScreen");
        // }

        // First terms and condition agree click
        @Test(groups = { "functional", "sprint2",
                        "healthpolicy1" }, description = "Health Policy - Validate Terms Modal Display and Navigation After Health Card Number Selection")
        public void testTermsModalDisplayAndNavigation() {

                driver = DriverManager.getDriver();
                welcomePage = new WelcomePage(driver);
                ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
                healthCardNumberPage = new HealthCardNumberPage(driver);

                @SuppressWarnings("unchecked")
                Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
                String registeredEmail = (String) ssoData.get("registeredEmail");
                String password = (String) ssoData.get("defaultPassword");

                @SuppressWarnings("unchecked")
                Map<String, Object> healthPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
                                "healthPolicy");
                @SuppressWarnings("unchecked")
                Map<String, Object> validationMessages = (Map<String, Object>) healthPolicyData
                                .get("validationMessages");

                ReportStep.info("Navigating to Dashboard via Sign In flow");

                welcomePage.clickGetStarted();
                welcomePage.clickIamSukoonCustomer();
                welcomePage.clickSignInWithEmail();

                ssoPage.enterEmail(registeredEmail);
                ssoPage.enterPassword(password);
                ssoPage.clickLoginButton();
                ssoPage.clickSkipForNowButton();

                if (ssoPage.isSkipForNowButtonPresent()) {
                        ssoPage.clickBiometricCloseButton();
                } else {
                        ReportStep.info("Biometric popup screen not displayed. Continuing...");
                }

                healthCardNumberPage.clickAddHealthPolicyButton();
                // healthCardNumberPage.waitForTermsModalToLoad();
                // Assert.assertTrue(healthCardNumberPage.isModalTitleDisplayed(),
                // (String) validationMessages.get("termsModalDisplayed"));

                healthCardNumberPage.clickAgreeButtonModal();
                healthCardNumberPage.waitForLinkPolicyScreenToLoad();
                Assert.assertTrue(healthCardNumberPage.isHealthCardNumberOptionDisplayed(),
                                (String) validationMessages.get("agreeButtonDisplayed"));

                healthCardNumberPage.clickHealthCardNumberOption();

                // Assert.assertTrue(healthCardNumberPage.isAgreeButtonModalDisplayed(),
                // (String) validationMessages.get("agreeButtonDisplayed"));

                // Assert.assertTrue(healthCardNumberPage.isReadFullTermsCTADisplayed(),
                // (String) validationMessages.get("readFullTermsButtonDisplayed"));

                ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "TermsModal");

                // Assert.assertTrue(healthCardNumberPage.isHealthCardNumberScreenDisplayed(),
                // (String) validationMessages.get("healthCardNumberScreenDisplayed"));

                // ReportStep.infoWithScreenshot("Navigation to Health Card Number screen after
                // I Agree validated successfully",
                // "HealthCardNumberScreen");
        }

        // Full terms and condition agree and click
        @Test(groups = { "functional", "sprint2",
                        "healthpolicy1" }, description = "Health Policy - Validate Read Full Terms Full Screen and Back Navigation")
        public void testReadFullTermsAndBackNavigation() {

                driver = DriverManager.getDriver();
                welcomePage = new WelcomePage(driver);
                ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
                healthCardNumberPage = new HealthCardNumberPage(driver);

                @SuppressWarnings("unchecked")
                Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
                String registeredEmail = (String) ssoData.get("registeredEmail");
                String password = (String) ssoData.get("defaultPassword");

                @SuppressWarnings("unchecked")
                Map<String, Object> healthPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
                                "healthPolicy");
                @SuppressWarnings("unchecked")
                Map<String, Object> validationMessages = (Map<String, Object>) healthPolicyData
                                .get("validationMessages");

                String platform = driver.getCapabilities().getPlatformName().name();

                ReportStep.info("Navigating to Dashboard via Sign In flow");

                welcomePage.clickGetStarted();
                welcomePage.clickIamSukoonCustomer();
                welcomePage.clickSignInWithEmail();

                ssoPage.enterEmail(registeredEmail);
                ssoPage.enterPassword(password);
                ssoPage.clickLoginButton();
                ssoPage.clickSkipForNowButton();

                if (ssoPage.isSkipForNowButtonPresent()) {
                        ssoPage.clickBiometricCloseButton();
                } else {
                        ReportStep.info("Biometric popup screen not displayed. Continuing...");
                }

                healthCardNumberPage.clickAddHealthPolicyButton();
                // healthCardNumberPage.waitForLinkPolicyScreenToLoad();
                // healthCardNumberPage.clickHealthCardNumberOption();
                healthCardNumberPage.waitForTermsModalToLoad();

                ReportStep.info("AC7-AC9: Validating Read Full Terms → full screen → back arrow → I Agree → Link Your Policy routing");

                healthCardNumberPage.clickReadFullTermsCTA();
                // healthCardNumberPage.waitForFullTermsScreenToLoad();

                if (platform.equalsIgnoreCase("android")) {
                        healthCardNumberPage.scrollToText("15. Governing Law and Jurisdiction");
                } else {
                        healthCardNumberPage.scrollToBottomIOS();
                }

                Assert.assertTrue(healthCardNumberPage.isFullTermsBodyDisplayed(),
                                (String) validationMessages.get("fullTermsBodyDisplayed"));

                // Assert.assertTrue(healthCardNumberPage.isBackArrowDisplayed(),
                // (String) validationMessages.get("backArrowDisplayed"));

                // Assert.assertTrue(healthCardNumberPage.isAgreeButtonFullDisplayed(),
                // (String) validationMessages.get("fullTermsAgreeButtonDisplayed"));

                ReportStep.infoWithScreenshot("Full Terms screen validated successfully", "FullTermsScreen");

                healthCardNumberPage.clickAgreeButtonFull();
                healthCardNumberPage.waitForLinkPolicyScreenToLoad();
                Assert.assertTrue(healthCardNumberPage.isHealthCardNumberOptionDisplayed(),
                                (String) validationMessages.get("agreeButtonDisplayed"));

                healthCardNumberPage.clickHealthCardNumberOption();

                ReportStep.infoWithScreenshot(
                                "Navigation to Health Card option screen after I Agree from Full Terms validated successfully",
                                "HealthCardNumberScreenAfterFullTerms");
        }

        // close button and back navigation from terms screen

        @Test(groups = { "functional", "sprint2",
                        "healthpolicy1" }, description = "Health Policy - Validate Modal Close and Back Actions")
        public void testModalCloseAndBackActions() {

                driver = DriverManager.getDriver();
                welcomePage = new WelcomePage(driver);
                ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
                healthCardNumberPage = new HealthCardNumberPage(driver);

                @SuppressWarnings("unchecked")
                Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
                String registeredEmail = (String) ssoData.get("registeredEmail");
                String password = (String) ssoData.get("defaultPassword");

                @SuppressWarnings("unchecked")
                Map<String, Object> healthPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
                                "healthPolicy");
                @SuppressWarnings("unchecked")
                Map<String, Object> validationMessages = (Map<String, Object>) healthPolicyData
                                .get("validationMessages");

                ReportStep.info("Navigating to Dashboard via Sign In flow");

                welcomePage.clickGetStarted();
                welcomePage.clickIamSukoonCustomer();
                welcomePage.clickSignInWithEmail();

                ssoPage.enterEmail(registeredEmail);
                ssoPage.enterPassword(password);
                ssoPage.clickLoginButton();
                ssoPage.clickSkipForNowButton();

                if (ssoPage.isSkipForNowButtonPresent()) {
                        ssoPage.clickBiometricCloseButton();
                } else {
                        ReportStep.info("Biometric popup screen not displayed. Continuing...");
                }

                healthCardNumberPage.clickAddHealthPolicyButton();
                healthCardNumberPage.waitForTermsModalToLoad();

                ReportStep.info("AC10-AC13: Validating modal close/back actions return to dashboard or modal as expected");

                healthCardNumberPage.clickCloseButton();
                

                Assert.assertTrue(healthCardNumberPage.isWelcomeButtonDisplayed(),
                                (String) validationMessages.get("dashboardDisplayed"));

                ReportStep.infoWithScreenshot("Close button returns to dashboard validated successfully",
                                "DashboardAfterClose");

                healthCardNumberPage.clickAddHealthPolicyButton();
                healthCardNumberPage.waitForTermsModalToLoad();

                Assert.assertTrue(healthCardNumberPage.isTermsModalDisplayed(),
                                (String) validationMessages.get("termsModalDisplayed"));

                healthCardNumberPage.clickAgreeButtonModal();

               healthCardNumberPage.waitForLinkPolicyScreenToLoad();
                Assert.assertTrue(healthCardNumberPage.isHealthCardNumberOptionDisplayed(),
                                (String) validationMessages.get("agreeButtonDisplayed"));

                ReportStep.infoWithScreenshot("Terms modal reappears and navigation validated successfully",
                                "TermsModalReappears");
        }

        // @Test(groups = { "functional", "sprint2",
        // "healthpolicy" }, description = "Health Policy - Validate Hyperlinks Open in
        // WebView")
        // public void testHyperlinksOpenInWebView() {

        // driver = DriverManager.getDriver();
        // welcomePage = new WelcomePage(driver);
        // ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
        // healthCardNumberPage = new HealthCardNumberPage(driver);

        // @SuppressWarnings("unchecked")
        // Map<String, Object> ssoData = (Map<String, Object>)
        // DataLoader.get("sukoon-content.json", "sso");
        // String registeredEmail = (String) ssoData.get("registeredEmail");
        // String password = (String) ssoData.get("defaultPassword");

        // @SuppressWarnings("unchecked")
        // Map<String, Object> healthPolicyData = (Map<String, Object>)
        // DataLoader.get("sukoon-content.json",
        // "healthPolicy");
        // @SuppressWarnings("unchecked")
        // Map<String, Object> validationMessages = (Map<String, Object>)
        // healthPolicyData
        // .get("validationMessages");

        // ReportStep.info("Navigating to Dashboard via Sign In flow");

        // welcomePage.clickGetStarted();
        // welcomePage.clickIamSukoonCustomer();
        // welcomePage.clickSignInWithEmail();

        // ssoPage.enterEmail(registeredEmail);
        // ssoPage.enterPassword(password);
        // ssoPage.clickLoginButton();
        // ssoPage.clickSkipForNowButton();

        // if (ssoPage.isSkipForNowButtonPresent()) {
        // ssoPage.clickBiometricCloseButton();
        // } else {
        // ReportStep.info("Biometric popup screen not displayed. Continuing...");
        // }

        // healthCardNumberPage.clickAddHealthPolicyButton();
        // healthCardNumberPage.waitForLinkPolicyScreenToLoad();
        // healthCardNumberPage.clickHealthCardNumberOption();
        // healthCardNumberPage.waitForTermsModalToLoad();

        // ReportStep.info("AC14: Validating hyperlinks open inside in-app WebView");

        // // Note: This is a placeholder validation as actual hyperlink click requires
        // specific hyperlink locator
        // // The validation logic should be implemented once hyperlink locators are
        // available from Figma/Appium Inspector

        // ReportStep.info("Hyperlink WebView validation - TODO: Implement once
        // hyperlink locators are available");

        // ReportStep.infoWithScreenshot("Terms modal with hyperlinks displayed",
        // "TermsModalHyperlinks");
        // }

        @Test(groups = { "functional", "sprint2",
                        "healthpolicy1" }, description = "Health Policy - Complete Flow - Link Health Policy with Health Card Number")
        public void testLinkHealthPolicyCompleteFlow() throws InterruptedException {

                driver = DriverManager.getDriver();
                welcomePage = new WelcomePage(driver);
                ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
                healthCardNumberPage = new HealthCardNumberPage(driver);

                @SuppressWarnings("unchecked")
                Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
                String registeredEmail = (String) ssoData.get("registeredEmail");
                String password = (String) ssoData.get("defaultPassword");

                @SuppressWarnings("unchecked")
                Map<String, Object> healthPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
                                "healthPolicy");

                String healthCardNumber = (String) healthPolicyData.get("healthCardNumber");
                String dateOfBirth = (String) healthPolicyData.get("dateOfBirth");

                @SuppressWarnings("unchecked")
                Map<String, Object> validationMessages = (Map<String, Object>) healthPolicyData
                                .get("validationMessages");

                ReportStep.info("Navigating to Dashboard via Sign In flow");

                welcomePage.clickGetStarted();
                welcomePage.clickIamSukoonCustomer();
                welcomePage.clickSignInWithEmail();

                ssoPage.enterEmail(registeredEmail);
                ssoPage.enterPassword(password);
                ssoPage.clickLoginButton();
                ssoPage.clickSkipForNowButton();

                if (ssoPage.isSkipForNowButtonPresent()) {
                        ssoPage.clickBiometricCloseButton();
                } else {
                        ReportStep.info("Biometric popup screen not displayed. Continuing...");
                }

                healthCardNumberPage.clickAddHealthPolicyButton();
                // healthCardNumberPage.waitForLinkPolicyScreenToLoad();
               
                healthCardNumberPage.waitForTermsModalToLoad();
                healthCardNumberPage.clickAgreeButtonModal();
                healthCardNumberPage.clickHealthCardNumberOption();

                Assert.assertTrue(healthCardNumberPage.isHealthCardNumberScreenDisplayed(),
                                (String) validationMessages.get("healthCardNumberScreenDisplayed"));
                             

                ReportStep.info("Entering Health Card Number and Date of Birth");

                healthCardNumberPage.enterHealthCardNumber(healthCardNumber);
                healthCardNumberPage.clickNextButton();

                healthCardNumberPage.enterDateOfBirth(dateOfBirth);
                //04/06/1994
                healthCardNumberPage.clickVerifyLinkButton();
                //POLICY NOT LINKED

                  Assert.assertTrue(healthCardNumberPage.isPolicyLinked(),
                                "Policy not linked");


                // Validation for policy linked successfully screen pending with new data

                ReportStep.infoWithScreenshot("Complete Health Policy linking flow validated successfully",
                                "HealthPolicyLinked");
        }
}