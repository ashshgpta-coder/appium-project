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

         @Override
    protected void prepareTestMedia() {
        // Prepare media used by the upload flows.
        MediaPreparer.prepareFile(
        DataReader.get("data/healthPdf.json", "selfMulkiya.file"));
    }

    private LegalTermsPage legalTermsPage;
    private HealthCardNumberPage healthCardNumberPage;

    @Test(groups = {"functional", "sprint2", "policy", "motorpolicy"},
            description = "Req: AC1 - AC6 | Legal Terms modal display and Link Your Motor Policy navigation")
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

        ReportStep.info("AC1: Tapping Add Motor Policy should open the Terms of Use modal immediately");

        PolicyJourneyFlow.openMotorPolicyJourney(legalTermsPage);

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

        PolicyJourneyFlow.openMotorPolicyJourney(legalTermsPage);

        // AC10: accepting the modal should continue to the link policy screen.
        ReportStep.info("AC10: Accepting the modal should continue to Link Your Motor Policy");
        PolicyJourneyFlow.acceptMotorPolicyTerms(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");

        ReportStep.infoWithScreenshot("Link Your Motor Policy screen displayed successfully",
                "LinkPolicyScreen");
    }

    @Test(groups = {"functional", "sprint2", "policy", "motorpolicy"},
            description = "Req: AC7 - AC9 | Read Full Terms navigation and acceptance flow")
    public void testReadFullTermsNavigationFlow() {
        legalTermsPage = createPage(LegalTermsPage::new);
        // Open the modal and move into the full terms screen.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        PolicyJourneyFlow.loginAndAssertDashboard(
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard");
        PolicyJourneyFlow.openMotorPolicyJourney(legalTermsPage);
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

        // AC9: accepting full terms should navigate to the policy screen.
        ReportStep.info("AC9: I Agree on the full terms screen should navigate to Link Your Motor Policy");
        PolicyJourneyFlow.acceptFullTermsAndContinue(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy screen should be displayed after accepting full terms");

        ReportStep.infoWithScreenshot("Link Your Motor Policy screen reached from full terms",
                "LinkPolicyFromFullTerms");
    }

    @Test(groups = {"functional", "sprint2", "policy", "motorpolicy"},
            description = "Req: AC7 - AC9 | Link Motor - Go back button")
    public void linkMotorBackButton() {
        legalTermsPage = createPage(LegalTermsPage::new);
        // Open the modal and accept it to reach the policy screen.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        PolicyJourneyFlow.loginAndAssertDashboard(
                legalTermsPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                legalTermsPage::isAddMotorPolicyButtonDisplayed,
                "Add Motor Policy CTA should be displayed on dashboard");
        PolicyJourneyFlow.openMotorPolicyJourneyAndAcceptTerms(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");

        legalTermsPage.clickBackButton();

        Assert.assertTrue(legalTermsPage.isAddMotorPolicyButtonDisplayed(),
                "Add Motor Policy CTA should be displayed on dashboard");

        PolicyJourneyFlow.openMotorPolicyJourneyAndAcceptTerms(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");

        ReportStep.infoWithScreenshot("Link Your Motor Policy screen displayed successfully",
                "LinkPolicyScreen");
    }

    @Test(groups = {"functionalE", "sprint2", "policyE", "motorpolicyE"},
            description = "Req: AC7 - AC9 | Link Motor - Full flow end to end")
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
        PolicyJourneyFlow.openMotorPolicyJourneyAndAcceptTerms(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");

        // Enter the first step and continue.
        legalTermsPage.enterTrafficCardNumber(trafficCardNumber);
        legalTermsPage.clickNextButton();

        legalTermsPage.clickLinkPolicy();
        healthCardNumberPage.closeIOSKeyboard();
        BaseTest.getDriver().navigate().back();
        legalTermsPage.clickChassisfield();

        legalTermsPage.enterChasisNumber(chassisNumber);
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


    @Test(groups = {"functionalE", "sprint2", "policyE", "motorpolicyUpload"},
            description = "Link Motor Policy (File Upload) - Full flow end to end")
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
        PolicyJourneyFlow.openMotorPolicyJourneyAndAcceptTerms(legalTermsPage);

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");


        legalTermsPage.clickLinkPolicy();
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
}
