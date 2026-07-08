package tests.functional.sprint3;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.pages.DashboardPage;
import framework.pages.GetMotorQuotePage;
import framework.pages.ManageHealthPolicyPage;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.ViewHealthPolicyPage;
import framework.pages.WelcomePage;
import framework.reports.ReportStep;
import framework.utils.EmailUtils;

public class GetMotorQuoteTest extends BaseTest {

    private SSOLoginRegisterForgotPasswordPage ssoPage;
    private DashboardPage dashboardPage;
    private GetMotorQuotePage getMotorQuotePage;
    private ViewHealthPolicyPage viewHealthPolicyPage;
    private ManageHealthPolicyPage manageHealthPolicyPage;

    @Test(groups = { "functional", "sprint3", "getmotorquote","3sprint3" }, description = "Validate Get Motor Quote functional flow from Login page")
    public void validateGetMotorQuoteScreen() {
        ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);
        dashboardPage = createPage(DashboardPage::new);
        getMotorQuotePage = createPage(GetMotorQuotePage::new);
        WelcomePage welcomePage = createPage(WelcomePage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("nopolicy");
        String password = (String) ssoData.get("defaultPassword");


        welcomePage.clickGetStarted();

        Assert.assertTrue(dashboardPage.isMotorQuoteButtonDisplayed(), "Get Motor Quote button should be visible");
        ReportStep.infoWithScreenshot("Dashboard ready for Get Motor Quote", "GetMotorQuote_DashboardReady");

        dashboardPage.GetMotorQuoteButton();
        ReportStep.info("Navigated to Get Motor Quote screen");
        ReportStep.infoWithScreenshot("Get Motor Quote screen opened", "GetMotorQuote_ScreenOpened");

        Assert.assertTrue(getMotorQuotePage.isScreenLoaded(), "Get Motor Quote screen should be visible");
        Assert.assertTrue(getMotorQuotePage.isHeaderDisplayed(), "Header should be displayed");
        Assert.assertTrue(getMotorQuotePage.isTitleDisplayed(), "Title should be displayed");
        Assert.assertTrue(getMotorQuotePage.isMainTitleDisplayed(), "Main title should be displayed");
        Assert.assertTrue(getMotorQuotePage.isSubtitleDisplayed(), "Subtitle should be displayed");
        Assert.assertTrue(getMotorQuotePage.isOwnershipHeadingDisplayed(), "Ownership heading should be displayed");
        Assert.assertTrue(getMotorQuotePage.isAlreadyOwnOptionDisplayed(), "Already own option should be displayed");
        Assert.assertTrue(getMotorQuotePage.isGoingToBuyOptionDisplayed(), "Going to buy option should be displayed");
        Assert.assertTrue(getMotorQuotePage.isEmailFieldDisplayed(), "Email field should be displayed");
        Assert.assertTrue(getMotorQuotePage.isCountryCodeButtonDisplayed(), "Country code selector should be displayed");
        Assert.assertTrue(getMotorQuotePage.isMobileNumberFieldDisplayed(), "Mobile number field should be displayed");
        Assert.assertTrue(getMotorQuotePage.isUaePassButtonDisplayed(), "UAE Pass button should be displayed");
        Assert.assertTrue(getMotorQuotePage.isHowToUseUaePassDisplayed(), "How to use UAE Pass link should be displayed");
        Assert.assertTrue(getMotorQuotePage.isManualEntryButtonDisplayed(), "Manual entry button should be displayed");
        //Assert.assertTrue(getMotorQuotePage.isHelpFabDisplayed(), "Help FAB should be displayed");

        getMotorQuotePage.clickAlreadyOwnOption();
        Assert.assertTrue(getMotorQuotePage.isAlreadyOwnOptionSelected(), "Already own option should be selected");

        getMotorQuotePage.clickGoingToBuyOption();
        Assert.assertTrue(getMotorQuotePage.isGoingToBuyOptionSelected(), "Going to buy option should be selected");

        getMotorQuotePage.enterEmailAddress(EmailUtils.generateRandomEmail());
        getMotorQuotePage.enterMobileNumber("509123456");

        ssoPage.closeKeyboardIfVisible();

        getMotorQuotePage.clickManualEntryButton();
        ReportStep.info("Enter Manually button clicked successfully");
        ReportStep.infoWithScreenshot("Get Motor Quote after manual entry click", "GetMotorQuote_ManualEntryClicked");

        getMotorQuotePage.isBannerDisplayed();

    //     getMotorQuotePage.clickBackButtonBanner();

    //     Assert.assertTrue(getMotorQuotePage.isManualEntryButtonDisplayed(), "Manual entry button should be displayed");

    //     getMotorQuotePage.clickBackButton();

    //    Assert.assertTrue(dashboardPage.isMotorQuoteButtonDisplayed(), "Get Motor Quote button should be visible");
    //    ReportStep.infoWithScreenshot("Returned to dashboard from Get Motor Quote", "GetMotorQuote_ReturnDashboard");

        
    }

