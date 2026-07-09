package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.flows.PolicyJourneyFlow;
import framework.media.MediaPreparer;
import framework.pages.HealthPolicyEmiratesIDPage;
import framework.pages.MotorPolicyPage;
import framework.utils.DebugUtil;
import framework.utils.PageSourceValueUtils;
import framework.reports.ReportStep;
import framework.utils.DataReader;
import org.testng.Assert;
import org.testng.annotations.Test;


import java.util.Map;

public class HealthPolicyEmiratesIDTest extends BaseTest {

    private HealthPolicyEmiratesIDPage healthPolicyEmiratesIDPage;
    private MotorPolicyPage legalTermsPage;

       //@Override
       //protected void prepareTestMedia() {
        //       MediaPreparer.upload(
        //     DataReader.get("data/healthImage.json", "self.file"), 
        //        DataReader.get("data/healthPdf.json", "selfEID.file"),
        //        DataReader.get("data/healthImage.json", "selfMulkiya.file"));

        //}


    @Test(groups = {"functional", "sprint222", "policy", "healthpolicy"},
            description = "Link Health Policy via Emirates ID (Manual) - Validate T&C Modal Display, Agree and Navigation ")
    public void testHealthPolicyLinkFlow() {
        healthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        // @SuppressWarnings("unchecked")
        // Map<String, Object> validationMessages = (Map<String, Object>) ssoData.get("validationMessages");

        PolicyJourneyFlow.loginAndAssertDashboard(
                healthPolicyEmiratesIDPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyEmiratesIDPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");

        // Open the health policy journey from the dashboard.
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyEmiratesIDPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                "Read Full Terms & Conditions CTA should be displayed on the modal");

        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

        // Close the modal and ensure the dashboard is still reachable.
        ReportStep.info("Closing the modal should dismiss it and allow reopening from the dashboard");
        legalTermsPage.clickCloseButton();

        //wait ---------------- /////.  

        ReportStep.infoWithScreenshot("Dashboard screen appears", "LegalTermsModal");

        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyEmiratesIDPage, legalTermsPage);
        
        
        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");

