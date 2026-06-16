package tests.functional.sprint2;

import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.flows.PolicyJourneyFlow;
import framework.pages.GoSaverPolicyPage;
import framework.pages.HealthCardNumberPage;
import framework.pages.MotorPolicyPage;
import framework.reports.ReportStep;
import framework.utils.DataReader;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.HealthCardNumberPage;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import data.DataLoader;

public class GoSaverPolicyTest extends BaseTest {

    private GoSaverPolicyPage goSaverPolicyPage;
    private HealthCardNumberPage healthCardNumberPage;
    private MotorPolicyPage legalTermsPage;
    private SSOLoginRegisterForgotPasswordPage ssoLoginRegisterForgotPasswordPage;

    @Test(groups = {"functional", "sprint2", "policyg", "gosaver"},
            description = "Link Go-saver Policy - Validate T&C Modal Display, Agree and Navigation")
    public void testTermsModalDisplayAndNavigation() {
        goSaverPolicyPage = createPage(GoSaverPolicyPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

        PolicyJourneyFlow.loginAndAssertDashboard(
                goSaverPolicyPage::waitForDashboardToLoad,
                goSaverPolicyPage::isDashboardDisplayed,
                goSaverPolicyPage::isAddGoSaverPolicyButtonDisplayed,
                "Add Go Saver Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Go Saver dashboard screen displayed successfully", "GoSaverDashboard");

        ReportStep.info("Tapping Add Go Saver Policy should open the Terms of Use modal immediately");
        PolicyJourneyFlow.openGoSaverPolicyJourney(goSaverPolicyPage, legalTermsPage);

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                "Read Full Terms & Conditions CTA should be displayed on the modal");

        ReportStep.infoWithScreenshot("Go Saver Terms of Use modal validated successfully", "GoSaverLegalTermsModal");

        ReportStep.info("Closing the modal should dismiss it and allow reopening from the dashboard");
        legalTermsPage.clickCloseButton();

        Assert.assertTrue(goSaverPolicyPage.isDashboardDisplayed(),
                "Dashboard should be displayed after closing the modal");
        ReportStep.infoWithScreenshot("Go Saver dashboard screen after closing modal", "GoSaverDashboardAfterClose");

        PolicyJourneyFlow.openGoSaverPolicyJourney(goSaverPolicyPage, legalTermsPage);
        ReportStep.infoWithScreenshot("Go Saver Terms of Use modal reopened successfully", "GoSaverLegalTermsModalReopened");

        ReportStep.info("Accepting the modal should continue to Go Saver Policy");
        PolicyJourneyFlow.acceptGoSaverPolicyTerms(goSaverPolicyPage, legalTermsPage);

        Assert.assertTrue(goSaverPolicyPage.isPlanNumberFieldDisplayed(),
                "Go Saver Policy screen should be displayed");

        ReportStep.infoWithScreenshot("Go Saver Policy screen displayed successfully", "GoSaverPolicyScreen");
    }

    @Test(groups = {"functional", "sprint2", "policyg", "gosaver"},
            description = "Link Go-saver Policy - Validate Read Full T&C and Back Navigation")
    public void testReadFullTermsNavigationFlow() {
        goSaverPolicyPage = createPage(GoSaverPolicyPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

        PolicyJourneyFlow.loginAndAssertDashboard(
                goSaverPolicyPage::waitForDashboardToLoad,
                goSaverPolicyPage::isDashboardDisplayed,
                goSaverPolicyPage::isAddGoSaverPolicyButtonDisplayed,
                "Add Go Saver Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Go Saver dashboard screen displayed successfully", "GoSaverDashboardd");

        ReportStep.info("Opening the Go Saver Policy modal before navigating to the full terms screen");
        PolicyJourneyFlow.openGoSaverPolicyJourney(goSaverPolicyPage, legalTermsPage);
        ReportStep.infoWithScreenshot("Go Saver Terms of Use modal displayed successfully", "GoSaverLegalTermsModall");

        legalTermsPage.clickReadFullTermsCTA();
        legalTermsPage.waitForFullTermsScreenToLoad();

        Assert.assertTrue(legalTermsPage.isFullTermsTitleDisplayed(),
                "Full terms title should be displayed");
        Assert.assertTrue(legalTermsPage.isAgreeButtonFullDisplayed(),
                "I Agree CTA should be displayed on the full terms screen");

        ReportStep.infoWithScreenshot("Full terms screen validated successfully", "GoSaverFullTermsScreenn");

        ReportStep.info("Back arrow should return the user to the Terms of Use modal");
        legalTermsPage.clickBackArrow();
        legalTermsPage.waitForTermsModalToLoad();

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                "Read Full Terms & Conditions CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Go Saver Terms of Use modal restored after back navigation",
                "GoSaverLegalTermsModalAfterBackk");

        ReportStep.info("I Agree on the full terms screen should navigate to Go Saver Policy");
        legalTermsPage.clickReadFullTermsCTA();
        legalTermsPage.clickAgreeButtonFull();

        Assert.assertTrue(goSaverPolicyPage.isPlanNumberFieldDisplayed(),
                "Go Saver Policy screen should be displayed after accepting full terms");

        ReportStep.infoWithScreenshot("Go Saver Policy screen reached from full terms",
                "GoSaverPolicyFromFullTermss");
    }