    @Test(groups = { "functional", "sprint3", "getmotorquote1","3sprint3" }, description = "Validate Get Motor Quote functional flow from view health policy")
    public void validateGetMotorQuoteScreenUnderHealthPolicy() {
       ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);
        dashboardPage = createPage(DashboardPage::new);
        viewHealthPolicyPage = createPage(ViewHealthPolicyPage::new);
        manageHealthPolicyPage = createPage(ManageHealthPolicyPage::new);
        getMotorQuotePage = createPage(GetMotorQuotePage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
          
        });

        dashboardPage.isDashboardDisplayed();
        ReportStep.infoWithScreenshot("Dashboard with Full Policy", "Dashboard first screen");

        dashboardPage.linkedHealthPolicyButton();
        try { Thread.sleep(5000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
       // viewHealthPolicyPage.clickReadFullTCButton();
         try { Thread.sleep(5000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        ReportStep.infoWithScreenshot("Health T&C page", "HealthLinked");
        viewHealthPolicyPage.clickTCAgreeButton();
         try { Thread.sleep(5000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        Assert.assertTrue(viewHealthPolicyPage.isHealthCardHeadingDisplayed(), "Health Card Heading is not Available");
        ReportStep.infoWithScreenshot("Health Policy page", "HealthPolicy");
        
        viewHealthPolicyPage.scrollToGetMotorQuote();
        ReportStep.infoWithScreenshot("Health Policy scroll", "HealthPolicyScroll");
        viewHealthPolicyPage.clickGetMotorQuoteTab();
        ReportStep.info("Navigated to Get Motor Quote screen");
        ReportStep.infoWithScreenshot("Get Motor Quote from Health Policy", "GetMotorQuote_FromHealthPolicy");

        Assert.assertTrue(getMotorQuotePage.isScreenLoaded(), "Get Motor Quote screen should be visible");
        Assert.assertTrue(getMotorQuotePage.isHeaderDisplayed(), "Header should be displayed");
        Assert.assertTrue(getMotorQuotePage.isTitleDisplayed(), "Title should be displayed");
        Assert.assertTrue(getMotorQuotePage.isMainTitleDisplayed(), "Main title should be displayed");
        Assert.assertTrue(getMotorQuotePage.isSubtitleDisplayed(), "Subtitle should be displayed");
        Assert.assertTrue(getMotorQuotePage.isOwnershipHeadingDisplayed(), "Ownership heading should be displayed");
        Assert.assertTrue(getMotorQuotePage.isAlreadyOwnOptionDisplayed(), "Already own option should be displayed");
        Assert.assertTrue(getMotorQuotePage.isGoingToBuyOptionDisplayed(), "Going to buy option should be displayed");
        Assert.assertTrue(getMotorQuotePage.isEmailFieldDisplayed(), "Email field should be displayed");
        Assert.assertTrue(getMotorQuotePage.isCountryCodeButtonDisplayed(), "Country code selector should be displayed");
        Assert.assertTrue(getMotorQuotePage.isMobileNumberFieldDisplayed(), "Mobile number field should be displayed");
        Assert.assertTrue(getMotorQuotePage.isUaePassButtonDisplayed(), "UAE Pass button should be displayed");
        Assert.assertTrue(getMotorQuotePage.isHowToUseUaePassDisplayed(), "How to use UAE Pass link should be displayed");
        Assert.assertTrue(getMotorQuotePage.isManualEntryButtonDisplayed(), "Manual entry button should be displayed");
        //Assert.assertTrue(getMotorQuotePage.isHelpFabDisplayed(), "Help FAB should be displayed");

        getMotorQuotePage.clickAlreadyOwnOption();
        Assert.assertTrue(getMotorQuotePage.isAlreadyOwnOptionSelected(), "Already own option should be selected");
        ReportStep.infoWithScreenshot("already own option clicked", "GetMotorQuote_FrlthPolicy_ManualEntryClicked");

        getMotorQuotePage.clickGoingToBuyOption();
        Assert.assertTrue(getMotorQuotePage.isGoingToBuyOptionSelected(), "Going to buy option should be selected");

        getMotorQuotePage.enterEmailAddress(EmailUtils.generateRandomEmail());
        getMotorQuotePage.enterMobileNumber("509123456");

        ssoPage.closeKeyboardIfVisible();
         ReportStep.infoWithScreenshot("Get Motor Quote from Health Policy after manual entry click", "GetMotorQuote_FromHealthPolicy_ManualEntryClicked");

        getMotorQuotePage.clickManualEntryButton();
        ReportStep.info("Enter Manually button clicked successfully");
       

        getMotorQuotePage.isBannerDisplayed();

        ReportStep.infoWithScreenshot("Get Motor Quote from Health Policy after manual entry click", "GetMotorQuote_ManualEntryClicked");

    //     getMotorQuotePage.clickBackButtonBanner();

    //     Assert.assertTrue(getMotorQuotePage.isManualEntryButtonDisplayed(), "Manual entry button should be displayed");

    //     getMotorQuotePage.clickBackButton();

    //     Assert.assertTrue(viewHealthPolicyPage.isHealthCardHeadingDisplayed(), "Health Card Heading is not Available");
    //     ReportStep.infoWithScreenshot("Health Policy page after returning from Get Motor Quote", "HealthPolicy_AfterGetMotorQuoteReturn");   
     }        
}
