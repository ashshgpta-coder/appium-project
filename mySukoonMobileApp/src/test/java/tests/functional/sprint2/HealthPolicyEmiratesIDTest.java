package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.flows.PolicyJourneyFlow;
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

    @Override
    protected void prepareTestMedia() {
        // Prepare media used by the upload flows.
        MediaPreparer.prepareImage(
                DataReader.get("data/healthImage.json", "self.file"));
        MediaPreparer.prepareFile(
                DataReader.get("data/healthPdf.json", "self.file"));
    }

    @Test(groups = {"functional", "sprint2", "policy", "healthpolicy"},
            description = "Link Health Policy Emirates ID (Manual) - Validate Terms Modal Display and Navigation")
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

        // Open the health policy journey from the dashboard.
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                "Read Full Terms & Conditions CTA should be displayed on the modal");

        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

        // Close the modal and ensure the dashboard is still reachable.
        ReportStep.info("Closing the modal should dismiss it and allow reopening from the dashboard");
        legalTermsPage.clickCloseButton();

        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);

        // Accept the modal to continue to the policy selection screen.
        ReportStep.info("Accepting the modal should continue to Link Your Health Policy");
        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyPage, legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        ReportStep.info("Selecting Emirates ID");
        PolicyJourneyFlow.openEmiratesIdScreen(healthPolicyPage);

        Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(),
                "Emirates ID field should be displayed");

        ReportStep.infoWithScreenshot(
                "Health Policy with Emirates ID - term modal and navigation validated successfully",
                "HealthPolicyLinked");
    }

    @Test(groups = {"functional", "sprint2", "policy", "healthpolicy"},
            description = "Link Health Policy Emirates ID (Manual) - Validate Read Full Terms Full Screen and Back Navigation")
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
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");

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

        // Accepting full terms should take the user to the policy selection flow.
        ReportStep.info("I Agree on the full terms screen should navigate to Link Your Motor Policy");
        PolicyJourneyFlow.acceptFullTermsAndContinue(legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        ReportStep.infoWithScreenshot("Link Your Health Policy screen with Emirates ID reached from full terms",
                "LinkPolicyFromFullTerms");
    }

    @Test(groups = {"functional", "sprint2", "policy", "healthpolicy"},
            description = "Link Health Policy Emirates ID (Manual)  - Validate Modal Close and Back Actions")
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
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyPage, legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        healthPolicyPage.clickBackButton();

        Assert.assertTrue(healthPolicyPage.isAddHealthPolicyButtonDisplayed(),
                "Add policy CTA should be displayed");

        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        ReportStep.infoWithScreenshot("Link Your Health Policy screen displayed successfully",
                "LinkPolicyScreen");
    }

    @Test(groups = {"functionalE", "sprint2", "policyE", "healthpolicyE"},
            description = "Link Health Policy Emirates ID (Manual) - Complete Flow")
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

        // Open the health policy journey.
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyPage, legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        ReportStep.info("Selecting Emirates ID");
        PolicyJourneyFlow.openEmiratesIdScreen(healthPolicyPage);

        Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(),
                "Emirates field should be displayed");

        healthPolicyPage.enterEmiratesID(emiratesID);
        healthPolicyPage.clickHealthCardNextButton();

        Assert.assertTrue(healthPolicyPage.isDateOfBirthFieldDisplayed(),
                "Date of Birth field should be displayed");
        Assert.assertTrue(healthPolicyPage.isVerifyAndLinkDisplayed(),
                "Verify and Link button should be displayed");

        healthPolicyPage.enterDateOfBirth(dateOfBirth);
        healthPolicyPage.clickVerifyAndLinkButton();

        legalTermsPage.isPolicyLinkedScreenDisplayed();
        legalTermsPage.isViewPolicyButtonDisplayed();
        legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed();

        ReportStep.infoWithScreenshot("Link Health Policy Emirates ID (Manual) linked flow validated successfully",
                "HealthPolicyLinked");
    }

    @Test(groups = {"functionalE", "sprint2", "healthUploadPdf"},
            description = "Link Health Policy Emirates ID (File Upload)")
    public void linkHealthFlowByUploadingFile() {
        healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(LegalTermsPage::new);

        PolicyJourneyFlow.loginAndAssertDashboard(
                healthPolicyPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");

        // Open the health policy journey.
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyPage, legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        ReportStep.info("Selecting Emirates ID");
        PolicyJourneyFlow.openEmiratesIdScreen(healthPolicyPage);

        Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(),
                "Emirates field should be displayed");

        // Upload a PDF from injected files.
        healthPolicyPage.clickEmiratesUpload();
        healthPolicyPage.selectFileFromInjectedFiles();

        Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(),
                "Emirates field should be displayed");

        healthPolicyPage.clickHealthCardNextButton();

        Assert.assertTrue(healthPolicyPage.isDateOfBirthFieldDisplayed(),
                "Date of Birth field should be displayed");
        Assert.assertTrue(healthPolicyPage.isVerifyAndLinkDisplayed(),
                "Verify and Link button should be displayed");

        ReportStep.infoWithScreenshot("Link Health Policy Emirates ID (File Upload) flow validated successfully",
                "HealthPolicyLinked");
    }

    @Test(groups = {"functionala", "sprint2", "healthUploadImage"},
            description = "Link Health Policy Emirates ID (Image Upload)")
    public void linkHealthFlowByUploadingImage() {
        healthPolicyPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(LegalTermsPage::new);

        PolicyJourneyFlow.loginAndAssertDashboard(
                healthPolicyPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");

        // Open the health policy journey.
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyPage, legalTermsPage);

        Assert.assertTrue(healthPolicyPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        ReportStep.info("Selecting Emirates ID");
        PolicyJourneyFlow.openEmiratesIdScreen(healthPolicyPage);

        Assert.assertTrue(healthPolicyPage.isEmiratedIDDisplayed(),
                "Emirates field should be displayed");

        // Upload an image and walk through the scan confirmation flow.
        healthPolicyPage.clickEmiratesUpload();
        healthPolicyPage.selectImageFromInjectedFiles();
        healthPolicyPage.clickHealthCardNextButton();

        Assert.assertTrue(healthPolicyPage.isDateOfBirthFieldDisplayed(),
                "Date of Birth field should be displayed");
        Assert.assertTrue(healthPolicyPage.isVerifyAndLinkDisplayed(),
                "Verify and Link button should be displayed");

        ReportStep.infoWithScreenshot("Link Health Policy Emirates ID (Image Upload) flow validated successfully",
                "HealthPolicyLinked");
    }
}
