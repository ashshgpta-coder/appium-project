package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.media.MediaPreparer;
import framework.pages.HealthPolicyEmiratesIDPage;
import framework.pages.LegalTermsPage;
import framework.reports.ReportStep;
import framework.utils.DataReader;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class HealthPolicyEmiratesIDTest extends BaseTest {

        private HealthPolicyEmiratesIDPage healthPolicyPage;
        private LegalTermsPage legalTermsPage;

        // @Override
        // protected void prepareTestMedia() {
        // if ("linkHealthFlowByUploadingImage".equals(currentTestMethodName)) {
        // MediaPreparer.prepareImage("images/test.png");
        // return;
        // }

        // MediaPreparer.prepareFile("documents/test.pdf");
        // }

        // @Override
//     protected void prepareTestMedia() {
//          //MediaPreparer.prepareImage(
//           //      "uploads/test.png");
//          MediaPreparer.prepareImage(
//             DataReader.get(
//                     "data/healthImage.json",
//                     "self.file"));
 
//     }

        @Override
        protected void prepareTestMedia() {
        //MediaPreparer.prepareImage(
        // "uploads/test.png");
        MediaPreparer.prepareImage(
        DataReader.get(
        "data/healthImage.json",
        "self.file"));
        // MediaPreparer.prepareFile(
        // DataReader.get(
        // "data/healthPdf.json",
        // "self.file"));

        }

        @Test(groups = { "functional", "sprint2","policy",
                        "healthpolicy" }, description = "Legal Terms modal display and Link Your Health Policy using Emirated ID navigation")
        public void testHealthPolicyLinkFlow() {
                healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
                legalTermsPage = createPage(LegalTermsPage::new);
                AuthFlow.loginAndReachDashboard(healthPolicyPage::waitForDashboardToLoad);

                @SuppressWarnings("unchecked")
                Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
                @SuppressWarnings("unchecked")
                Map<String, Object> validationMessages = (Map<String, Object>) ssoData.get("validationMessages");


                Assert.assertTrue(legalTermsPage.isDashboardDisplayed(), "Dashboard should be displayed");
                Assert.assertTrue(healthPolicyPage.isAddHealthPolicyButtonDisplayed(),
                                "Add policy CTA should be displayed");

                ReportStep.info("Opening the health policy journey");
                healthPolicyPage.clickAddHealthPolicyButton();

                ReportStep.info("Health policy button clicked");

                Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                                "I Agree CTA should be displayed on the modal");
                Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                                "Read Full Terms & Conditions CTA should be displayed on the modal");

                ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

                ReportStep.info("Closing the modal should dismiss it and allow reopening from the dashboard");
                legalTermsPage.clickCloseButton();

                Assert.assertTrue(legalTermsPage.isDashboardDisplayed(),
                                (String) validationMessages.get("dashboardDisplayed"));

                healthPolicyPage.clickAddHealthPolicyButton();

                ReportStep.info("Accepting the modal should continue to Link Your Health Policy");
                legalTermsPage.clickAgreeButtonModal();

                healthPolicyPage.waitForPolicySelectionToLoad();

                Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                                "Emirates ID option should be displayed");

                ReportStep.info("Selecting Emirates ID");
                healthPolicyPage.clickEmiratesIdOption();
                healthPolicyPage.waitForEmiratesIdScreenToLoad();

                Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(), "Emirates ID field should be displayed");


                ReportStep.infoWithScreenshot(
                                "Health Policy with Emirates ID - term modal and navigation validated successfully",
                                "HealthPolicyLinked");
        }

        @Test(groups = { "functional", "sprint2","policy",
                        "healthpolicy" }, description = "Req: AC7 - AC9 | Read Full Terms navigation and acceptance flow")
        public void testReadFullTermsNavigationFlow() {
                healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
                legalTermsPage = createPage(LegalTermsPage::new);
                AuthFlow.loginAndReachDashboard(healthPolicyPage::waitForDashboardToLoad);

                ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
                healthPolicyPage.clickAddHealthPolicyButton();

                ReportStep.info("Health policy button clicked");
                legalTermsPage.waitForTermsModalToLoad();

                legalTermsPage.clickReadFullTermsCTA();
                legalTermsPage.waitForFullTermsScreenToLoad();

                Assert.assertTrue(legalTermsPage.isFullTermsTitleDisplayed(),
                                "Full terms title should be displayed");
                Assert.assertTrue(legalTermsPage.isAgreeButtonFullDisplayed(),
                                "I Agree CTA should be displayed on the full terms screen");

                ReportStep.infoWithScreenshot("Full terms screen validated successfully", "FullTermsScreen");

                ReportStep.info("Back arrow should return the user to the Terms of Use modal");
                legalTermsPage.clickBackArrow();
                legalTermsPage.waitForTermsModalToLoad();

                legalTermsPage.isReadFullTermsCTADisplayed();

                ReportStep.info(" I Agree on the full terms screen should navigate to Link Your Motor Policy");
                legalTermsPage.clickReadFullTermsCTA();
                legalTermsPage.waitForFullTermsScreenToLoad();
                legalTermsPage.clickAgreeButtonFull();

                Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                                "Emirates ID option should be displayed");

                ReportStep.infoWithScreenshot("Link Your Health Policy screen with Emirates ID reached from full terms",
                                "LinkPolicyFromFullTerms");
        }

        @Test(groups = { "functional", "sprint2","policy",
                        "healthpolicy" }, description = "Link Health using Emirates ID - Go back button")
        public void linkHealthBackButton() {
                healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
                legalTermsPage = createPage(LegalTermsPage::new);
                AuthFlow.loginAndReachDashboard(healthPolicyPage::waitForDashboardToLoad);

                ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
                ReportStep.info("Opening the health policy journey");
                healthPolicyPage.clickAddHealthPolicyButton();

                ReportStep.info("Health policy button clicked");
                legalTermsPage.waitForTermsModalToLoad();

                Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                                "I Agree CTA should be displayed on the modal");

                legalTermsPage.clickAgreeButtonModal();

                healthPolicyPage.waitForPolicySelectionToLoad();

                Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                                "Emirates ID option should be displayed");

                healthPolicyPage.clickBackButton();

                Assert.assertTrue(healthPolicyPage.isAddHealthPolicyButtonDisplayed(),
                                "Add policy CTA should be displayed");

                healthPolicyPage.clickAddHealthPolicyButton();

                Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                                "Emirates ID option should be displayed");

                ReportStep.infoWithScreenshot("Link Your Health Policy screen displayed successfully",
                                "LinkPolicyScreen");

        }

        @Test(groups = { "functionalE", "sprint2","policyE",
                        "healthpolicyE" }, description = "Req: AC7 - AC9 | Link Health policy with Emirated ID - Full flow end to end")
        public void linkHealthFlow() {

                healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
                legalTermsPage = createPage(LegalTermsPage::new);
                
                @SuppressWarnings("unchecked")          
                Map<String, Object> healthPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "healthPolicy");
                String emiratesID = "ios".equalsIgnoreCase(System.getProperty("platform")) ? (String) healthPolicyData.get("iosEmiratesIdOption") : (String) healthPolicyData.get("androidEmiratesIdOption");
                String dateOfBirth = "ios".equalsIgnoreCase(System.getProperty("platform")) ? (String) healthPolicyData.get("iosDateOfBirthLabel") : (String) healthPolicyData.get("androidDateOfBirthLabel");

                @SuppressWarnings("unchecked")
                Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
                String registeredEmail = "ios".equalsIgnoreCase(System.getProperty("platform")) ? AuthFlow.resolveRegisteredEmail(ssoData, "iosauto1") : AuthFlow.resolveRegisteredEmail(ssoData, "androidauto1");
                AuthFlow.loginAndReachDashboard(registeredEmail,
                                healthPolicyPage::waitForDashboardToLoad);

                

                Assert.assertTrue(legalTermsPage.isDashboardDisplayed(), "Dashboard should be displayed");
                Assert.assertTrue(healthPolicyPage.isAddHealthPolicyButtonDisplayed(),
                                "Add policy CTA should be displayed");

                ReportStep.info("Opening the health policy journey");
                healthPolicyPage.clickAddHealthPolicyButton();

                ReportStep.info("Health policy button clicked");

                Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                                "I Agree CTA should be displayed on the modal");

                ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

                legalTermsPage.clickAgreeButtonModal();

                Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                                "Emirates ID option should be displayed");

                ReportStep.info("Selecting Emirates ID");
                healthPolicyPage.clickEmiratesIdOption();

                Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(),
                                "Emirates field should be displayed");

                healthPolicyPage.enterEmiratesID(emiratesID);
                healthPolicyPage.clickHealthCardNextButton();

                // Assert.assertTrue(healthPolicyPage.isDateOfBirthStepDisplayed(), "Add Date of
                // Birth step should be displayed");
                Assert.assertTrue(healthPolicyPage.isDateOfBirthFieldDisplayed(),
                                "Date of Birth field should be displayed");
                Assert.assertTrue(healthPolicyPage.isVerifyAndLinkDisplayed(),
                                "Verify and Link button should be displayed");

                healthPolicyPage.enterDateOfBirth(dateOfBirth);
                healthPolicyPage.clickVerifyAndLinkButton();

                legalTermsPage.isPolicyLinkedScreenDisplayed();
                legalTermsPage.isViewPolicyButtonDisplayed();
                legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed();

                ReportStep.infoWithScreenshot("Health Policy with Emirates ID linked flow validated successfully",
                                "HealthPolicyLinked");
        }

        @Test(groups = { "functionalE", "sprint2",
                        "healthUploadPdf" }, description = "Req: AC7 - AC9 | Link Motor - Full flow end to end by uploading file")
        public void linkHealthFlowByUploadingFile() {

                healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
                legalTermsPage = createPage(LegalTermsPage::new);
                AuthFlow.loginAndReachDashboard(healthPolicyPage::waitForDashboardToLoad);

                Assert.assertTrue(legalTermsPage.isDashboardDisplayed(), "Dashboard should be displayed");
                Assert.assertTrue(healthPolicyPage.isAddHealthPolicyButtonDisplayed(),
                                "Add policy CTA should be displayed");

                ReportStep.info("Opening the health policy journey");
                healthPolicyPage.clickAddHealthPolicyButton();

                ReportStep.info("Health policy button clicked");
                legalTermsPage.waitForTermsModalToLoad();

                Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                                "I Agree CTA should be displayed on the modal");

                ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

                legalTermsPage.clickAgreeButtonModal();

                healthPolicyPage.waitForPolicySelectionToLoad();

                Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                                "Emirates ID option should be displayed");

                ReportStep.info("Selecting Emirates ID");
                healthPolicyPage.clickEmiratesIdOption();
                

                // ssoPage.closeKeyboardIfVisible();

                Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(),
                                "Emirates field should be displayed");

                healthPolicyPage.clickEmiratesUpload();
                healthPolicyPage.selectFileFromInjectedFiles();

                 Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(),
                                "Emirates field should be displayed");

                healthPolicyPage.clickHealthCardNextButton();
                

                // Assert.assertTrue(healthPolicyPage.isDateOfBirthStepDisplayed(), "Add Date of
                // Birth step should be displayed");
                Assert.assertTrue(healthPolicyPage.isDateOfBirthFieldDisplayed(),
                                "Date of Birth field should be displayed");
                Assert.assertTrue(healthPolicyPage.isVerifyAndLinkDisplayed(),
                                "Verify and Link button should be displayed");

                
                // healthPolicyPage.clickVerifyAndLinkButton();
                // healthPolicyPage.waitForVerificationToLoad();

                // legalTermsPage.isPolicyLinkedScreenDisplayed();
                // legalTermsPage.isViewPolicyButtonDisplayed();
                // legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed();

                ReportStep.infoWithScreenshot("Health Policy with Emirates ID linked flow validated successfully",
                                "HealthPolicyLinked");
        }

        @Test(groups = { "functionala", "sprint2",
                        "healthUploadImage" }, description = "Req: AC7 - AC9 | Link Motor - Full flow end to end by uploading file")
        public void linkHealthFlowByUploadingImage() {

                healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
                legalTermsPage = createPage(LegalTermsPage::new);
                AuthFlow.loginAndReachDashboard(healthPolicyPage::waitForDashboardToLoad);

                Assert.assertTrue(legalTermsPage.isDashboardDisplayed(), "Dashboard should be displayed");
                Assert.assertTrue(healthPolicyPage.isAddHealthPolicyButtonDisplayed(),
                                "Add policy CTA should be displayed");

                ReportStep.info("Opening the health policy journey");
                healthPolicyPage.clickAddHealthPolicyButton();

                ReportStep.info("Health policy button clicked");
                legalTermsPage.waitForTermsModalToLoad();

                Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                                "I Agree CTA should be displayed on the modal");

                ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

                legalTermsPage.clickAgreeButtonModal();

                healthPolicyPage.waitForPolicySelectionToLoad();

                Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                                "Emirates ID option should be displayed");

                ReportStep.info("Selecting Emirates ID");
                healthPolicyPage.clickEmiratesIdOption();
                healthPolicyPage.waitForEmiratesIdScreenToLoad();

                // ssoPage.closeKeyboardIfVisible();

                Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(), "Emirates field should be displayed");

                healthPolicyPage.clickEmiratesUpload();
                healthPolicyPage.selectImageFromInjectedFiles();

                // healthPolicyPage.enterHealthCardNumber(emiratedID);
                healthPolicyPage.clickHealthCardNextButton();


                Assert.assertTrue(healthPolicyPage.isDateOfBirthFieldDisplayed(),
                                "Date of Birth field should be displayed");
                Assert.assertTrue(healthPolicyPage.isVerifyAndLinkDisplayed(),
                                "Verify and Link button should be displayed");

                
                // healthPolicyPage.clickVerifyAndLinkButton();
                // healthPolicyPage.waitForVerificationToLoad();

                // legalTermsPage.isPolicyLinkedScreenDisplayed();
                // legalTermsPage.isViewPolicyButtonDisplayed();
                // legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed();

                ReportStep.infoWithScreenshot("Health Policy with Emirates ID linked flow validated successfully",
                                "HealthPolicyLinked");
        }

}
