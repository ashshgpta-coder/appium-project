package framework.flows;

import framework.pages.HealthPolicyEmiratesIDPage;
import framework.pages.MotorPolicyPage;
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
            MotorPolicyPage legalTermsPage) {

        healthPolicyPage.clickAddHealthPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();
        ReportStep.info("Terms modal displayed");
    }

    public static void acceptHealthPolicyTerms(
            HealthPolicyEmiratesIDPage healthPolicyPage,
            MotorPolicyPage legalTermsPage) {

        legalTermsPage.clickAgreeButtonModal();
        ReportStep.info("clicked on accept in terms modal");
        healthPolicyPage.waitForPolicySelectionToLoad();
    }

    public static void openHealthPolicyJourneyAndAcceptTerms(
            HealthPolicyEmiratesIDPage healthPolicyPage,
            MotorPolicyPage legalTermsPage) {

        openHealthPolicyJourney(healthPolicyPage, legalTermsPage);
        acceptHealthPolicyTerms(healthPolicyPage, legalTermsPage);
    }

    public static void openEmiratesIdScreen(HealthPolicyEmiratesIDPage healthPolicyPage) {
        healthPolicyPage.clickEmiratesIdOption();
        healthPolicyPage.waitForEmiratesIdScreenToLoad();
    }

    public static void openHealthPolicyJourneyAndOpenEmiratesIdScreen(
            HealthPolicyEmiratesIDPage healthPolicyPage,
            MotorPolicyPage legalTermsPage) {

        openHealthPolicyJourneyAndAcceptTerms(healthPolicyPage, legalTermsPage);
        openEmiratesIdScreen(healthPolicyPage);
    }

    // ================================
    // MOTOR POLICY JOURNEY
    // ================================

    public static void openMotorPolicyJourney(MotorPolicyPage legalTermsPage) {
        legalTermsPage.clickAddMotorPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();
    }

    public static void acceptMotorPolicyTerms(MotorPolicyPage legalTermsPage) {
        legalTermsPage.clickAgreeButtonModal();
    }

    public static void openMotorPolicyJourneyAndAcceptTerms(MotorPolicyPage legalTermsPage) {
        openMotorPolicyJourney(legalTermsPage);
        acceptMotorPolicyTerms(legalTermsPage);
    }

    public static void openFullTermsScreen(MotorPolicyPage legalTermsPage) {
        legalTermsPage.clickReadFullTermsCTA();
        legalTermsPage.waitForFullTermsScreenToLoad();
    }

    public static void returnToTermsModalFromFullTerms(MotorPolicyPage legalTermsPage) {
        legalTermsPage.clickBackArrow();
        legalTermsPage.waitForTermsModalToLoad();
    }

    public static void acceptFullTermsAndContinue(MotorPolicyPage legalTermsPage) {
        legalTermsPage.clickReadFullTermsCTA();
        legalTermsPage.waitForFullTermsScreenToLoad();
        legalTermsPage.clickAgreeButtonFull();
    }

    // ================================
    // GO SAVER POLICY JOURNEY
    // ================================

    public static void openGoSaverPolicyJourney(
            GoSaverPolicyPage goSaverPolicyPage,
            MotorPolicyPage legalTermsPage) {

        goSaverPolicyPage.clickAddGoSaverPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();
    }

    public static void acceptGoSaverPolicyTerms(
            GoSaverPolicyPage goSaverPolicyPage,
            MotorPolicyPage legalTermsPage) {

        legalTermsPage.clickAgreeButtonModal();
        goSaverPolicyPage.waitForGoSaverPolicyScreenToLoad();
    }

    public static void openGoSaverPolicyJourneyAndAcceptTerms(
            GoSaverPolicyPage goSaverPolicyPage,
            MotorPolicyPage legalTermsPage) {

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
