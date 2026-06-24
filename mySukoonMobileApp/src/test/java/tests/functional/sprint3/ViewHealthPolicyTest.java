package tests.functional.sprint3;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import data.DataLoader;
import framework.base.BaseVisualTest;
import framework.driver.DriverManager;
import framework.flows.AuthFlow;
import framework.pages.DashboardPage;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.ViewHealthPolicyPage;
import framework.reports.ReportStep;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class ViewHealthPolicyTest extends BaseVisualTest {

    private SSOLoginRegisterForgotPasswordPage ssoPage;
    private DashboardPage dashboardPage;
    private ViewHealthPolicyPage viewHealthPolicyPage;

    @Test(groups = { "functional", "sprint3", "viewhealth" }, description = "Validate View Health Policy details from Dashboard")
    public void dashboardScreen_NopolicyState() {
        AppiumDriver driver = DriverManager.getDriver();
        ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);
        dashboardPage = createPage(DashboardPage::new);
        viewHealthPolicyPage = createPage(ViewHealthPolicyPage::new);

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
        ReportStep.infoWithScreenshot("Dashboard with Full Policy", "Dashboard first screen");

        dashboardPage.linkedHealthPolicyButton();
        viewHealthPolicyPage.clickReadFullTCButton();
        viewHealthPolicyPage.clickTCAgreeButton();
        Assert.assertTrue(viewHealthPolicyPage.isHealthCardHeadingDisplayed(), "Health Card Heading is not Available");
        Assert.assertTrue(viewHealthPolicyPage.isCardnumberTitleDsiplayed(), "Card Number is not Available");
        Assert.assertTrue(viewHealthPolicyPage.isEmiratesIdTitleDisplayed(), "Emirates ID is not Available");

        viewHealthPolicyPage.clickDownloadHealthCardButton();
        viewHealthPolicyPage.clickShowCardBackButton();
        viewHealthPolicyPage.clickShowCardBackButton();

        String platform = driver.getCapabilities().getPlatformName().name();
        if (platform.equalsIgnoreCase("android")) {
            viewHealthPolicyPage.clickCardZoomButton();
            viewHealthPolicyPage.KeyboardBack();
            viewHealthPolicyPage.clickCardShareButton();
            viewHealthPolicyPage.waitForShareSheetToOpen();
            viewHealthPolicyPage.KeyboardBack();
            viewHealthPolicyPage.clickCardDownloadButton();
            ((AndroidDriver) driver).activateApp("ae.tameen.myoic.stg");
        }

        viewHealthPolicyPage.clickCardCloseButton();
        viewHealthPolicyPage.clickPharmacyClaimsTab();
        viewHealthPolicyPage.clickMyClaimsTab();
        viewHealthPolicyPage.scrollToGetMotorQuote();
        viewHealthPolicyPage.clickManageHealthPolicyTab();
        Assert.assertTrue(viewHealthPolicyPage.isManageHealthPolicyTitleDisplayed(), "Manage Health Policy Title is not available");
        viewHealthPolicyPage.clickManageHealthPolicyBackButton();

        viewHealthPolicyPage.clickFindBranchQuickLinks();
        viewHealthPolicyPage.findBranchScript();
        viewHealthPolicyPage.clickLocateABranchBackButton();

        viewHealthPolicyPage.clickDoctorAccessQuickLinks();
        viewHealthPolicyPage.returnToSukoonApp();

        viewHealthPolicyPage.clickGetMotorQuoteTab();
        ReportStep.info("Validated the Motor Quote Successfully");
    }
}
