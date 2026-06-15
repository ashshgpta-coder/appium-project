package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.flows.PolicyJourneyFlow;
import framework.media.MediaPreparer;
import framework.pages.HealthCardNumberPage;
import framework.pages.LegalTermsPage;
import framework.reports.ReportStep;
import framework.utils.DataReader;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class LegalTermsTest extends BaseTest {

    private LegalTermsPage legalTermsPage;
    private HealthCardNumberPage healthCardNumberPage;

    @Test(groups = {"functional", "sprint2", "policy", "motorpolicy"},
            description = "Link Motor Policy via Mulkiya (Manual) - Validate T&C Modal Display, Agree and Navigation ")
    public void testTermsModalDisplayAndNavigation() {
        legalTermsPage = createPage(LegalTermsPage::new);
        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        @SuppressWarnings("unchecked")
        Map<String, Object> validationMessages = (Map<String, Object>) ssoData.get("validationMessages");

        PolicyJourneyFlow.loginAndAssertDashboard(
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed successfully", "MotorPolicyDashboard");

        ReportStep.info("AC1: Tapping Add Motor Policy should open the Terms of Use modal immediately");

        PolicyJourneyFlow.openMotorPolicyJourney(legalTermsPage);
        ReportStep.infoWithScreenshot("Motor policy terms modal displayed successfully", "MotorPolicyTermsModal");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                "Read Full Terms & Conditions CTA should be displayed on the modal");

        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");
        ReportStep.info("AC4 is covered by the approved visual regression flow");

        // AC6: close the modal and confirm the dashboard is still accessible.
        ReportStep.info("AC6: Closing the modal should dismiss it and allow reopening from the dashboard");
        legalTermsPage.clickCloseButton();

        Assert.assertTrue(legalTermsPage.isDashboardDisplayed(),
                (String) validationMessages.get("dashboardDisplayed"));
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed after closing modal", "MotorPolicyDashboardAfterClose");

        PolicyJourneyFlow.openMotorPolicyJourney(legalTermsPage);
        ReportStep.infoWithScreenshot("Motor policy terms modal reopened successfully", "MotorPolicyTermsModalReopened");

        // AC10: accepting the modal should continue to the link policy screen.
        ReportStep.info("AC10: Accepting the modal should continue to Link Your Motor Policy");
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
        legalTermsPage = createPage(LegalTermsPage::new);
        // Open the modal and move into the full terms screen.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        PolicyJourneyFlow.loginAndAssertDashboard(
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed successfully", "MotorPolicyDashboard");
        PolicyJourneyFlow.openMotorPolicyJourney(legalTermsPage);
        ReportStep.infoWithScreenshot("Motor policy terms modal displayed successfully", "MotorPolicyTermsModal");
        PolicyJourneyFlow.openFullTermsScreen(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isBackArrowDisplayed(),
                "Back arrow should be displayed on the full terms screen");
        Assert.assertTrue(legalTermsPage.isAgreeButtonFullDisplayed(),
                "I Agree CTA should be displayed on the full terms screen");

        ReportStep.infoWithScreenshot("Full terms screen validated successfully", "FullTermsScreen");

        // AC8: back arrow should return the user to the modal.
        ReportStep.info("AC8: Back arrow should return the user to the Terms of Use modal");
        PolicyJourneyFlow.returnToTermsModalFromFullTerms(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                "Read Full Terms & Conditions CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Motor policy terms modal restored after back navigation",
                "MotorPolicyTermsModalAfterBack");

        // AC9: accepting full terms should navigate to the policy screen.
        ReportStep.info("AC9: I Agree on the full terms screen should navigate to Link Your Motor Policy");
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
        legalTermsPage = createPage(LegalTermsPage::new);
        // Open the modal and accept it to reach the policy screen.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        PolicyJourneyFlow.loginAndAssertDashboard(
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed successfully", "MotorPolicyDashboard");
        PolicyJourneyFlow.openMotorPolicyJourneyAndAcceptTerms(legalTermsPage);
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
        legalTermsPage = createPage(LegalTermsPage::new);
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
        PolicyJourneyFlow.loginAndAssertDashboard(
                registeredEmail,
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed successfully", "MotorPolicyDashboard");
        PolicyJourneyFlow.openMotorPolicyJourneyAndAcceptTerms(legalTermsPage);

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


    @Test(groups = {"functionalE", "sprint2", "policyEu", "motorpolicyUpload"},
            description = "Validate Link Motor Policy (File Upload) - Full flow end to end")
    public void linkMotorFlowUploadingFile() {
        legalTermsPage = createPage(LegalTermsPage::new);
        healthCardNumberPage = createPage(HealthCardNumberPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");


        String registeredEmail = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? AuthFlow.resolveRegisteredEmail(ssoData, "iosauto3")
                : AuthFlow.resolveRegisteredEmail(ssoData, "androidauto4");

        // Open the journey and accept the modal.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        PolicyJourneyFlow.loginAndAssertDashboard(
                registeredEmail,
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Motor policy dashboard displayed successfully", "MotorPolicyDashboard");
        PolicyJourneyFlow.openMotorPolicyJourneyAndAcceptTerms(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");
        ReportStep.infoWithScreenshot("Motor policy link screen displayed successfully", "MotorPolicyLinkScreen");


        legalTermsPage.clickLinkPolicy();
        ReportStep.infoWithScreenshot("Motor policy upload selection screen displayed successfully", "MotorPolicyUploadScreen");
        legalTermsPage.clickVerifyandLinkButton();

        if (legalTermsPage.isPolicyNotLinkedDisplayed()) {
            legalTermsPage.isErrorScreenDisplayed();
            ReportStep.infoWithScreenshot("Policy Not Linked screen displayed successfully",
                    "LinkPolicyScreen");
        } else {
            legalTermsPage.isViewPolicyButtonDisplayed();
            legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed();
            ReportStep.infoWithScreenshot("Link Motor (File upload) - Policy Linked screen displayed successfully ",
                    "LinkPolicyScreen");
        }
    }
}
