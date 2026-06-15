package tests.functional.sprint2;

import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.flows.PolicyJourneyFlow;
import framework.pages.GoSaverPolicyPage;
import framework.pages.MotorPolicyPage;
import framework.reports.ReportStep;
import framework.utils.DataReader;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import data.DataLoader;

public class GoSaverPolicyTest extends BaseTest {

    private GoSaverPolicyPage goSaverPolicyPage;
    private MotorPolicyPage legalTermsPage;

    @Test(groups = {"functional", "sprint2", "policyg", "gosaver"},
            description = "Validate Link Go Saver Policy (Manual) - Validate Terms Modal Display and Navigation")
    public void testTermsModalDisplayAndNavigation() {
        goSaverPolicyPage = createPage(GoSaverPolicyPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

        PolicyJourneyFlow.loginAndAssertDashboard(
                goSaverPolicyPage::waitForDashboardToLoad,
                goSaverPolicyPage::isDashboardDisplayed,
                goSaverPolicyPage::isAddGoSaverPolicyButtonDisplayed,
                "Add Go Saver Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Go Saver dashboard screen displayed successfully", "GoSaverDashboard");

        ReportStep.info("AC1: Tapping Add Go Saver Policy should open the Terms of Use modal immediately");
        PolicyJourneyFlow.openGoSaverPolicyJourney(goSaverPolicyPage, legalTermsPage);

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                "Read Full Terms & Conditions CTA should be displayed on the modal");

        ReportStep.infoWithScreenshot("Go Saver Terms of Use modal validated successfully", "GoSaverLegalTermsModal");

        ReportStep.info("AC6: Closing the modal should dismiss it and allow reopening from the dashboard");
        legalTermsPage.clickCloseButton();

        Assert.assertTrue(goSaverPolicyPage.isDashboardDisplayed(),
                "Dashboard should be displayed after closing the modal");
        ReportStep.infoWithScreenshot("Go Saver dashboard screen after closing modal", "GoSaverDashboardAfterClose");

        PolicyJourneyFlow.openGoSaverPolicyJourney(goSaverPolicyPage, legalTermsPage);
        ReportStep.infoWithScreenshot("Go Saver Terms of Use modal reopened successfully", "GoSaverLegalTermsModalReopened");

        ReportStep.info("AC10: Accepting the modal should continue to Go Saver Policy");
        PolicyJourneyFlow.acceptGoSaverPolicyTerms(goSaverPolicyPage, legalTermsPage);

        Assert.assertTrue(goSaverPolicyPage.isPlanNumberFieldDisplayed(),
                "Go Saver Policy screen should be displayed");

        ReportStep.infoWithScreenshot("Go Saver Policy screen displayed successfully", "GoSaverPolicyScreen");
    }

    @Test(groups = {"functional", "sprint2", "policyg", "gosaver"},
            description = "Validate Link Go Saver Policy (Manual) - Validate Read Full Terms Full Screen and Back Navigation")
    public void testReadFullTermsNavigationFlow() {
        goSaverPolicyPage = createPage(GoSaverPolicyPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

        PolicyJourneyFlow.loginAndAssertDashboard(
                goSaverPolicyPage::waitForDashboardToLoad,
                goSaverPolicyPage::isDashboardDisplayed,
                goSaverPolicyPage::isAddGoSaverPolicyButtonDisplayed,
                "Add Go Saver Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Go Saver dashboard screen displayed successfully", "GoSaverDashboard");

        ReportStep.info("Opening the Go Saver Policy modal before navigating to the full terms screen");
        PolicyJourneyFlow.openGoSaverPolicyJourney(goSaverPolicyPage, legalTermsPage);
        ReportStep.infoWithScreenshot("Go Saver Terms of Use modal displayed successfully", "GoSaverLegalTermsModal");

        legalTermsPage.clickReadFullTermsCTA();
        legalTermsPage.waitForFullTermsScreenToLoad();

        Assert.assertTrue(legalTermsPage.isFullTermsTitleDisplayed(),
                "Full terms title should be displayed");
        Assert.assertTrue(legalTermsPage.isAgreeButtonFullDisplayed(),
                "I Agree CTA should be displayed on the full terms screen");

        ReportStep.infoWithScreenshot("Full terms screen validated successfully", "GoSaverFullTermsScreen");

        ReportStep.info("Back arrow should return the user to the Terms of Use modal");
        legalTermsPage.clickBackArrow();
        legalTermsPage.waitForTermsModalToLoad();

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                "Read Full Terms & Conditions CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Go Saver Terms of Use modal restored after back navigation",
                "GoSaverLegalTermsModalAfterBack");

        ReportStep.info("I Agree on the full terms screen should navigate to Go Saver Policy");
        legalTermsPage.clickReadFullTermsCTA();
        legalTermsPage.clickAgreeButtonFull();

        Assert.assertTrue(goSaverPolicyPage.isPlanNumberFieldDisplayed(),
                "Go Saver Policy screen should be displayed after accepting full terms");

        ReportStep.infoWithScreenshot("Go Saver Policy screen reached from full terms",
                "GoSaverPolicyFromFullTerms");
    }