        // Accept the modal to continue to the policy selection screen.
        ReportStep.info("Accepting the modal should continue to Link Your Health Policy");
        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyEmiratesIDPage, legalTermsPage);

        Assert.assertTrue(healthPolicyEmiratesIDPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        ReportStep.info("Selecting Emirates ID");
        PolicyJourneyFlow.openEmiratesIdScreen(healthPolicyEmiratesIDPage);

        Assert.assertTrue(healthPolicyEmiratesIDPage.isEmiratedIDDisplayed(),
                "Emirates ID field should be displayed");

        ReportStep.infoWithScreenshot(
                "Health Policy with Emirates ID - term modal and navigation validated successfully",
                "HealthPolicyLinked");
    }

    @Test(groups = {"functional", "sprint2", "policy", "healthpolicy"},
            description = "Link Health Policy via Emirates ID (Manual)  - Validate Read Full T&C and Back Navigation")
    public void testReadFullTermsNavigationFlow() {
        healthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

        // Open the modal before navigating into the full terms screen.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        PolicyJourneyFlow.loginAndAssertDashboard(
                healthPolicyEmiratesIDPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyEmiratesIDPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyEmiratesIDPage, legalTermsPage);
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

        Assert.assertTrue(healthPolicyEmiratesIDPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        ReportStep.infoWithScreenshot("Link Your Health Policy screen with Emirates ID reached from full terms",
                "LinkPolicyFromFullTerms");
    }

    @Test(groups = {"functional", "sprint2", "policy", "healthpolicy"},
            description = "Link Health Policy via Emirates ID (Manual)  - Validate T&C Close and Back Actions")
    public void linkHealthBackButton() {
        healthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

        // Open the journey and accept the modal to reach policy selection.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.loginAndAssertDashboard(
                healthPolicyEmiratesIDPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyEmiratesIDPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyEmiratesIDPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyEmiratesIDPage, legalTermsPage);

        Assert.assertTrue(healthPolicyEmiratesIDPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        healthPolicyEmiratesIDPage.clickBackButton();

        Assert.assertTrue(healthPolicyEmiratesIDPage.isAddHealthPolicyButtonDisplayed(),
                "Add policy CTA should be displayed");

        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyEmiratesIDPage, legalTermsPage);

        Assert.assertTrue(healthPolicyEmiratesIDPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        ReportStep.infoWithScreenshot("Link Your Health Policy via Emirates ID screen displayed successfully",
                "EmiratesFinalScreenValidated");
    }

    @Test(groups = {"functionalE", "sprint2", "policyE", "healthpolicyE"},
            description = "Link Health Policy via Emirates ID (Manual) - Validate sucessful linking of Health Card Policy") 
                public void linkHealthFlow() {
        healthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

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
                healthPolicyEmiratesIDPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyEmiratesIDPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");

        ReportStep.infoWithScreenshot("Dashboard displayed",
                "EmiratesDashboardd");

        // Open the health policy journey.
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyEmiratesIDPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "EmmiratesLegalTermsModal");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyEmiratesIDPage, legalTermsPage);

        Assert.assertTrue(healthPolicyEmiratesIDPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");

        ReportStep.info("Selecting Emirates ID");
        ReportStep.infoWithScreenshot("Health policy selection screen display",
                "EmiratesOptionSelectt");
        PolicyJourneyFlow.openEmiratesIdScreen(healthPolicyEmiratesIDPage);

        Assert.assertTrue(healthPolicyEmiratesIDPage.isEmiratedIDDisplayed(),
                "Emirates field should be displayed");

        healthPolicyEmiratesIDPage.enterEmiratesID(emiratesID);

        ReportStep.infoWithScreenshot("Emirates ID entered",
                "EmiratedIdEnteredd");
        healthPolicyEmiratesIDPage.clickHealthCardNextButton();

        Assert.assertTrue(healthPolicyEmiratesIDPage.isDateOfBirthFieldDisplayed(),
                "Date of Birth field should be displayed");
        Assert.assertTrue(healthPolicyEmiratesIDPage.isVerifyAndLinkDisplayed(),
                "Verify and Link button should be displayed");


        healthPolicyEmiratesIDPage.enterDateOfBirth(dateOfBirth);
        ReportStep.infoWithScreenshot("DOB enterd",
                "EmiratesDOB");
        healthPolicyEmiratesIDPage.clickVerifyAndLinkButton();

        legalTermsPage.isPolicyLinkedScreenDisplayed();
        legalTermsPage.isViewPolicyButtonDisplayed();
        legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed();

        legalTermsPage.clickBackToHomePolicyLinkedButton();
        legalTermsPage.isHealthDashboardDisplayed();

        ReportStep.info("Dashboard page open after linking of policy");

        ReportStep.infoWithScreenshot(
                    "Dashboard page open after succefully linked of health policy",
                    "EDashboardLinkPolicyScreenn");

        legalTermsPage.clickHealthDashboard();
        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");

        ReportStep.infoWithScreenshot(
                    "Agree T&C",
                    "ELinkPolicyScreennTC");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyEmiratesIDPage, legalTermsPage);

        legalTermsPage.isHealthCardNumberFetchDisplayed();

        ReportStep.infoWithScreenshot(
                    "Health policy details displayed",
                    "EViewPolicyScreenn");


        String actualEmiratesId =
        healthPolicyEmiratesIDPage.getDashboardEmiratesIdFromPageSource();
        String expectedEmiratesId = (String) ssoData.get("emiratesID");

        ReportStep.info("Fetched Emirates ID from page source: " + actualEmiratesId);
        ReportStep.info("Expected Emirates ID from JSON: " + expectedEmiratesId);

        Assert.assertEquals(
        PageSourceValueUtils.normalizeDigits(actualEmiratesId),
        PageSourceValueUtils.normalizeDigits(expectedEmiratesId),
        "Dashboard Emirates ID should match the JSON value");

        ReportStep.info("Dashboard Emirates ID matched the JSON value");

        ReportStep.infoWithScreenshot("Link Health Policy via Emirates ID (Manual) linked flow validated successfully",
                "EmiratesPolicyLinked");
    }