    @Test(groups = {"functional", "sprint2", "policyg", "gosaver"},
            description = "Link Go-Saver Policy - Validate T&C Close and Back Actions")
    public void goSaverBackButton() {
        goSaverPolicyPage = createPage(GoSaverPolicyPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);

        PolicyJourneyFlow.loginAndAssertDashboard(
                goSaverPolicyPage::waitForDashboardToLoad,
                goSaverPolicyPage::isDashboardDisplayed,
                goSaverPolicyPage::isAddGoSaverPolicyButtonDisplayed,
                "Add Go Saver Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Go Saver dashboard screen displayed successfully", "GoSaverrDashboard");

        ReportStep.info("Opening the Go Saver Policy modal before navigating to the policy screen");
        PolicyJourneyFlow.openGoSaverPolicyJourneyAndAcceptTerms(goSaverPolicyPage, legalTermsPage);
        ReportStep.infoWithScreenshot("Go Saver Terms of Use modal accepted successfully", "GoSaveerrLegalTermsModalAccepted");

        Assert.assertTrue(goSaverPolicyPage.isPlanNumberFieldDisplayed(),
                "Go Saver Policy title should be displayed");
        ReportStep.infoWithScreenshot("Go Saver Policy screen displayed successfully", "GoSaveerrPolicyScreen");

        goSaverPolicyPage.clickBackButton();

        Assert.assertTrue(goSaverPolicyPage.isAddGoSaverPolicyButtonDisplayed(),
                "Add Go Saver Policy CTA should be displayed on dashboard");
        ReportStep.infoWithScreenshot("Go Saver dashboard screen after back navigation", "GoSaveerrDashboardAfterBack");

        ReportStep.infoWithScreenshot("Go Saver dashboard screen displayed successfully",
                "GoSaveerrDashboarrd");
    }

    @Test(groups = {"functionalE", "sprint2", "policyEg", "gosaverE"},
            description = "Link Go-Saver Policy - Validate sucessful linking of Go-Saver Policy")
    public void goSaverFlow() {
        goSaverPolicyPage = createPage(GoSaverPolicyPage::new);
        healthCardNumberPage = createPage(HealthCardNumberPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);
        ssoLoginRegisterForgotPasswordPage = createPage(SSOLoginRegisterForgotPasswordPage::new);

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
        ReportStep.infoWithScreenshot("Go Saver dashboard screen displayed successfully", "EGoSaverDashboard");

        ReportStep.info("Opening the Go Saver policy journey");
        PolicyJourneyFlow.openGoSaverPolicyJourney(goSaverPolicyPage, legalTermsPage);
        ReportStep.info("Go Saver policy button clicked");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Go Saver Terms of Use modal validated successfully", "EGoSaverLegalTermsModal");

        PolicyJourneyFlow.acceptGoSaverPolicyTerms(goSaverPolicyPage, legalTermsPage);

        Assert.assertTrue(goSaverPolicyPage.isPlanNumberFieldDisplayed(),
                "Plan number field should be displayed");
        Assert.assertTrue(goSaverPolicyPage.isDateOfBirthFieldDisplayed(),
                "Date of Birth field should be displayed");
        ReportStep.infoWithScreenshot("Go Saver Policy screen displayed successfully", "EGoSaverPolicyScreen");

        ReportStep.info("Entering Plan number");
        goSaverPolicyPage.enterPlanNumber(planNumber);
        ReportStep.infoWithScreenshot("Go Saver plan number entered", "EGoSaverPlanNumberEntered");

        ReportStep.info("Entering DOB");
        goSaverPolicyPage.enterDateOfBirth(dateOfBirth);
         ReportStep.infoWithScreenshot("Go Saver date of birth entered", "EGoSaverDateOfBirthEntered");

        ReportStep.info("Go Saver debug - dismissing keyboard after DOB entry");
        ssoLoginRegisterForgotPasswordPage.closeKeyboardIfVisible();

        ReportStep.info("Go Saver debug - checking CTA state before scroll");
        goSaverPolicyPage.debugVerifyAndLinkButtonState();
        ReportStep.info("Go Saver debug - scrolling to Verify & Link CTA");
        goSaverPolicyPage.scrollToVerifyAndLinkButton();
        ReportStep.info("Go Saver debug - tapping Verify & Link CTA");
        goSaverPolicyPage.clickVerifyAndLinkButton();

        ReportStep.info("Go Saver debug - linked screen visible after tap: "
                + goSaverPolicyPage.isPolicyLinkedScreenDisplayed());

        Assert.assertTrue(goSaverPolicyPage.isPolicyLinkedScreenDisplayed(),
                "Policy linked screen should be displayed");
        Assert.assertTrue(goSaverPolicyPage.isViewPolicyButtonDisplayed(),
                "View Policy Details button should be displayed");
        Assert.assertTrue(goSaverPolicyPage.isBackToHomePolicyLinkedButtonDisplayed(),
                "Back to Home button should be displayed");
        ReportStep.infoWithScreenshot("Go Saver Policy Linked screen displayed successfully",
                "EGoSaverPolicyLinked");

        goSaverPolicyPage.clickBackToHomePolicyLinkedButton();
        Assert.assertTrue(goSaverPolicyPage.isDashboardLinkedDisplayed(),
                "Linked dashboard should be displayed");
        ReportStep.infoWithScreenshot("Go Saver Policy Linked dashboard displayed successfully",
                "EGoSaverPolicyLinkedDashboard");
        
    }
}
