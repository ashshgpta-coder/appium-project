package tests.functional.OCR;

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

public class MotorPDF extends BaseTest {

    private MotorPolicyPage legalTermsPage;
    private HealthCardNumberPage healthCardNumberPage;
    private HealthPolicyEmiratesIDPage healthPolicyEmiratesIDPage;

      @Override
       protected void prepareTestMedia() {
            MediaPreparer.upload(
            DataReader.get("data/healthPdf.json", "selfMulkiya.file"));
     }

    @Test(groups = {"functionalE", "sprint2", "uploady", "uploadFMotor"},
            description = "Link Motor Policy via Mulkiya (OCR File) - Validate sucessful linking of Motor Policy via PDF")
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


    

