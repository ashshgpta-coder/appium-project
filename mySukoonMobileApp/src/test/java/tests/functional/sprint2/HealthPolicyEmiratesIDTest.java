package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.flows.PolicyJourneyFlow;
import framework.media.MediaPreparer;
import framework.pages.HealthPolicyEmiratesIDPage;
import framework.pages.LegalTermsPage;
import framework.utils.DebugUtil;
import framework.reports.ReportStep;
import framework.utils.DataReader;
import org.testng.Assert;
import org.testng.annotations.Test;


import java.util.Map;

public class HealthPolicyEmiratesIDTest extends BaseTest {

    private HealthPolicyEmiratesIDPage healthPolicyPage;
    private LegalTermsPage legalTermsPage;

//     @Override
//     protected void prepareTestMedia() {
//         // Prepare media used by the upload flows.
//         MediaPreparer.prepareFile(
//         DataReader.get("data/healthPdf.json", "selfDummy.file"));
//     }

    @Test(groups = {"functional", "sprint2", "policy", "healthpolicy"},
            description = "Validate Link Health Policy via Emirates ID (Manual) - Validate Terms Modal Display and Navigation")
    public void testHealthPolicyLinkFlow() {
        healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(LegalTermsPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        @SuppressWarnings("unchecked")
        Map<String, Object> validationMessages = (Map<String, Object>) ssoData.get("validationMessages");

        PolicyJourneyFlow.loginAndAssertDashboard(
                healthPolicyPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");
        ReportStep.infoWithScreenshot("Health policy dashboard displayed successfully", "HealthPolicyDashboard");

        // Open the health policy journey from the dashboard.
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");
        ReportStep.infoWithScreenshot("Health policy terms modal displayed successfully", "LegalTermsModal");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                "Read Full Terms & Conditions CTA should be displayed on the modal");

        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

        // Close the modal and ensure the dashboard is still reachable.
        ReportStep.info("Closing the modal should dismiss it and allow reopening from the dashboard");
        legalTermsPage.clickCloseButton();
        ReportStep.infoWithScreenshot("Health policy dashboard displayed after closing modal", "HealthPolicyDashboardAfterClose");

        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        ReportStep.infoWithScreenshot("Health policy terms modal reopened successfully", "LegalTermsModalReopened");

        // Accept the modal to continue to the policy selection screen.
        ReportStep.info("Accepting the modal should continue to Link Your Health Policy");
        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyPage, legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");
        ReportStep.infoWithScreenshot("Health policy selection screen displayed successfully", "HealthPolicySelectionScreen");

        ReportStep.info("Selecting Emirates ID");
        PolicyJourneyFlow.openEmiratesIdScreen(healthPolicyPage);

        Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(),
                "Emirates ID field should be displayed");
        ReportStep.infoWithScreenshot("Emirates ID screen displayed successfully", "HealthPolicyEmiratesIDScreen");

        ReportStep.infoWithScreenshot(
                "Health Policy with Emirates ID - term modal and navigation validated successfully",
                "HealthPolicyLinked");
    }

    @Test(groups = {"functional", "sprint2", "policy", "healthpolicy"},
            description = "Validate Link Health Policy via Emirates ID (Manual) - Validate Read Full T&C, Close T&C, Restart Journey and Navigate to Emirates ID Screen")
    public void testReadFullTermsNavigationFlow() {
        healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(LegalTermsPage::new);

        // Open the modal before navigating into the full terms screen.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        PolicyJourneyFlow.loginAndAssertDashboard(
                healthPolicyPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");
        ReportStep.infoWithScreenshot("Health policy dashboard displayed successfully", "HealthPolicyDashboard");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");
        ReportStep.infoWithScreenshot("Health policy terms modal displayed successfully", "LegalTermsModal");

        PolicyJourneyFlow.openFullTermsScreen(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isFullTermsTitleDisplayed(),
                "Full terms title should be displayed");
        Assert.assertTrue(legalTermsPage.isAgreeButtonFullDisplayed(),
                "I Agree CTA should be displayed on the full terms screen");

        ReportStep.infoWithScreenshot("Full terms screen validated successfully", "FullTermsScreen");

        // Back arrow should return the user to the modal.
        ReportStep.info("Back arrow should return the user to the Terms of Use modal");
        PolicyJourneyFlow.returnToTermsModalFromFullTerms(legalTermsPage);

        legalTermsPage.isReadFullTermsCTADisplayed();
        ReportStep.infoWithScreenshot("Health policy terms modal restored after back navigation",
                "LegalTermsModalAfterBack");

        // Accepting full terms should take the user to the policy selection flow.
        ReportStep.info("I Agree on the full terms screen should navigate to Link Your Motor Policy");
        PolicyJourneyFlow.acceptFullTermsAndContinue(legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");
        ReportStep.infoWithScreenshot("Health policy selection screen displayed successfully", "HealthPolicySelectionScreen");

        ReportStep.infoWithScreenshot("Link Your Health Policy screen with Emirates ID reached from full terms",
                "LinkPolicyFromFullTerms");
    }

    @Test(groups = {"functional", "sprint2", "policy", "healthpolicy"},
            description = "Validate Link Health Policy via Emirates ID (Manual) - Validate Modal Close and Back Actions")
    public void linkHealthBackButton() {
        healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(LegalTermsPage::new);

        // Open the journey and accept the modal to reach policy selection.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.loginAndAssertDashboard(
                healthPolicyPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");
        ReportStep.infoWithScreenshot("Health policy dashboard displayed successfully", "HealthPolicyDashboard");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");
        ReportStep.infoWithScreenshot("Health policy terms modal displayed successfully", "LegalTermsModal");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyPage, legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");
        ReportStep.infoWithScreenshot("Health policy selection screen displayed successfully", "HealthPolicySelectionScreen");

        healthPolicyPage.clickBackButton();

        Assert.assertTrue(healthPolicyPage.isAddHealthPolicyButtonDisplayed(),
                "Add policy CTA should be displayed");
        ReportStep.infoWithScreenshot("Health policy dashboard displayed after back navigation", "HealthPolicyDashboardAfterBack");

        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");
        ReportStep.infoWithScreenshot("Health policy selection screen displayed after reopening journey",
                "HealthPolicySelectionScreenAfterReopen");

        ReportStep.infoWithScreenshot("Link Your Health Policy via Emirates ID screen displayed successfully",
                "LinkPolicyScreen");
    }

    @Test(groups = {"functionalE", "sprint2", "policyE", "healthpolicyE"},
            description = "Validate Link Health Policy via Emirates ID (Manual) - Complete flow")
    public void linkHealthFlow() {
        healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(LegalTermsPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> healthPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
                "healthPolicy");
        String emiratesID = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) healthPolicyData.get("iosEmiratesIdOption")
                : (String) healthPolicyData.get("androidEmiratesIdOption");
        String dateOfBirth = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) healthPolicyData.get("iosDateOfBirthLabel")
                : (String) healthPolicyData.get("androidDateOfBirthLabel");

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? AuthFlow.resolveRegisteredEmail(ssoData, "iosauto1")
                : AuthFlow.resolveRegisteredEmail(ssoData, "androidauto1");