<<<<<<< HEAD
=======

    @Test(groups = {"functionalEND", "sprint2", "uploadFEmirates"},
            description = "Link Health Policy via Emirates ID (OCR File) - Validate sucessful linking of Health Card Policy")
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
        DebugUtil.pause();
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

    @Test(groups = {"functionalE", "sprint2", "uploadIEmirates"},
            description = "Link Health Policy via Emirates ID (OCR Image) - Validate sucessful linking of Health Card Policy")
    public void linkHealthFlowByUploadingImage() {


         healthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

             @SuppressWarnings("unchecked")
        Map<String, Object> healthPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
                "healthPolicy");
        String emiratesID = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) healthPolicyData.get("androidEmiratesIdImage")
                : (String) healthPolicyData.get("androidEmiratesIdImage");
        String healthCardNumber = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) healthPolicyData.get("androidHealthCardNumberImage")
                : (String) healthPolicyData.get("androidHealthCardNumberImage");

         @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? AuthFlow.resolveRegisteredEmail(ssoData, "iosauto1")
                : AuthFlow.resolveRegisteredEmail(ssoData, "androidauto5");

        PolicyJourneyFlow.loginAndAssertDashboard(
                registeredEmail,
                healthPolicyEmiratesIDPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyEmiratesIDPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");
        ReportStep.infoWithScreenshot("Dashboard displayed",
                "UploadDashboardPageImage");

        // Open the health policy journey.
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyEmiratesIDPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "UploadLegalTermsModalImage");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyEmiratesIDPage, legalTermsPage);

        Assert.assertTrue(healthPolicyEmiratesIDPage.isEmiratesIdOptionDisplayed(),
                "Emirates ID option should be displayed");
        
        ReportStep.infoWithScreenshot("Emirates Options visible", "UploadEmiratesIDImage");

        ReportStep.info("Selecting Emirates ID");
        PolicyJourneyFlow.openEmiratesIdScreen(healthPolicyEmiratesIDPage);

        Assert.assertTrue(healthPolicyEmiratesIDPage.isEmiratedIDDisplayed(),
                "Emirates field should be displayed");
        
        ReportStep.infoWithScreenshot("Emirates Id ", "UploadEmiratesIDOCRImage");

        // Upload a Image from injected Images.
        healthPolicyEmiratesIDPage.clickEmiratesUpload();

        ReportStep.infoWithScreenshot("Upload option", "UploadEmiratesOptionsImage");
        
        
         PolicyJourneyFlow.selectImageFromInjectedImages(
                healthPolicyEmiratesIDPage,
                "UploadEmiratesOptionsImage");

        Assert.assertTrue(healthPolicyEmiratesIDPage.isEmiratedIDDisplayed(),
                "Emirates field should be displayed");
        
        ReportStep.infoWithScreenshot("Upload succesfully", "UploadEmiratesSuccesfullyImage");

        healthPolicyEmiratesIDPage.clickHealthCardNextButton();

        Assert.assertTrue(healthPolicyEmiratesIDPage.isDateOfBirthFieldDisplayed(),
                "Date of Birth field should be displayed");
        Assert.assertTrue(healthPolicyEmiratesIDPage.isVerifyAndLinkDisplayed(),
                "Verify and Link button should be displayed");
        
        ReportStep.infoWithScreenshot("Upload Date is visble", "UploadEmiratesDOBImage");

        healthPolicyEmiratesIDPage.clickVerifyAndLinkButton();

        legalTermsPage.isPolicyLinkedScreenDisplayed();
        legalTermsPage.isViewPolicyButtonDisplayed();
        legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed();

          ReportStep.infoWithScreenshot("Link Health Policy via Emirates ID (Image Upload) flow validated successfully",
                "HealthPolicyLinkedEmiratesUploadImage");

        legalTermsPage.clickBackToHomePolicyLinkedButton();
        legalTermsPage.isHealthDashboardDisplayed();

        ReportStep.info("Dashboard page open after linking of policy");

        ReportStep.infoWithScreenshot(
                    "Dashboard page open after succefully linked of health policy",
                    "EDashboardLinkPolicyScreenImage");

        legalTermsPage.clickHealthDashboard();
        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");

        ReportStep.infoWithScreenshot(
                    "Agree T&C",
                    "ELinkPolicyScreennTCImage");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyEmiratesIDPage, legalTermsPage);

        legalTermsPage.isHealthCardNumberFetchDisplayed();

        ReportStep.infoWithScreenshot(
                    "Health policy details displayed",
                    "EViewPolicyScreenImage");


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
                "EmiratesPolicyLinkedImage");

    }
>>>>>>> develop
}
