package framework.flows;

import framework.pages.HealthPolicyEmiratesIDPage;
import framework.pages.MotorPolicyPage;
import framework.reports.ReportStep;
import framework.pages.GoSaverPolicyPage;
import org.testng.Assert;

import java.util.function.BooleanSupplier;

public final class PolicyJourneyFlow {

    public static final String IOS_EMIRATES_UPLOAD_PREFIX = "EmiratesIdScreen";
    public static final String IOS_MOTOR_UPLOAD_PREFIX = "link-motor-policy-traffic-file-number-screen";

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

    public static void selectFileFromInjectedFiles(
            HealthPolicyEmiratesIDPage healthPolicyPage,
            String screenshotName) {

        selectFileFromInjectedFiles(healthPolicyPage, screenshotName, IOS_EMIRATES_UPLOAD_PREFIX);
    }

    public static void selectFileFromInjectedFiles(
            HealthPolicyEmiratesIDPage healthPolicyPage,
            String screenshotName,
            String iosUploadPrefix) {

        ReportStep.infoWithScreenshot("Upload option", screenshotName);

        String platform = healthPolicyPage.getDriver().getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            healthPolicyPage.clickFileUpload(iosUploadPrefix);
            ReportStep.infoWithScreenshot("File Selection", "Select File option");


            if (healthPolicyPage.isIosFileCIBGDisplayed()) {
                ReportStep.infoWithScreenshot("CIBG folder displayed", "CIBGFolderSelction");
                healthPolicyPage.clickIosFileCIBG();
            }

            if (healthPolicyPage.isiosCustomFilesDisplayed()) {
                ReportStep.infoWithScreenshot("Custom folder", "CutomFolderSelected");
                healthPolicyPage.clickIosCustomFiles();
            }

            if (healthPolicyPage.isIosFileSelectDisplayed()) {
                ReportStep.infoWithScreenshot("Select PDF", "SelectPDF");
                healthPolicyPage.clickIosFileSelect();
            }

            healthPolicyPage.selectIosFileFromInjectedFiles();
        } else {
            healthPolicyPage.clickFileUpload();
            ReportStep.infoWithScreenshot("File selection", "file folder selection");
            healthPolicyPage.isAndroidHamburgerDisplayed();
            ReportStep.infoWithScreenshot("Hamburger menu", "HamburgerMenu");
            healthPolicyPage.clickAndroidHamburger();

            healthPolicyPage.isAndroidDownloadsFolderDisplayed();
            ReportStep.infoWithScreenshot("Downloads folder selction ", "DownloadfolderSelction");
            healthPolicyPage.clickAndroidDownloadsFolder();

            healthPolicyPage.isAndroidSelectFileDisplayed();
            ReportStep.infoWithScreenshot("Select file", "Choose File");
            healthPolicyPage.clickAndroidSelectFile();
        }
    }

    public static void selectImageFromInjectedImages(
            HealthPolicyEmiratesIDPage healthPolicyPage,
            String screenshotName) {

        selectImageFromInjectedImages(healthPolicyPage, screenshotName, IOS_EMIRATES_UPLOAD_PREFIX);
    }

    public static void selectImageFromInjectedImages(
            HealthPolicyEmiratesIDPage healthPolicyPage,
            String screenshotName,
            String iosUploadPrefix) {

        ReportStep.infoWithScreenshot("Upload option", screenshotName);

        String platform = healthPolicyPage.getDriver().getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            healthPolicyPage.clickGalleryUpload(iosUploadPrefix);
            ReportStep.infoWithScreenshot("Gallery opened", "Gallery");
            ReportStep.info("Gallery Screen");

            if (healthPolicyPage.isFirstImageDisplayed()) {
                ReportStep.infoWithScreenshot("Select first Image", "ChooseImage");
                ReportStep.info("Selecting First Image");
                healthPolicyPage.clickFirstImage();
            }
        } else {
            healthPolicyPage.clickFileUpload();
            ReportStep.infoWithScreenshot("Select file", "ChooseFile");
            healthPolicyPage.isAndroidHamburgerDisplayed();
            ReportStep.infoWithScreenshot("AndroidHamburgerMenu", "HamburgerMenu");
            healthPolicyPage.isAndroidSelectImageDisplayed();
            ReportStep.infoWithScreenshot("Select Image", "ChooseImageAndroid");
            healthPolicyPage.clickAndroidSelectImage();
        }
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
    }

    public static void returnToTermsModalFromFullTerms(MotorPolicyPage legalTermsPage) {
        legalTermsPage.clickBackArrow();
        legalTermsPage.waitForTermsModalToLoad();
    }

    public static void acceptFullTermsAndContinue(MotorPolicyPage legalTermsPage) {
        legalTermsPage.clickReadFullTermsCTA();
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

    public static void loginAndOpenJourney(
            Runnable waitForDashboardToLoad,
            BooleanSupplier dashboardDisplayed,
            BooleanSupplier addPolicyButtonDisplayed,
            String addPolicyButtonMessage,
            Runnable openJourneyAction) {

        loginAndAssertDashboard(
                waitForDashboardToLoad,
                dashboardDisplayed,
                addPolicyButtonDisplayed,
                addPolicyButtonMessage);

        openJourneyAction.run();
    }

    public static void loginAndOpenJourney(
            String email,
            Runnable waitForDashboardToLoad,
            BooleanSupplier dashboardDisplayed,
            BooleanSupplier addPolicyButtonDisplayed,
            String addPolicyButtonMessage,
            Runnable openJourneyAction) {

        loginAndAssertDashboard(
                email,
                waitForDashboardToLoad,
                dashboardDisplayed,
                addPolicyButtonDisplayed,
                addPolicyButtonMessage);

        openJourneyAction.run();
    }
}