        PolicyJourneyFlow.loginAndAssertDashboard(
                registeredEmail,
                healthPolicyPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");

        ReportStep.infoWithScreenshot("Dashboard displayed",
                "HealthPolicyLinked");

        // Open the health policy journey.
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");
        ReportStep.infoWithScreenshot("Health policy terms modal displayed successfully", "LegalTermsModal");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyPage, legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        ReportStep.info("Selecting Emirates ID");
        ReportStep.infoWithScreenshot("Health policy selection screen display",
                "HealthPolicyLinked");
        PolicyJourneyFlow.openEmiratesIdScreen(healthPolicyPage);

        Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(),
                "Emirates field should be displayed");

        healthPolicyPage.enterEmiratesID(emiratesID);

        ReportStep.infoWithScreenshot("Emirates ID entered",
                "HealthPolicyLinked");
        healthPolicyPage.clickHealthCardNextButton();

        Assert.assertTrue(healthPolicyPage.isDateOfBirthFieldDisplayed(),
                "Date of Birth field should be displayed");
        Assert.assertTrue(healthPolicyPage.isVerifyAndLinkDisplayed(),
                "Verify and Link button should be displayed");


        healthPolicyPage.enterDateOfBirth(dateOfBirth);
        ReportStep.infoWithScreenshot("DOB enterd",
                "HealthPolicyLinked");
        healthPolicyPage.clickVerifyAndLinkButton();

        legalTermsPage.isPolicyLinkedScreenDisplayed();
        legalTermsPage.isViewPolicyButtonDisplayed();
        legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed();

        ReportStep.infoWithScreenshot("Link Health Policy via Emirates ID (Manual) linked flow validated successfully",
                "HealthPolicyLinked");
    }

    @Test(groups = {"functionalE", "sprint2", "healthUpload"},
            description = "Validate Link Health Policy via Emirates ID (File Upload)")
    public void linkHealthFlowByUploadingFile() {
        healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(LegalTermsPage::new);

        PolicyJourneyFlow.loginAndAssertDashboard(
                healthPolicyPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");
        
        ReportStep.infoWithScreenshot("Dashboard displayed",
                "HealthPolicyLinked");

        // Open the health policy journey.
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");
        ReportStep.infoWithScreenshot("Health policy terms modal displayed successfully", "LegalTermsModal");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyPage, legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");
        ReportStep.infoWithScreenshot("Health policy selection screen displayed successfully", "HealthPolicySelectionScreen");

        ReportStep.info("Selecting Emirates ID");
        PolicyJourneyFlow.openEmiratesIdScreen(healthPolicyPage);

        Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(),
                "Emirates field should be displayed");
        ReportStep.infoWithScreenshot("Emirates ID screen displayed successfully", "HealthPolicyEmiratesIDScreen");

        // Upload a PDF from injected files.
        healthPolicyPage.clickEmiratesUpload();
        DebugUtil.pause();
        
        healthPolicyPage.selectFileFromInjectedFiles();
        ReportStep.infoWithScreenshot("Emirates ID file uploaded successfully", "HealthPolicyFileUploaded");

        Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(),
                "Emirates field should be displayed");

        healthPolicyPage.clickHealthCardNextButton();

        Assert.assertTrue(healthPolicyPage.isDateOfBirthFieldDisplayed(),
                "Date of Birth field should be displayed");
        Assert.assertTrue(healthPolicyPage.isVerifyAndLinkDisplayed(),
                "Verify and Link button should be displayed");
        ReportStep.infoWithScreenshot("Health policy verification screen displayed successfully", "HealthPolicyVerificationScreen");

        ReportStep.infoWithScreenshot("Link Health Policy via Emirates ID (File Upload) flow validated successfully",
                "HealthPolicyLinked");
    }
}
