package tests.functional.sprint3;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import data.DataLoader;
import framework.base.BaseVisualTest;
import framework.flows.AuthFlow;
import framework.pages.DashboardPage;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.reports.ReportStep;

public class DashboardTest extends BaseVisualTest {

    private SSOLoginRegisterForgotPasswordPage ssoPage;
    private DashboardPage dashboardPage;

    @Test(groups = { "functional", "sprint3", "dashboard" }, description = "Validate no-policy dashboard state and explore product entry points")
    public void dashboardScreen_NopolicyState() {
        ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);
        dashboardPage = createPage(DashboardPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("nopolicy");
        String password = (String) ssoData.get("defaultPassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
            if (ssoPage.isSkipForNowButtonPresent()) {
                ssoPage.clickBiometricCloseButton();
            }
        });

        dashboardPage.waitForDashboardToLoad();
        ReportStep.infoWithScreenshot("Dashboard with No Policy", "Dashboard first screen");

        dashboardPage.clickhealthPolicyBanner();
        Assert.assertTrue(dashboardPage.isLegalTermsOfUseDisplayed(), "Health policy details should be displayed");
        dashboardPage.clickBackButton();

        dashboardPage.clickmotorPolicyBanner();
        Assert.assertTrue(dashboardPage.isLegalTermsOfUseDisplayed(), "Motor policy details should be displayed");
        dashboardPage.clickBackButton();

        dashboardPage.clickGoSaverPolicyBanner();
        Assert.assertTrue(dashboardPage.isLegalTermsOfUseDisplayed(), "GoSaver policy details should be displayed");
        dashboardPage.clickBackButton();

        dashboardPage.ViewAllButton();
        Assert.assertTrue(dashboardPage.isMotorComprehensiveCardDisplayed(), "Motor Comprehensive Card is not Available");
        Assert.assertTrue(dashboardPage.isTravelEasyCardDsiplayed(), "Travel Easy Card is not Available");
        Assert.assertTrue(dashboardPage.isandroidHomeUmbrellaCardDisplayed(), "Home Umbrella Card is not Available");

        dashboardPage.GoBackFromExploreProduct();
        ReportStep.info("Validated Explore Product Successfully");

        dashboardPage.scrollToRoadSideAssistance();
        dashboardPage.RoadSideAssistanceCard();
        Assert.assertTrue(dashboardPage.isUaeButtonDisplayed(), "UAE card should be displayed");
        Assert.assertTrue(dashboardPage.isOutsideUaeButtonDisplayed(), "Outside UAE card should be displayed");
        dashboardPage.RoadSideAssistanceBackButton();

        dashboardPage.GetMotorQuoteButton();
        Assert.assertTrue(dashboardPage.isGetMotorQuoteTitleDisplayed(), "Get Motor Quote should be opened");
    }

    @Test(groups = { "functional", "sprint3", "dashboard" }, description = "Validate dashboard state when Health, Motor and GoSaver policies are linked")
    public void dashboardScreen_AllPoliciesAvailableState() {
        ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);
        dashboardPage = createPage(DashboardPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
            if (ssoPage.isSkipForNowButtonPresent()) {
                ssoPage.clickBiometricCloseButton();
            }
        });

        dashboardPage.waitForDashboardToLoad();
        Assert.assertTrue(dashboardPage.isHealthPolicyLinked(), "Linked Health Policy is not available");
        Assert.assertTrue(dashboardPage.isMotorPolicyLinked(), "Linked Motor Policy is not available");
        Assert.assertTrue(dashboardPage.isGoSaverPolicyLinked(), "Linked GoSaver Policy is not available");

        ReportStep.infoWithScreenshot("Dashboard with Full Policy", "Dashboard first screen");

        dashboardPage.linkedHealthPolicyButton();
        Assert.assertTrue(dashboardPage.isLegalTermsOfUseDisplayed(), "Health policy terms should be displayed");
        dashboardPage.linkedPolicyBackButton();

        dashboardPage.linkedMotorPolicyButton();
        Assert.assertTrue(dashboardPage.isLegalTermsOfUseDisplayed(), "Motor policy terms should be displayed");
        dashboardPage.linkedPolicyBackButton();

        dashboardPage.linkedGoSaverPolicyButton();
        Assert.assertTrue(dashboardPage.isLegalTermsOfUseDisplayed(), "GoSaver policy terms should be displayed");
        dashboardPage.linkedPolicyBackButton();
    }
}