    @Test(groups = {"functional", "sprint2", "policyg", "gosaver"},
            description = "Validate Link Go Saver Policy (Manual) - Validate Modal Close and Back Actions")
    public void goSaverBackButton() {
        goSaverPolicyPage = createPage(GoSaverPolicyPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

        PolicyJourneyFlow.loginAndAssertDashboard(
                goSaverPolicyPage::waitForDashboardToLoad,
                goSaverPolicyPage::isDashboardDisplayed,
                goSaverPolicyPage::isAddGoSaverPolicyButtonDisplayed,
                "Add Go Saver Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Go Saver dashboard screen displayed successfully", "GoSaverDashboard");

        ReportStep.info("Opening the Go Saver Policy modal before navigating to the policy screen");
        PolicyJourneyFlow.openGoSaverPolicyJourneyAndAcceptTerms(goSaverPolicyPage, legalTermsPage);
        ReportStep.infoWithScreenshot("Go Saver Terms of Use modal accepted successfully", "GoSaverLegalTermsModalAccepted");

        Assert.assertTrue(goSaverPolicyPage.isPlanNumberFieldDisplayed(),
                "Go Saver Policy title should be displayed");
        ReportStep.infoWithScreenshot("Go Saver Policy screen displayed successfully", "GoSaverPolicyScreen");

        goSaverPolicyPage.clickBackButton();

        Assert.assertTrue(goSaverPolicyPage.isAddGoSaverPolicyButtonDisplayed(),
                "Add Go Saver Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Go Saver dashboard screen after back navigation", "GoSaverDashboardAfterBack");

        ReportStep.infoWithScreenshot("Go Saver dashboard screen displayed successfully",
                "GoSaverDashboard");
    }

    @Test(groups = {"functionalE", "sprint2", "policyEg", "gosaverE"},
            description = "Validate Link Go Saver Policy (Manual) - Complete flow")
    public void goSaverFlow() {
        goSaverPolicyPage = createPage(GoSaverPolicyPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

         @SuppressWarnings("unchecked")
        Map<String, Object> goSaver = (Map<String, Object>) DataLoader.get("sukoon-content.json",
                "GoSaver");

         String planNumber = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) goSaver.get("iosPlanNumber")
                : (String) goSaver.get("androidPlanNumber");
        String dateOfBirth = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) goSaver.get("iosDOB")
                : (String) goSaver.get("androidDOB");

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");

        String registeredEmail = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? AuthFlow.resolveRegisteredEmail(ssoData, "iosauto3")
                : AuthFlow.resolveRegisteredEmail(ssoData, "androidauto3");



        PolicyJourneyFlow.loginAndAssertDashboard(
                registeredEmail,
                goSaverPolicyPage::waitForDashboardToLoad,
                goSaverPolicyPage::isDashboardDisplayed,
                goSaverPolicyPage::isAddGoSaverPolicyButtonDisplayed,
                "Add Go Saver Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Go Saver dashboard screen displayed successfully", "GoSaverDashboard");

        ReportStep.info("Opening the Go Saver policy journey");
        PolicyJourneyFlow.openGoSaverPolicyJourney(goSaverPolicyPage, legalTermsPage);
        ReportStep.info("Go Saver policy button clicked");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Go Saver Terms of Use modal validated successfully", "GoSaverLegalTermsModal");

        PolicyJourneyFlow.acceptGoSaverPolicyTerms(goSaverPolicyPage, legalTermsPage);

        Assert.assertTrue(goSaverPolicyPage.isPlanNumberFieldDisplayed(),
                "Plan number field should be displayed");
        Assert.assertTrue(goSaverPolicyPage.isDateOfBirthFieldDisplayed(),
                "Date of Birth field should be displayed");
        ReportStep.infoWithScreenshot("Go Saver Policy screen displayed successfully", "GoSaverPolicyScreen");

        ReportStep.info("Entering Plan number");

        goSaverPolicyPage.enterPlanNumber(planNumber);
        ReportStep.infoWithScreenshot("Go Saver plan number entered", "GoSaverPlanNumberEntered");

        ReportStep.info("Entering DOB");


        goSaverPolicyPage.enterDateOfBirth(dateOfBirth);
        ReportStep.infoWithScreenshot("Go Saver date of birth entered", "GoSaverDateOfBirthEntered");
        goSaverPolicyPage.clickVerifyAndLinkButton();

        if (goSaverPolicyPage.isPolicyNotLinkedScreenDisplayed()) {
            Assert.assertTrue(goSaverPolicyPage.isTryAgainButtonDisplayed(),
                    "TRY Again button should be displayed");
            ReportStep.infoWithScreenshot("Go Saver Policy Not Linked screen displayed successfully",
                    "GoSaverPolicyNotLinked");
        } else {
            Assert.assertTrue(goSaverPolicyPage.isPolicyLinkedScreenDisplayed(),
                    "Policy linked screen should be displayed");
            Assert.assertTrue(goSaverPolicyPage.isViewPolicyButtonDisplayed(),
                    "View Policy Details button should be displayed");
            Assert.assertTrue(goSaverPolicyPage.isBackToHomePolicyLinkedButtonDisplayed(),
                    "Back to Home button should be displayed");
            ReportStep.infoWithScreenshot("Go Saver Policy Linked screen displayed successfully",
                    "GoSaverPolicyLinked");
        }
    }
}
