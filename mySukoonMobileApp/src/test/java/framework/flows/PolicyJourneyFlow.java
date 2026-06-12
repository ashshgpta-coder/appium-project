package framework.flows;

import framework.pages.HealthPolicyEmiratesIDPage;
import framework.pages.LegalTermsPage;
import framework.reports.ReportStep;
import framework.pages.GoSaverPolicyPage;
import org.testng.Assert;

import java.util.function.BooleanSupplier;

public final class PolicyJourneyFlow {

    private PolicyJourneyFlow() {
    }

    // ================================
    // HEALTH POLICY JOURNEY
    // ================================

    public static void openHealthPolicyJourney(
            HealthPolicyEmiratesIDPage healthPolicyPage,
            LegalTermsPage legalTermsPage) {

        healthPolicyPage.clickAddHealthPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();
        ReportStep.info("Terms modal displayed");
    }

    public static void acceptHealthPolicyTerms(
            HealthPolicyEmiratesIDPage healthPolicyPage,
            LegalTermsPage legalTermsPage) {

        legalTermsPage.clickAgreeButtonModal();
        ReportStep.info("clicked on accept in terms modal");
        healthPolicyPage.waitForPolicySelectionToLoad();
    }

    public static void openHealthPolicyJourneyAndAcceptTerms(
            HealthPolicyEmiratesIDPage healthPolicyPage,
            LegalTermsPage legalTermsPage) {

        openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        acceptHealthPolicyTerms(healthPolicyPage, legalTermsPage);
    }

    public static void openEmiratesIdScreen(HealthPolicyEmiratesIDPage healthPolicyPage) {
        healthPolicyPage.clickEmiratesIdOption();
        healthPolicyPage.waitForEmiratesIdScreenToLoad();
    }

    public static void openHealthPolicyJourneyAndOpenEmiratesIdScreen(
            HealthPolicyEmiratesIDPage healthPolicyPage,
            LegalTermsPage legalTermsPage) {

        openHealthPolicyJourneyAndAcceptTerms(healthPolicyPage, legalTermsPage);
        openEmiratesIdScreen(healthPolicyPage);
    }

    // ================================
    // MOTOR POLICY JOURNEY
    // ================================

    public static void openMotorPolicyJourney(LegalTermsPage legalTermsPage) {
        legalTermsPage.clickAddMotorPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();
    }

    public static void acceptMotorPolicyTerms(LegalTermsPage legalTermsPage) {
        legalTermsPage.clickAgreeButtonModal();
    }

    public static void openMotorPolicyJourneyAndAcceptTerms(LegalTermsPage legalTermsPage) {
        openMotorPolicyJourney(legalTermsPage);
        acceptMotorPolicyTerms(legalTermsPage);
    }

    public static void openFullTermsScreen(LegalTermsPage legalTermsPage) {
        legalTermsPage.clickReadFullTermsCTA();
        legalTermsPage.waitForFullTermsScreenToLoad();
    }

    public static void returnToTermsModalFromFullTerms(LegalTermsPage legalTermsPage) {
        legalTermsPage.clickBackArrow();
        legalTermsPage.waitForTermsModalToLoad();
    }

    public static void acceptFullTermsAndContinue(LegalTermsPage legalTermsPage) {
        legalTermsPage.clickReadFullTermsCTA();
        legalTermsPage.waitForFullTermsScreenToLoad();
        legalTermsPage.clickAgreeButtonFull();
    }

    // ================================
    // GO SAVER POLICY JOURNEY
    // ================================

    public static void openGoSaverPolicyJourney(
            GoSaverPolicyPage goSaverPolicyPage,
            LegalTermsPage legalTermsPage) {

        goSaverPolicyPage.clickAddGoSaverPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();
    }

    public static void acceptGoSaverPolicyTerms(
            GoSaverPolicyPage goSaverPolicyPage,
            LegalTermsPage legalTermsPage) {

        legalTermsPage.clickAgreeButtonModal();
        goSaverPolicyPage.waitForGoSaverPolicyScreenToLoad();
    }

    public static void openGoSaverPolicyJourneyAndAcceptTerms(
            GoSaverPolicyPage goSaverPolicyPage,
            LegalTermsPage legalTermsPage) {

        openGoSaverPolicyJourney(goSaverPolicyPage, legalTermsPage);
        acceptGoSaverPolicyTerms(goSaverPolicyPage, legalTermsPage);
    }

    public static void loginAndAssertDashboard(
            Runnable waitForDashboardToLoad,
            BooleanSupplier dashboardDisplayed,
            BooleanSupplier addPolicyButtonDisplayed,
            String addPolicyButtonMessage) {

        AuthFlow.loginAndReachDashboard(waitForDashboardToLoad);

        Assert.assertTrue(dashboardDisplayed.getAsBoolean(), "Dashboard should be displayed");
        Assert.assertTrue(addPolicyButtonDisplayed.getAsBoolean(), addPolicyButtonMessage);
    }

    public static void loginAndAssertDashboard(
            String email,
            Runnable waitForDashboardToLoad,
            BooleanSupplier dashboardDisplayed,
            BooleanSupplier addPolicyButtonDisplayed,
            String addPolicyButtonMessage) {

        AuthFlow.loginAndReachDashboard(email, waitForDashboardToLoad);

        Assert.assertTrue(dashboardDisplayed.getAsBoolean(), "Dashboard should be displayed");
        Assert.assertTrue(addPolicyButtonDisplayed.getAsBoolean(), addPolicyButtonMessage);
    }
}
