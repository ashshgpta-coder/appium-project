package tests.functional.OCR;

import java.util.Map;
import org.testng.annotations.Test;
import data.DataLoader;
import framework.flows.AuthFlow;
import framework.flows.PolicyJourneyFlow;
import framework.pages.HealthPolicyEmiratesIDPage;
import framework.pages.MotorPolicyPage;
import framework.reports.ReportStep;
import framework.utils.PageSourceValueUtils;
import framework.base.BaseTest;
import framework.media.MediaPreparer;
import framework.utils.DebugUtil;
import framework.utils.DataReader;
import org.testng.Assert;

public class HealthEIDPDF extends BaseTest {


    private HealthPolicyEmiratesIDPage healthPolicyEmiratesIDPage;
    private MotorPolicyPage legalTermsPage;

      @Override
       protected void prepareTestMedia() {
            MediaPreparer.upload(
            DataReader.get("data/healthPdf.json", "selfEID.file"));
     }

    @Test(groups = {"functionalE", "sprint2", "uploadFEmirates","uploady"},
            description = "Link Health Policy via Emirates ID (OCR File) - Validate sucessful linking of Health Card Policy via PDF")
    public void linkHealthFlowByUploadingFile() {

        healthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

         @SuppressWarnings("unchecked")
        Map<String, Object> healthPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
                "healthPolicy");
        String emiratesID = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) healthPolicyData.get("androidEmiratesIdFile")
                : (String) healthPolicyData.get("androidEmiratesIdFile");
        String healthCardNumber = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) healthPolicyData.get("androidHealthCardNumberFile")
                : (String) healthPolicyData.get("androidHealthCardNumberFile");


        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? AuthFlow.resolveRegisteredEmail(ssoData, "androidauto4")
                : AuthFlow.resolveRegisteredEmail(ssoData, "androidauto4");

        PolicyJourneyFlow.loginAndAssertDashboard(
                registeredEmail,
                healthPolicyEmiratesIDPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyEmiratesIDPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");
        
        ReportStep.infoWithScreenshot("Dashboard displayed",
                "Upload-DashboardPage");

        // Open the health policy journey.
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyEmiratesIDPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "UploadLegalTermsModal");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyEmiratesIDPage, legalTermsPage);

        Assert.assertTrue(healthPolicyEmiratesIDPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");
        
        ReportStep.infoWithScreenshot("Emirates Options visible", "UploadEmiratesID");

        ReportStep.info("Selecting Emirates ID");
        PolicyJourneyFlow.openEmiratesIdScreen(healthPolicyEmiratesIDPage);

        Assert.assertTrue(healthPolicyEmiratesIDPage.isEmiratedIDDisplayed(),
                "Emirates field should be displayed");
        
        ReportStep.infoWithScreenshot("Emirates Id ", "UploadEmiratesIDOCR");

        // Upload a PDF from injected files.
        healthPolicyEmiratesIDPage.clickEmiratesUpload();
        PolicyJourneyFlow.selectFileFromInjectedFiles(
                healthPolicyEmiratesIDPage,
                "UploadEmiratesOptionsImage");

        ReportStep.infoWithScreenshot("Upload succesfully", "UploadEmiratesSuccesfullyFile");



        Assert.assertTrue(healthPolicyEmiratesIDPage.isHealthCardNextButtonDisplayed(),
                "NEXT button should be displayed");

        healthPolicyEmiratesIDPage.clickHealthCardNextButton();

        Assert.assertTrue(healthPolicyEmiratesIDPage.isDateOfBirthFieldDisplayed(),
                "Date of Birth field should be displayed");
        Assert.assertTrue(healthPolicyEmiratesIDPage.isVerifyAndLinkDisplayed(),
                "Verify and Link button should be displayed");
        
        ReportStep.infoWithScreenshot("Upload Date is visble", "UploadEmiratesDOB");

        healthPolicyEmiratesIDPage.clickVerifyAndLinkButton();

        legalTermsPage.isPolicyLinkedScreenDisplayed();
        legalTermsPage.isViewPolicyButtonDisplayed();
        legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed();

          ReportStep.infoWithScreenshot("Link Health Policy via Emirates ID (File Upload) flow validated successfully",
                "HealthPolicyLinkedEmiratesUploadFile");

        legalTermsPage.clickBackToHomePolicyLinkedButton();
        legalTermsPage.isHealthDashboardDisplayed();

        ReportStep.info("Dashboard page open after linking of policy");

        ReportStep.infoWithScreenshot(
                    "Dashboard page open after succefully linked of health policy",
                    "EDashboardLinkPolicyScreenFile");

        legalTermsPage.clickHealthDashboard();
        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");

        ReportStep.infoWithScreenshot(
                    "Agree T&C",
                    "ELinkPolicyScreennTCFile");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyEmiratesIDPage, legalTermsPage);

        legalTermsPage.isHealthCardNumberFetchDisplayed();

        ReportStep.infoWithScreenshot(
                    "Health policy details displayed",
                    "EViewPolicyScreenFile");


        String actualEmiratesId =
        healthPolicyEmiratesIDPage.getDashboardEmiratesIdFromPageSource();
        String expectedEmiratesId = (String) ssoData.get("emiratesID");

        ReportStep.info("Fetched Emirates ID from page source: " + actualEmiratesId);
        ReportStep.info("Expected Emirates ID from JSON: " + emiratesID);

        Assert.assertEquals(
        PageSourceValueUtils.normalizeDigits(actualEmiratesId),
        PageSourceValueUtils.normalizeDigits(emiratesID),
        "Dashboard Emirates ID should match the JSON value");

        ReportStep.info("Dashboard Emirates ID matched the JSON value");

        ReportStep.infoWithScreenshot("Link Health Policy via Emirates ID (Manual) linked flow validated successfully",
                "EmiratesPolicyLinkedFile");
   
    }

    
}
