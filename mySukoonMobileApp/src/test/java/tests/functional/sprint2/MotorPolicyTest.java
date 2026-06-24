package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.flows.PolicyJourneyFlow;
import framework.media.MediaPreparer;
import framework.pages.HealthCardNumberPage;
import framework.pages.HealthPolicyEmiratesIDPage;
import framework.pages.MotorPolicyPage;
import framework.reports.ReportStep;
import framework.utils.DataReader;
import framework.utils.PageSourceValueUtils;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class MotorPolicyTest extends BaseTest {

    private MotorPolicyPage legalTermsPage;
    private HealthCardNumberPage healthCardNumberPage;
    private HealthPolicyEmiratesIDPage healthPolicyEmiratesIDPage;


        // @Override
//     protected void prepareTestMedia() {
        //    MediaPreparer.prepareImage(
        //    DataReader.get("data/healthImage.json", "selfMulkiya.file"));
        //    MediaPreparer.prepareFile(
        //    DataReader.get("data/healthPdf.json", "selfMulkiya.file"));
// }
 

    @Test(groups = {"functional", "sprint2", "policy", "motorpolicy"},
            description = "Link Motor Policy via Mulkiya (Manual) - Validate T&C Modal Display, Agree and Navigation ")
    public void testTermsModalDisplayAndNavigation() {
        legalTermsPage = createPage(MotorPolicyPage::new);
        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        @SuppressWarnings("unchecked")
        Map<String, Object> validationMessages = (Map<String, Object>) ssoData.get("validationMessages");

        PolicyJourneyFlow.loginAndOpenJourney(
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard",
                () -> PolicyJourneyFlow.openMotorPolicyJourney(legalTermsPage));
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed successfully", "MotorPolicyDashboard");

        ReportStep.info("Tapping Add Motor Policy should open the Terms of Use modal immediately");

        ReportStep.infoWithScreenshot("Motor policy terms modal displayed successfully", "MotorPolicyTermsModal");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                "Read Full Terms & Conditions CTA should be displayed on the modal");

        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");
       

        ReportStep.info("Closing the modal should dismiss it and allow reopening from the dashboard");
        legalTermsPage.clickCloseButton();

        Assert.assertTrue(legalTermsPage.isDashboardDisplayed(),
                (String) validationMessages.get("dashboardDisplayed"));
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed after closing modal", "MotorPolicyDashboardAfterClose");

        PolicyJourneyFlow.openMotorPolicyJourney(legalTermsPage);
        ReportStep.infoWithScreenshot("Motor policy terms modal reopened successfully", "MotorPolicyTermsModalReopened");

        // Accepting the modal should continue to the link policy screen.
        ReportStep.info("Accepting the modal should continue to Link Your Motor Policy");
        PolicyJourneyFlow.acceptMotorPolicyTerms(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");
        ReportStep.infoWithScreenshot("Motor policy link screen displayed successfully", "MotorPolicyLinkScreen");

        ReportStep.infoWithScreenshot("Link Your Motor Policy (Manual) screen displayed successfully",
                "LinkPolicyScreen");
    }

    @Test(groups = {"functional", "sprint2", "policy", "motorpolicy"},
            description = "Link Motor Policy via Mulkiya (Manual)  - Validate Read Full T&C and Back Navigation")
    public void testReadFullTermsNavigationFlow() {
        legalTermsPage = createPage(MotorPolicyPage::new);
        // Open the modal and move into the full terms screen.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        PolicyJourneyFlow.loginAndOpenJourney(
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard",
                () -> PolicyJourneyFlow.openMotorPolicyJourney(legalTermsPage));
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed successfully", "MotorPolicyDashboard");
        ReportStep.infoWithScreenshot("Motor policy terms modal displayed successfully", "MotorPolicyTermsModal");
        PolicyJourneyFlow.openFullTermsScreen(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isBackArrowDisplayed(),
                "Back arrow should be displayed on the full terms screen");
        Assert.assertTrue(legalTermsPage.isAgreeButtonFullDisplayed(),
                "I Agree CTA should be displayed on the full terms screen");

        ReportStep.infoWithScreenshot("Full terms screen validated successfully", "FullTermsScreen");

        // Back arrow should return the user to the modal.
        ReportStep.info("Back arrow should return the user to the Terms of Use modal");
        PolicyJourneyFlow.returnToTermsModalFromFullTerms(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                "Read Full Terms & Conditions CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Motor policy terms modal restored after back navigation",
                "MotorPolicyTermsModalAfterBack");

        // Accepting full terms should navigate to the policy screen.
        ReportStep.info("I Agree on the full terms screen should navigate to Link Your Motor Policy");
        PolicyJourneyFlow.acceptFullTermsAndContinue(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy screen should be displayed after accepting full terms");
        ReportStep.infoWithScreenshot("Motor policy link screen displayed from full terms", "MotorPolicyLinkFromFullTerms");

        ReportStep.infoWithScreenshot("Link Your Motor Policy screen reached from full terms",
                "LinkPolicyFromFullTerms");
    }

    @Test(groups = {"functional", "sprint2", "policy", "motorpolicy"},
            description = "Link Motor Policy via Mulkiya (Manual)  - Validate T&C Close and Back Actions")
    public void linkMotorBackButton() {
        legalTermsPage = createPage(MotorPolicyPage::new);
        // Open the modal and accept it to reach the policy screen.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        PolicyJourneyFlow.loginAndOpenJourney(
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard",
                () -> PolicyJourneyFlow.openMotorPolicyJourneyAndAcceptTerms(legalTermsPage));
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed successfully", "MotorPolicyDashboard");
        ReportStep.infoWithScreenshot("Motor policy terms modal accepted successfully", "MotorPolicyTermsModalAccepted");

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");
        ReportStep.infoWithScreenshot("Motor policy link screen displayed successfully", "MotorPolicyLinkScreen");

        legalTermsPage.clickBackButton();

        Assert.assertTrue(legalTermsPage.isAddMotorPolicyButtonDisplayed(),
                "Add Motor Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed after back navigation", "MotorPolicyDashboardAfterBack");
        
        legalTermsPage.clickAddMotorPolicyButton();


        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");
        ReportStep.infoWithScreenshot("Motor policy link screen displayed after reopening journey", "MotorPolicyLinkScreenAfterReopen");

        ReportStep.infoWithScreenshot("Link Your Motor Policy screen displayed successfully",
                "LinkPolicyScreen");
    }

    @Test(groups = {"functionalE", "sprint2", "policyE", "motorpolicyE"},
            description = "Link Motor Policy via Mulkiya (Manual) - Validate sucessful linking of Motor Policy") 
    public void linkMotorFlow() {
        legalTermsPage = createPage(MotorPolicyPage::new);
        healthCardNumberPage = createPage(HealthCardNumberPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");

        String trafficCardNumber = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) ssoData.get("iosTrafficCardNumber")
                : (String) ssoData.get("androidTrafficCardNumber");
        String chassisNumber = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) ssoData.get("iosChassisNumber")
                : (String) ssoData.get("androidChassisNumber");

        String registeredEmail = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? AuthFlow.resolveRegisteredEmail(ssoData, "iosauto3")
                : AuthFlow.resolveRegisteredEmail(ssoData, "androidauto3");

        // Open the journey and accept the modal.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        PolicyJourneyFlow.loginAndOpenJourney(
                registeredEmail,
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard",
                () -> PolicyJourneyFlow.openMotorPolicyJourneyAndAcceptTerms(legalTermsPage));
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed successfully", "MotorPolicyDashboard");

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");
        ReportStep.infoWithScreenshot("Motor policy link screen displayed successfully", "MotorPolicyLinkScreen");

        // Enter the first step and continue.
        legalTermsPage.enterTrafficCardNumber(trafficCardNumber);
        ReportStep.infoWithScreenshot("Traffic card number entered", "MotorPolicyTrafficCardEntered");
        legalTermsPage.clickNextButton();
        ReportStep.infoWithScreenshot("Motor policy chassis input screen displayed successfully", "MotorPolicyChassisScreen");

        legalTermsPage.clickLinkPolicy();
        healthCardNumberPage.closeIOSKeyboard();
        BaseTest.getDriver().navigate().back();
        legalTermsPage.clickChassisfield();

        legalTermsPage.enterChasisNumber(chassisNumber);
        ReportStep.infoWithScreenshot("Chassis number entered", "MotorPolicyChassisEntered");
        legalTermsPage.clickVerifyandLinkButton();

        Assert.assertTrue(legalTermsPage.isPolicyLinkedScreenDisplayed(),
                "Policy linked screen should be displayed");
        Assert.assertTrue(legalTermsPage.isViewPolicyButtonDisplayed(),
                "View Policy button should be displayed");
        Assert.assertTrue(legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed(),
                "Back to Home button should be displayed");

        legalTermsPage.clickBackToHomePolicyLinkedButton();
        Assert.assertTrue(legalTermsPage.isMotorDashboardDisplayed(),
                "Dashboard page open after linking of policy");
        ReportStep.info("Dashboard page open after linking of policy");

        legalTermsPage.clickMotorDashboard();
        Assert.assertTrue(legalTermsPage.isMotorPolicyNumberFetchDisplayed(),
                "Motor policy number should be displayed on the dashboard");

        assertDashboardMotorPolicyNumberMatchesJson(
                getMotorPolicyNumberFromJson(ssoData, getMotorPolicyNumberKeyForJourney("manual")));

        ReportStep.infoWithScreenshot("Policy Linked screen displayed successfully",
                    "LinkPolicyScreen");
        }

 @Test(groups = {"functionalE", "sprint2", "motorUpload", "uploadFMotor"},
            description = "Link Motor Policy via Mulkiya (OCR File) - Validate sucessful linking of Health Card Policy")
    public void linkMotorFlowByUploadingFile() {

        legalTermsPage = createPage(MotorPolicyPage::new);
        healthCardNumberPage = createPage(HealthCardNumberPage::new);
        healthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");

        String trafficCardNumber = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) ssoData.get("iosTrafficCardNumber")
                : (String) ssoData.get("androidTrafficCardNumber");
        String chassisNumber = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) ssoData.get("iosChassisNumber")
                : (String) ssoData.get("androidChassisNumber");

        String registeredEmail = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? AuthFlow.resolveRegisteredEmail(ssoData, "iosauto3")
                : AuthFlow.resolveRegisteredEmail(ssoData, "androidauto1");

        // Open the journey and accept the modal.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        PolicyJourneyFlow.loginAndOpenJourney(
                registeredEmail,
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard",
                () -> PolicyJourneyFlow.openMotorPolicyJourneyAndAcceptTerms(legalTermsPage));
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed successfully", "MotorPolicyDashboardFile");

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");
        ReportStep.infoWithScreenshot("Motor policy link screen displayed successfully", "MotorPolicyLinkScreenFile");

        // Enter the first step and continue.

        healthPolicyEmiratesIDPage.clickMotorUpload();
        PolicyJourneyFlow.selectFileFromInjectedFiles(
                healthPolicyEmiratesIDPage,
                "UploadMotorOptionsFile",
                PolicyJourneyFlow.IOS_MOTOR_UPLOAD_PREFIX);

        ReportStep.infoWithScreenshot("Upload succesfully", "UploadMotorSuccesfullyFile");

       Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");
        
        
        legalTermsPage.clickNextButton();

        healthCardNumberPage.closeIOSKeyboard();

        legalTermsPage.clickLinkPolicy();

        
        ReportStep.infoWithScreenshot("Chassis number entered", "MotorPolicyChassisEnteredFile");
        legalTermsPage.clickVerifyandLinkButton();

        Assert.assertTrue(legalTermsPage.isPolicyLinkedScreenDisplayed(),
                "Policy linked screen should be displayed");
        Assert.assertTrue(legalTermsPage.isViewPolicyButtonDisplayed(),
                "View Policy button should be displayed");
        Assert.assertTrue(legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed(),
                "Back to Home button should be displayed");

        ReportStep.infoWithScreenshot("Policy Link Successfullyy", "MotorPolicyLinkedFile");

        legalTermsPage.clickBackToHomePolicyLinkedButton();
        Assert.assertTrue(legalTermsPage.isMotorDashboardDisplayed(),
                "Dashboard page open after linking of policy");
        ReportStep.info("Dashboard page open after linking of policy");

        ReportStep.infoWithScreenshot("Dashboard Policy Link Successfullyy", "MotorPolicyDashboardLinkedFile");

        legalTermsPage.clickMotorDashboard();
        Assert.assertTrue(legalTermsPage.isMotorPolicyNumberFetchDisplayed(),
                "Motor policy number should be displayed on the dashboard");

        assertDashboardMotorPolicyNumberMatchesJson(
                getMotorPolicyNumberFromJson(ssoData, getMotorPolicyNumberKeyForJourney("file")));

        ReportStep.infoWithScreenshot("Policy Linked screen displayed successfully",
                    "LinkPolicyScreenFile");
        }


    @Test(groups = {"functionalE", "sprint2", "uploadIMotor"},
            description = "Link Motor Policy via Mulkiya (OCR Image) - Validate sucessful linking of Health Card Policy")
    public void linkMotorFlowByUploadingImage() {

       legalTermsPage = createPage(MotorPolicyPage::new);
        healthCardNumberPage = createPage(HealthCardNumberPage::new);
        healthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");

        String trafficCardNumber = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) ssoData.get("iosTrafficCardNumber")
                : (String) ssoData.get("androidTrafficCardNumber");
        String chassisNumber = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) ssoData.get("iosChassisNumber")
                : (String) ssoData.get("androidChassisNumber");

        String registeredEmail = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? AuthFlow.resolveRegisteredEmail(ssoData, "iosauto3")
                : AuthFlow.resolveRegisteredEmail(ssoData, "androidauto6");

        // Open the journey and accept the modal.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        PolicyJourneyFlow.loginAndOpenJourney(
                registeredEmail,
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard",
                () -> PolicyJourneyFlow.openMotorPolicyJourneyAndAcceptTerms(legalTermsPage));
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed successfully", "MotorPolicyDashboardImage");

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");
        ReportStep.infoWithScreenshot("Motor policy link screen displayed successfully", "MotorPolicyLinkScreenImage");

        // Enter the first step and continue.

        healthPolicyEmiratesIDPage.clickMotorUpload();
        PolicyJourneyFlow.selectImageFromInjectedImages(
                healthPolicyEmiratesIDPage,
                "UploadMotorOptionsImage",
                PolicyJourneyFlow.IOS_MOTOR_UPLOAD_PREFIX);

        ReportStep.infoWithScreenshot("Upload succesfully", "UploadMotorSuccesfullyImage");

       Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");
        
        
        legalTermsPage.clickNextButton();

        legalTermsPage.clickLinkPolicy();

        
        ReportStep.infoWithScreenshot("Chassis number entered", "MotorPolicyChassisEnteredImage");
        legalTermsPage.clickVerifyandLinkButton();

        Assert.assertTrue(legalTermsPage.isPolicyLinkedScreenDisplayed(),
                "Policy linked screen should be displayed");
        Assert.assertTrue(legalTermsPage.isViewPolicyButtonDisplayed(),
                "View Policy button should be displayed");
        Assert.assertTrue(legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed(),
                "Back to Home button should be displayed");

        ReportStep.infoWithScreenshot("Policy Link Successfullyy", "MotorPolicyLinkedImage");

        legalTermsPage.clickBackToHomePolicyLinkedButton();
        Assert.assertTrue(legalTermsPage.isMotorDashboardDisplayed(),
                "Dashboard page open after linking of policy");
        ReportStep.info("Dashboard page open after linking of policy");

        ReportStep.infoWithScreenshot("Dashboard Policy Link Successfullyy", "MotorPolicyDashboardLinkedImage");

        legalTermsPage.clickMotorDashboard();
        Assert.assertTrue(legalTermsPage.isMotorPolicyNumberFetchDisplayed(),
                "Motor policy number should be displayed on the dashboard");

        assertDashboardMotorPolicyNumberMatchesJson(
                getMotorPolicyNumberFromJson(ssoData, getMotorPolicyNumberKeyForJourney("image")));

        ReportStep.infoWithScreenshot("Policy Linked screen displayed successfully",
                    "LinkPolicyScreenImage");
        }

    private void assertDashboardMotorPolicyNumberMatchesJson(String expectedMotorPolicyNumber) {
        String actualMotorPolicyNumber = legalTermsPage.getDashboardMotorPolicyNumberFromPageSource();

        ReportStep.info("Fetched Motor Policy number from page source: " + actualMotorPolicyNumber);
        ReportStep.info("Expected Motor Policy number from JSON: " + expectedMotorPolicyNumber);
        legalTermsPage.printDashboardMotorPolicyNumber();

        Assert.assertEquals(
                PageSourceValueUtils.normalizeDigits(actualMotorPolicyNumber),
                PageSourceValueUtils.normalizeDigits(expectedMotorPolicyNumber),
                "Dashboard Motor Policy number should match the JSON value");

        ReportStep.info("Dashboard Motor Policy number matched the JSON value");
    }

    private String getMotorPolicyNumberFromJson(Map<String, Object> ssoData, String policyNumberKey) {
        return (String) ssoData.get(policyNumberKey);
    }

    private String getMotorPolicyNumberKeyForJourney(String journeyType) {
        String platform = System.getProperty("platform");
        boolean isIos = "ios".equalsIgnoreCase(platform);

        switch (journeyType) {
            case "manual":
                return isIos ? "iosPolicyNumber" : "androidPolicyNumber";
            case "file":
                return isIos ? "iosPolicyNumber" : "androidPolicyNumberFile";
            case "image":
                return isIos ? "iosPolicyNumber" : "androidPolicyNumberImage";
            default:
                throw new IllegalArgumentException("Unsupported motor policy journey: " + journeyType);
        }
    }
}
