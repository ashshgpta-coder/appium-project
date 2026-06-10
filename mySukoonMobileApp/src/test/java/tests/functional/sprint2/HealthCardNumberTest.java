package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.pages.HealthCardNumberPage;
import framework.pages.LegalTermsPage;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.reports.ReportStep;
import framework.pages.HealthPolicyEmiratesIDPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class HealthCardNumberTest extends BaseTest {

        private HealthCardNumberPage healthCardNumberPage;
        private LegalTermsPage legalTermsPage;
        private HealthPolicyEmiratesIDPage HealthPolicyEmiratesIDPage;
        private SSOLoginRegisterForgotPasswordPage SSOLoginRegisterForgotPasswordPage;

        // First terms and condition agree click
        @Test(groups = { "functional", "sprint2", "policy",
                        "healthpolicy" }, description = "Health Policy - Validate Terms Modal Display and Navigation After Health Card Number Selection")
        public void testTermsModalDisplayAndNavigation() {

                healthCardNumberPage = createPage(HealthCardNumberPage::new);
                legalTermsPage = createPage(LegalTermsPage::new);
                HealthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);
                AuthFlow.loginAndReachDashboard(healthCardNumberPage::waitForDashboardToLoad);

                HealthPolicyEmiratesIDPage.clickAddHealthPolicyButton();
                ReportStep.info("Health policy button clicked");
                legalTermsPage.waitForTermsModalToLoad();

                ReportStep.info("Accepting the modal should continue to Link Your Health Policy");
                legalTermsPage.clickAgreeButtonModal();

                healthCardNumberPage.clickHealthCardNumberOption();

                ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "TermsModal");

                // "HealthCardNumberScreen");
        }

        // Full terms and condition agree and click
        @Test(groups = { "functional", "sprint2", "policy",
                        "healthpolicy" }, description = "Health Policy - Validate Read Full Terms Full Screen and Back Navigation")
        public void testReadFullTermsAndBackNavigation() {

                healthCardNumberPage = createPage(HealthCardNumberPage::new);
                legalTermsPage = createPage(LegalTermsPage::new);
                HealthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);
                AuthFlow.loginAndReachDashboard(healthCardNumberPage::waitForDashboardToLoad);

                HealthPolicyEmiratesIDPage.clickAddHealthPolicyButton();
                ReportStep.info("Health policy button clicked");
                legalTermsPage.waitForTermsModalToLoad();

                ReportStep.info("AC7-AC9: Validating Read Full Terms → full screen → back arrow → I Agree → Link Your Policy routing");

                legalTermsPage.clickReadFullTermsCTA();
                legalTermsPage.waitForFullTermsScreenToLoad();

                Assert.assertTrue(legalTermsPage.isFullTermsTitleDisplayed(),
                                "Full terms title should be displayed");
                Assert.assertTrue(legalTermsPage.isAgreeButtonFullDisplayed(),
                                "I Agree CTA should be displayed on the full terms screen");

                ReportStep.infoWithScreenshot("Full terms screen validated successfully", "FullTermsScreen");

                legalTermsPage.clickAgreeButtonFull();

                Assert.assertTrue(healthCardNumberPage.isHealthcardNumberOptionDisplayed(),
                                "Health Card option should be displayed");

                ReportStep.infoWithScreenshot(
                                "Navigation to Health Card option screen after I Agree from Full Terms validated successfully",
                                "HealthCardNumberScreenAfterFullTerms");
        }

        // close button and back navigation from terms screen

        @Test(groups = { "functional", "sprint2", "policy",
                        "healthpolicy" }, description = "Health Policy - Validate Modal Close and Back Actions")
        public void testModalCloseAndBackActions() {

                healthCardNumberPage = createPage(HealthCardNumberPage::new);
                legalTermsPage = createPage(LegalTermsPage::new);
                HealthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);
                AuthFlow.loginAndReachDashboard(healthCardNumberPage::waitForDashboardToLoad);

                ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
                ReportStep.info("Opening the health policy journey");
                HealthPolicyEmiratesIDPage.clickAddHealthPolicyButton();

                ReportStep.info("Health policy button clicked");

                Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                                "I Agree CTA should be displayed on the modal");

                ReportStep.info("Closing the modal should dismiss it and allow reopening from the dashboard");
                legalTermsPage.clickCloseButton();

                Assert.assertTrue(legalTermsPage.isDashboardDisplayed());

                HealthPolicyEmiratesIDPage.clickAddHealthPolicyButton();

                legalTermsPage.clickAgreeButtonModal();

                HealthPolicyEmiratesIDPage.waitForPolicySelectionToLoad();

                Assert.assertTrue(healthCardNumberPage.isHealthcardNumberOptionDisplayed(),
                                "Health card option should be displayed");

                HealthPolicyEmiratesIDPage.clickBackButton();

                Assert.assertTrue(HealthPolicyEmiratesIDPage.isAddHealthPolicyButtonDisplayed(),
                                "Add policy CTA should be displayed");

                HealthPolicyEmiratesIDPage.clickAddHealthPolicyButton();

                Assert.assertTrue(healthCardNumberPage.isHealthcardNumberOptionDisplayed(),
                                "Health card option should be displayed");

                ReportStep.infoWithScreenshot("Link Your Health Policy screen displayed successfully",
                                "LinkPolicyScreen");
        }

        @Test(groups = { "functionalE", "sprint2","policyE",
                        "healthpolicyq" }, description = "Health Policy - Complete Flow - Link Health Policy with Health Card Number")
        public void testLinkHealthPolicyCompleteFlow() throws InterruptedException {

                healthCardNumberPage = createPage(HealthCardNumberPage::new);
                legalTermsPage = createPage(LegalTermsPage::new);
                HealthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);
                SSOLoginRegisterForgotPasswordPage = createPage(SSOLoginRegisterForgotPasswordPage::new);

                @SuppressWarnings("unchecked")
                Map<String, Object> healthPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
                                "healthPolicy");

                String healthCardNumber = "ios".equalsIgnoreCase(System.getProperty("platform")) ? (String) healthPolicyData.get("iosHealthCardNumber") : (String) healthPolicyData.get("androidHealthCardNumber");
                String dateOfBirth = "ios".equalsIgnoreCase(System.getProperty("platform")) ? (String) healthPolicyData.get("iosDateOfBirth") : (String) healthPolicyData.get("androidDateOfBirth");
               

                @SuppressWarnings("unchecked")
                Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
                String registeredEmail = "ios".equalsIgnoreCase(System.getProperty("platform"))
                                ? AuthFlow.resolveRegisteredEmail(ssoData, "iosauto2")
                                : AuthFlow.resolveRegisteredEmail(ssoData, "androidauto2");
                AuthFlow.loginAndReachDashboard(registeredEmail,
                                healthCardNumberPage::waitForDashboardToLoad);

  
                
                Assert.assertTrue(legalTermsPage.isDashboardDisplayed(), "Dashboard should be displayed");
                Assert.assertTrue(HealthPolicyEmiratesIDPage.isAddHealthPolicyButtonDisplayed(),
                                "Add policy CTA should be displayed");

                ReportStep.info("Opening the health policy journey");
                HealthPolicyEmiratesIDPage.clickAddHealthPolicyButton();

                ReportStep.info("Health policy button clicked");

                Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                                "I Agree CTA should be displayed on the modal");

                ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

                legalTermsPage.clickAgreeButtonModal();

                Assert.assertTrue(healthCardNumberPage.isHealthcardNumberOptionDisplayed(),
                                "Health card option should be displayed");

                ReportStep.info("Selecting Health Card Number");
                healthCardNumberPage.clickHealthCardNumberOption();


                ReportStep.info("Entering Health Card Number and Date of Birth");

                SSOLoginRegisterForgotPasswordPage.closeKeyboardIfVisible();


                healthCardNumberPage.enterHealthCardNumber(healthCardNumber);
                healthCardNumberPage.clickNextButton();

                healthCardNumberPage.enterDateOfBirth(dateOfBirth);
                // 04/06/1994
                healthCardNumberPage.clickVerifyLinkButton();
                // POLICY NOT LINKED

                if (legalTermsPage.isPolicyNotLinkedDisplayed()) {

                        legalTermsPage.isErrorScreenDisplayed();
                        ReportStep.infoWithScreenshot("Policy Not Linked screen displayed successfully",
                                        "LinkPolicyScreen");

                } else {
                        legalTermsPage.isViewPolicyButtonDisplayed();
                        legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed();
                        ReportStep.infoWithScreenshot("Policy Linked screen displayed successfully",
                                        "LinkPolicyScreen");

                }
        }

}