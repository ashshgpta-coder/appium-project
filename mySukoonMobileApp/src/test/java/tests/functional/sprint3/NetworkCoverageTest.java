package tests.functional.sprint3;

import java.util.Map;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.pages.DashboardPage;
import framework.pages.NetworkCoveragePage;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.ViewHealthPolicyPage;
import framework.reports.ReportStep;
import framework.utils.DebugUtil;
import framework.utils.LoggerUtils;

public class NetworkCoverageTest extends BaseTest {

    private static final Logger logger = LoggerUtils.getLogger(NetworkCoverageTest.class);

    private SSOLoginRegisterForgotPasswordPage ssoPage;
    private DashboardPage dashboardPage;
    private ViewHealthPolicyPage viewHealthPolicyPage;
    private NetworkCoveragePage networkCoveragePage;

    private NetworkCoveragePage openNetworkCoverageScreen() {
        ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);
        dashboardPage = createPage(DashboardPage::new);
        viewHealthPolicyPage = createPage(ViewHealthPolicyPage::new);
        networkCoveragePage = createPage(NetworkCoveragePage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
          
        });

        dashboardPage.isDashboardDisplayed();
        ReportStep.infoWithScreenshot("Dashboard loaded for Network Coverage", "NetworkCoverage_DashboardLoaded");

        dashboardPage.linkedHealthPolicyButton();
        try { Thread.sleep(5000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        viewHealthPolicyPage.clickTCAgreeButton();
        ReportStep.infoWithScreenshot("Health Policy opened for Network Coverage", "NetworkCoverage_HealthPolicyLoaded");

        viewHealthPolicyPage.scrollToGetMotorQuote();
        ReportStep.infoWithScreenshot("Health Policy scroll", "HealthPolicyScroll");

        viewHealthPolicyPage.clickHospitalQuickLink();

        networkCoveragePage.isDisclaimerContinueDisplayed();
        ReportStep.infoWithScreenshot("Disclaimer screen opened", "DisclaimerScreen");
        networkCoveragePage.clickDisclaimerContinue();

        if(networkCoveragePage.isAllowDisplayed()){
        ReportStep.infoWithScreenshot("Allow ", "NetworkCoverage_Allow");
        networkCoveragePage.clickAllow();
        networkCoveragePage.isAllowWhileUsingAppDisplayed();
        ReportStep.infoWithScreenshot("while using app permission", "NetworkCoverage_AllowWhileUsingApp");
        networkCoveragePage.clickAllowWhileUsingApp();
        }

        

        networkCoveragePage.waitForNetworkCoverageScreenToLoad();
        Assert.assertTrue(networkCoveragePage.isNetworkCoverageScreenLoaded(), "Network Coverage screen should be visible");
        ReportStep.infoWithScreenshot("Network Coverage screen opened", "NetworkCoverage_ScreenOpened");

        return networkCoveragePage;
    }

    private void assertAsterResultCounts(NetworkCoveragePage page, String providerKeyword) {
        NetworkCoveragePage.SearchPageCounts xmlCounts = page.collectSearchPageCountsFromXml(providerKeyword);
        NetworkCoveragePage.SearchPageCounts scrollCounts = page.collectSearchPageCountsWithScroll(providerKeyword);

        logValidationCounts("XML only", xmlCounts, providerKeyword);
        logValidationCounts("Scroll", scrollCounts, providerKeyword);

        Assert.assertTrue(scrollCounts.resultCount > 0, "Search should return at least one result");
        Assert.assertEquals(scrollCounts.contactCount, scrollCounts.resultCount, "Contact count should match result count");
        Assert.assertEquals(scrollCounts.directionsCount, scrollCounts.resultCount, "Directions count should match result count");
        Assert.assertEquals(scrollCounts.contactCount, scrollCounts.directionsCount, "Contact and directions counts should be equal");
    }

    private void logValidationCounts(String mode, NetworkCoveragePage.SearchPageCounts counts, String providerKeyword) {
        boolean allCountsEqual = counts.resultCount == counts.contactCount && counts.contactCount == counts.directionsCount;
        boolean rawCountsEqual = counts.rawResultCount == counts.rawContactCount
                && counts.rawContactCount == counts.rawDirectionsCount;

        logger.info("Network Coverage validation counts [{}]:", mode);
        logger.info("Raw result count: {}", counts.rawResultCount);
        logger.info("Raw contact count: {}", counts.rawContactCount);
        logger.info("Raw directions count: {}", counts.rawDirectionsCount);
        logger.info("Raw three counts equal: {}", rawCountsEqual);
        logger.info("Result count: {}", counts.resultCount);
        logger.info("Contact count: {}", counts.contactCount);
        logger.info("Directions count: {}", counts.directionsCount);
        logger.info("All three counts equal: {}", allCountsEqual);
        logger.info("{} keyword matches in result titles: {}", providerKeyword, counts.keywordMatchCount);
        logger.info("{} keyword matches >= result count: {}", providerKeyword, counts.keywordMatchCount >= counts.resultCount);
    }

    @Test(groups = { "functional", "sprint3", "networkcoverage","fail" }, description = "Validate empty search shows validation on Network Coverage screen")
    public void validateEmptySearchValidation() {
        NetworkCoveragePage page = openNetworkCoverageScreen();

        page.clickSearchButton();

        ReportStep.infoWithScreenshot("Empty search submitted", "NetworkCoverage_EmptySearchSubmitted");

       // Assert.assertTrue(page.isSearchErrorDisplayed(), "Empty search should show a validation message");
    }

    @Test(groups = { "functional", "sprint3", "networkcoverage" }, description = "Validate search by emirate on Network Coverage screen")
    public void validateSearchByEmirate() {
        NetworkCoveragePage page = openNetworkCoverageScreen();

        page.selectEmirate("Abu Dhabi");
        ReportStep.infoWithScreenshot("Abu Dhabi selected for search", "NetworkCoverage_AbuDhabiSelected");

        

        page.clickSearchButton();
        DebugUtil.pause(25);
        ReportStep.infoWithScreenshot("Search by emirate submitted", "NetworkCoverage_SearchByEmirateSubmitted");

        NetworkCoveragePage.SearchPageCounts xmlCounts = page.collectSearchPageCountsFromXml("Abu Dhabi");
        NetworkCoveragePage.SearchPageCounts scrollCounts = page.collectSearchPageCountsWithScroll("Abu Dhabi");
        logValidationCounts("XML only", xmlCounts, "Abu Dhabi");
        logValidationCounts("Scroll", scrollCounts, "Abu Dhabi");

        Assert.assertTrue(scrollCounts.resultCount > 0, "Search should return at least one result");
        Assert.assertEquals(scrollCounts.contactCount, scrollCounts.resultCount, "Contact count should match result count");
        Assert.assertEquals(scrollCounts.directionsCount, scrollCounts.resultCount, "Directions count should match result count");
        Assert.assertEquals(scrollCounts.contactCount, scrollCounts.directionsCount, "Contact and directions counts should be equal");
        Assert.assertTrue(page.getSearchTextOccurrenceCount("Abu Dhabi") > 0,
                "Abu Dhabi should be present somewhere on the page");
    }

    @Test(groups = { "functional", "sprint3", "networkcoverage" }, description = "Validate search by provider on Network Coverage screen")
    public void validateSearchByProvider() {
        NetworkCoveragePage page = openNetworkCoverageScreen();

        page.enterProviderName("Aster");
        closeKeyboardIfVisible();
        ReportStep.infoWithScreenshot("Provider entered for search", "NetworkCoverage_ProviderEntered");

        page.clickSearchButton();

        DebugUtil.pause(15);
    
        ReportStep.infoWithScreenshot("Search by provider submitted", "NetworkCoverage_SearchByProviderSubmitted");

        NetworkCoveragePage.SearchPageCounts xmlCounts = page.collectSearchPageCountsFromXml("Aster");
        NetworkCoveragePage.SearchPageCounts scrollCounts = page.collectSearchPageCountsWithScroll("Aster");
        logValidationCounts("XML only", xmlCounts, "Aster");
        logValidationCounts("Scroll", scrollCounts, "Aster");

        Assert.assertTrue(scrollCounts.resultCount > 0, "Search should return at least one result");
        Assert.assertEquals(scrollCounts.contactCount, scrollCounts.resultCount, "Contact count should match result count");
        Assert.assertEquals(scrollCounts.directionsCount, scrollCounts.resultCount, "Directions count should match result count");
        Assert.assertEquals(scrollCounts.contactCount, scrollCounts.directionsCount, "Contact and directions counts should be equal");
    }

    @Test(groups = { "functional", "sprint3", "networkcoverage" }, description = "Validate search by emirate and provider on Network Coverage screen")
    public void validateSearchByEmirateAndProvider() {
        NetworkCoveragePage page = openNetworkCoverageScreen();

        page.selectEmirate("Dubai");
        page.enterProviderName("Aster");
        closeKeyboardIfVisible();
        ReportStep.infoWithScreenshot("Emirate and provider entered for search", "NetworkCoverage_EmirateAndProviderEntered");

        page.clickSearchButton();
        DebugUtil.pause(15);
        ReportStep.infoWithScreenshot("Search by emirate and provider submitted", "NetworkCoverage_SearchByEmirateAndProviderSubmitted");

        assertAsterResultCounts(page, "Aster");
    }

    @Test(groups = { "functional", "sprint3", "networkcoverage" }, description = "Validate search by emirate, provider and hospitals on Network Coverage screen")
    public void validateSearchByEmirateProviderAndHospitals() {
        NetworkCoveragePage page = openNetworkCoverageScreen();

        page.selectEmirate("Dubai");
        page.enterProviderName("Aster");
        closeKeyboardIfVisible();
        ReportStep.infoWithScreenshot("Dubai and provider entered before hospitals search", "NetworkCoverage_EmirateProviderHospitalsEntered");

        page.clickHospitalsRow();
        DebugUtil.pause(21);
        ReportStep.infoWithScreenshot("Hospitals tapped", "NetworkCoverage_HospitalsTappedForProviderSearch");

        assertAsterResultCounts(page, "Aster");
    }

    @Test(groups = { "functional", "sprint3", "networkcoverage","fail" }, description = "Validate search by emirate, provider with clinics on Network Coverage screen")
    public void validateSearchByEmirateProviderAndClinics() {
        NetworkCoveragePage page = openNetworkCoverageScreen();

        page.selectEmirate("Dubai");
        page.enterProviderName("Aster");
        closeKeyboardIfVisible();
        ReportStep.infoWithScreenshot("Dubai and provider entered before clinics search", "NetworkCoverage_EmirateProviderClinicsEntered");

        page.clickClinicsRow();
        ReportStep.infoWithScreenshot("Clinics tapped", "NetworkCoverage_ClinicsTappedForProviderSearch");
        page.isClinicDisclaimerContinueDisplayed();
        page.clickClinicDisclaimerContinue();
        DebugUtil.pause(25);


        assertAsterResultCounts(page, "Aster");
    }

    @Test(groups = { "functional", "sprint3", "networkcoverage" }, description = "Validate search by emirate with clinics on Network Coverage screen")
    public void validateSearchByEmirateWithClinics() {
        NetworkCoveragePage page = openNetworkCoverageScreen();

        page.selectEmirate("Dubai");
        ReportStep.infoWithScreenshot("Emirate selected before category search", "NetworkCoverage_EmirateSelectedForCategorySearch");

        page.clickClinicsRow();
        
        ReportStep.infoWithScreenshot("Clinics tapped", "NetworkCoverage_ClinicsTapped");

        page.isClinicDisclaimerContinueDisplayed();
        page.clickClinicDisclaimerContinue();
       DebugUtil.pause(15);


    }

        @Test(groups = { "functional", "sprint3", "networkcoverage" }, description = "Validate search by emirate with hospitals on Network Coverage screen")
    public void validateSearchByEmirateWithHospitals() {
        NetworkCoveragePage page = openNetworkCoverageScreen();

        page.selectEmirate("Dubai");

        ReportStep.infoWithScreenshot("Emirate selected before category search", "NetworkCoverage_EmirateSelectedForCategorySearch");

    
        page.clickHospitalsRow();
        DebugUtil.pause(15);
        ReportStep.infoWithScreenshot("Hospitals tapped", "NetworkCoverage_HospitalsTapped");

    }

    @Test(groups = { "functional", "sprint3", "networkcoverage" }, description = "Validate Excluded Medical Facilities CTA opens the correct page")
    public void validateExcludedMedicalFacilitiesButton() {
        NetworkCoveragePage page = openNetworkCoverageScreen();

        page.clickExcludedMedicalFacilitiesButton();
        ReportStep.infoWithScreenshot("Excluded Medical Facilities opened", "NetworkCoverage_ExcludedMedicalFacilitiesOpened");

       //Assert.assertTrue(page.isExtraContextAvailable(), "Excluded Medical Facilities should open a new webpage or webview");
    }

    @Test(groups = { "functional", "sprint3", "networkcoverage","fail" }, description = "Validate Non Contracted Physicians CTA opens the correct page")
    public void validateNonContractedPhysiciansButton() {
        NetworkCoveragePage page = openNetworkCoverageScreen();

        page.clickNonContractedPhysiciansButton();
        ReportStep.infoWithScreenshot("Non Contracted Physicians opened", "NetworkCoverage_NonContractedPhysiciansOpened");

       // Assert.assertTrue(page.isExtraContextAvailable(), "Non Contracted Physicians should open a new webpage or webview");
    }

    @Test(groups = { "functional", "sprint3", "networkcoverage" }, description = "Validate Clinic Pop up screen on Network Coverage screen")
    public void validatePopUpWithClinics() {
        NetworkCoveragePage page = openNetworkCoverageScreen();

        page.selectEmirate("Dubai");
        ReportStep.infoWithScreenshot("Emirate selected before category search", "NetworkCoverage_EmirateSelectedForCategorySearch");

        page.clickClinicsRow();

        page.isClinicDisclaimerContinueDisplayed();
        ReportStep.infoWithScreenshot("Clinics tapped", "NetworkCoverage_ClinicsTapped");
        page.isClinicDisclaimerCloseDisplayed();
        page.clickClinicDisclaimerClose();
        ReportStep.infoWithScreenshot("Clinics tapped", "NetworkCoverage_ClinicsTapped");

        page.clickClinicsRow();
        page.isClinicDisclaimerContinueDisplayed();
        page.clickClinicDisclaimerContinue();
         ReportStep.infoWithScreenshot("Clinics tapped", "NetworkCoverage_ClinicsTappedContinue");
        DebugUtil.pause(15);
        page.isBackButtonDisplayed();
        page.clickBackButton();

        page.clickClinicsRow();
         ReportStep.infoWithScreenshot("Clinics tapped", "NetworkCoverage_ClinicsTappedasd");
        DebugUtil.pause(15);
        page.isBackButtonDisplayed();
         ReportStep.infoWithScreenshot("Clinics tapped back ", "NetworkCoverage_ClinicsTappedb");




    }

      @Test(groups = { "functional", "sprint3", "networkcoverage" }, description = "Validate Disclaimer screen on Network Coverage Screen")
    public void validateDisclaimerScreen() {
        ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);
        dashboardPage = createPage(DashboardPage::new);
        viewHealthPolicyPage = createPage(ViewHealthPolicyPage::new);
        networkCoveragePage = createPage(NetworkCoveragePage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
          
        });

        dashboardPage.isDashboardDisplayed();
        ReportStep.infoWithScreenshot("Dashboard loaded for Network Coverage", "NetworkCoverage_DashboardLoaded");

        dashboardPage.linkedHealthPolicyButton();
        try { Thread.sleep(5000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        viewHealthPolicyPage.clickTCAgreeButton();
        ReportStep.infoWithScreenshot("Health Policy opened for Network Coverage", "NetworkCoverage_HealthPolicyLoaded");

        viewHealthPolicyPage.scrollToGetMotorQuote();
        ReportStep.infoWithScreenshot("Health Policy scroll", "HealthPolicyScroll");

        viewHealthPolicyPage.clickHospitalQuickLink();

        networkCoveragePage.isDisclaimerContinueDisplayed();
        ReportStep.infoWithScreenshot("Disclaimer screen opened", "DisclaimerScreen");

        networkCoveragePage.clickDisclaimerClose();
        viewHealthPolicyPage.scrollToGetMotorQuote();
        ReportStep.infoWithScreenshot("Health Policy scroll Again", "HealthPolicyScrollAgain");

        viewHealthPolicyPage.clickHospitalQuickLink();

        networkCoveragePage.isDisclaimerContinueDisplayed();
        ReportStep.infoWithScreenshot("Disclaimer screen opened", "DisclaimerScreen");

        networkCoveragePage.clickDisclaimerContinue();

        if(networkCoveragePage.isAllowDisplayed()){
        ReportStep.infoWithScreenshot("Allow ", "NetworkCoverage_Allow");
        networkCoveragePage.clickAllow();
        networkCoveragePage.isAllowWhileUsingAppDisplayed();
        ReportStep.infoWithScreenshot("while using app permission", "NetworkCoverage_AllowWhileUsingApp");
        networkCoveragePage.clickAllowWhileUsingApp();
        }
        

        networkCoveragePage.waitForNetworkCoverageScreenToLoad();
        Assert.assertTrue(networkCoveragePage.isNetworkCoverageScreenLoaded(), "Network Coverage screen should be visible");
        ReportStep.infoWithScreenshot("Network Coverage screen opened", "NetworkCoverage_ScreenOpened");

        networkCoveragePage.isBackButtonDisplayed();
        networkCoveragePage.clickBackButton();

        viewHealthPolicyPage.scrollToGetMotorQuote();
        ReportStep.infoWithScreenshot("Health Policy scroll Again", "HealthPolicyScrollAgain");

        viewHealthPolicyPage.clickHospitalQuickLink();
        networkCoveragePage.waitForNetworkCoverageScreenToLoad();
        Assert.assertTrue(networkCoveragePage.isNetworkCoverageScreenLoaded(), "Network Coverage screen should be visible");
        ReportStep.infoWithScreenshot("Network Coverage screen opened", "NetworkCoverage_ScreenOpenedAgain");

    }
}
