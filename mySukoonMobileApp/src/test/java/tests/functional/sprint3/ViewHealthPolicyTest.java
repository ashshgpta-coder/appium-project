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
import framework.pages.ManageHealthPolicyPage;
import framework.reports.ReportStep;
import framework.utils.DebugUtil;
import io.appium.java_client.AppiumDriver;

public class ViewHealthPolicyTest extends BaseVisualTest {

    private SSOLoginRegisterForgotPasswordPage ssoPage;
    private DashboardPage dashboardPage;
    private ViewHealthPolicyPage viewHealthPolicyPage;
    private ManageHealthPolicyPage manageHealthPolicyPage;
    

    @Test(groups = { "functional", "sprint3", "viewhealth","3sprint3" }, description = "Validate View Health Policy details from Dashboard")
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
          
        });

        dashboardPage.isDashboardDisplayed();
        ReportStep.infoWithScreenshot("Dashboard with Full Policy", "Dashboard first screen");

        dashboardPage.linkedHealthPolicyButton();
        DebugUtil.pause(5);
        //viewHealthPolicyPage.clickReadFullTCButton();
        ReportStep.infoWithScreenshot("Health T&C page", "HealthLinked");
        viewHealthPolicyPage.clickTCAgreeButton();
        DebugUtil.pause(5);
        Assert.assertTrue(viewHealthPolicyPage.isHealthCardHeadingDisplayed(), "Health Card Heading is not Available");
        Assert.assertTrue(viewHealthPolicyPage.isCardnumberTitleDsiplayed(), "Card Number is not Available");
        Assert.assertTrue(viewHealthPolicyPage.isEmiratesIdTitleDisplayed(), "Emirates ID is not Available");
        ReportStep.infoWithScreenshot("Health Policy page", "HealthPolicy");

        viewHealthPolicyPage.clickDownloadHealthCardButton();
        
        ReportStep.infoWithScreenshot("Health Policy Download card page", "HealthPolicyCard");
        viewHealthPolicyPage.clickShowCardBackButton();
        ReportStep.infoWithScreenshot("Health Policy BackCard", "HealthPolicyBackCard");
        viewHealthPolicyPage.clickShowCardBackButton();

        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("android")) {
            viewHealthPolicyPage.clickCardZoomButton();
            ReportStep.infoWithScreenshot("Health Policy Zoom", "HealthPolicyZoom");
            viewHealthPolicyPage.KeyboardBack();
            viewHealthPolicyPage.clickCardShareButton();
            viewHealthPolicyPage.waitForShareSheetToOpen();
            ReportStep.infoWithScreenshot("Health Policy Card share", "HealthPolicycardshare");
            viewHealthPolicyPage.KeyboardBack();

            viewHealthPolicyPage.clickCardDownloadButton();
            ReportStep.infoWithScreenshot("Health Policy Card download button", "HealthPolicycarddownload");
            viewHealthPolicyPage.clickCardDownloadOkButton();
        }

        viewHealthPolicyPage.clickCardCloseButton();
        ReportStep.infoWithScreenshot("Health Policy Card close", "HealthPolicycardclose");
        viewHealthPolicyPage.clickPharmacyClaimsTab();
        ReportStep.infoWithScreenshot("Health Policy pharmacy", "HealthPolicyPharmacy");
        viewHealthPolicyPage.clickMyClaimsTab();
        ReportStep.infoWithScreenshot("Health Policy My claims", "HealthPolicyMyClaims");
        viewHealthPolicyPage.scrollToGetMotorQuote();
        ReportStep.infoWithScreenshot("Health Policy scroll", "HealthPolicyScroll");
        viewHealthPolicyPage.clickManageHealthPolicyTab();

        Assert.assertTrue(viewHealthPolicyPage.isManageHealthPolicyTitleDisplayed(), "Manage Health Policy Title is not available");
        ReportStep.infoWithScreenshot("Health Policy manage", "HealthPolicyManage");

        viewHealthPolicyPage.clickManageHealthPolicyBackButton();

        viewHealthPolicyPage.clickFindBranchQuickLinks();
        ReportStep.infoWithScreenshot("Health Policy Find Branch", "HealthPolicyFindBranch");
        viewHealthPolicyPage.findBranchScript();
        ReportStep.infoWithScreenshot("Health Policy Branch", "HealthPolicyBranch");
        viewHealthPolicyPage.clickLocateABranchBackButton();

        viewHealthPolicyPage.clickDoctorAccessQuickLinks();
        ReportStep.infoWithScreenshot("Health Policy DoctorAccessLinks", "HealthPolicydoctor");
        viewHealthPolicyPage.returnToSukoonApp();

        viewHealthPolicyPage.clickGetMotorQuoteTab();
        ReportStep.info("Validated the Motor Quote Successfully");
        ReportStep.infoWithScreenshot("Health Policy GetMotor", "HealthPolicyGetMotor");
        ReportStep.infoWithScreenshot("Health Policy Get Motor Quote screen", "HealthPolicyGetMotorScreen");

    }

    @Test(groups = { "functional", "sprint3", "viewhealth", "managehealth","3sprint3" }, description = "Validate Manage Health Policy - Manage Dependent")
    public void manageHealthPolicyDependent() {

        ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);
        dashboardPage = createPage(DashboardPage::new);
        viewHealthPolicyPage = createPage(ViewHealthPolicyPage::new);
        manageHealthPolicyPage = createPage(ManageHealthPolicyPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");
        String bankBranch = String.join(" ", java.util.stream.IntStream.range(0, 6)
                .mapToObj(i -> java.util.UUID.randomUUID().toString().substring(0, 4))
                .toList());

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
          
        });

        dashboardPage.isDashboardDisplayed();
        ReportStep.infoWithScreenshot("Dashboard with Full Policy", "Dashboard first screen");

        dashboardPage.linkedHealthPolicyButton();
        DebugUtil.pause(5);
       // viewHealthPolicyPage.clickReadFullTCButton();
        DebugUtil.pause(5);
        ReportStep.infoWithScreenshot("Health T&C page", "HealthLinked");
        viewHealthPolicyPage.clickTCAgreeButton();
         DebugUtil.pause(5);
        Assert.assertTrue(viewHealthPolicyPage.isHealthCardHeadingDisplayed(), "Health Card Heading is not Available");
        ReportStep.infoWithScreenshot("Health Policy page", "HealthPolicy");
        
        viewHealthPolicyPage.scrollToGetMotorQuote();
        ReportStep.infoWithScreenshot("Health Policy scroll", "HealthPolicyScroll");
        viewHealthPolicyPage.clickManageHealthPolicyTab();
        Assert.assertTrue(viewHealthPolicyPage.isManageHealthPolicyTitleDisplayed(), "Manage Health Policy Title is not available");
        ReportStep.infoWithScreenshot("Health Policy manage", "HealthPolicyManager");


        // Manage health policy - sub component

        // MANAGE DEPENDANT

        manageHealthPolicyPage.isManageDependantButtonDisplayed();
        manageHealthPolicyPage.clickManageDependantButton();

        DebugUtil.pause(5);

        manageHealthPolicyPage.isDependant1Displayed();
        manageHealthPolicyPage.clickDependant1();


        // manageHealthPolicyPage.isDependant2Displayed();
        // manageHealthPolicyPage.clickDependant2();

        manageHealthPolicyPage.isApproveButtonDisplayed();
        manageHealthPolicyPage.clickApproveButton();

        manageHealthPolicyPage.isManageAnotherDependantButtonDisplayed();
        manageHealthPolicyPage.clickManageAnotherDependantButton();


        manageHealthPolicyPage.isDependant1Displayed();
        manageHealthPolicyPage.clickDependant1();

        manageHealthPolicyPage.isApproveButtonDisplayed();
        manageHealthPolicyPage.clickApproveButton();

        manageHealthPolicyPage.isDependantBackToPolicyDisplayed();
        manageHealthPolicyPage.clickDependantBackToPolicy();

        Assert.assertTrue(viewHealthPolicyPage.isHealthCardHeadingDisplayed(), "Health Card Heading is not Available");
        ReportStep.infoWithScreenshot("Health Policy page", "HealthPolicy");
       
    }
     @Test(groups = { "functional", "sprint3", "viewhealth", "managehealth","3sprint3" }, description = "Validate Manage Health Policy -  View Card Details")
    public void manageHealthPolicyViewCard() {

        ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);
        dashboardPage = createPage(DashboardPage::new);
        viewHealthPolicyPage = createPage(ViewHealthPolicyPage::new);
        manageHealthPolicyPage = createPage(ManageHealthPolicyPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");
        String bankBranch = String.join(" ", java.util.stream.IntStream.range(0, 6)
                .mapToObj(i -> java.util.UUID.randomUUID().toString().substring(0, 4))
                .toList());

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
          
        });

        dashboardPage.isDashboardDisplayed();
        ReportStep.infoWithScreenshot("Dashboard with Full Policy", "Dashboard first screen");

        dashboardPage.linkedHealthPolicyButton();
        DebugUtil.pause(5);
       // viewHealthPolicyPage.clickReadFullTCButton();
        DebugUtil.pause(5);
        ReportStep.infoWithScreenshot("Health T&C page", "HealthLinked");
        viewHealthPolicyPage.clickTCAgreeButton();
         DebugUtil.pause(5);
        Assert.assertTrue(viewHealthPolicyPage.isHealthCardHeadingDisplayed(), "Health Card Heading is not Available");
        ReportStep.infoWithScreenshot("Health Policy page", "HealthPolicy");
        
        viewHealthPolicyPage.scrollToGetMotorQuote();
        ReportStep.infoWithScreenshot("Health Policy scroll", "HealthPolicyScroll");
        viewHealthPolicyPage.clickManageHealthPolicyTab();
        Assert.assertTrue(viewHealthPolicyPage.isManageHealthPolicyTitleDisplayed(), "Manage Health Policy Title is not available");
        ReportStep.infoWithScreenshot("Health Policy manage", "HealthPolicyManager");


        // Manage health policy - sub component
        // View Card


        manageHealthPolicyPage.isViewCardDetailsDisplayed();
        manageHealthPolicyPage.clickViewCardDetailsButton();
        

        if(isAndroid()){

            manageHealthPolicyPage.clickShowCardBackButton();
        manageHealthPolicyPage.clickCardZoomButton();
        ReportStep.infoWithScreenshot("Health Policy Zoom", "HealthPolicyZoom");
        viewHealthPolicyPage.KeyboardBack();
        manageHealthPolicyPage.clickShowCardBackButton();
        
        manageHealthPolicyPage.clickCardShareButton();
        manageHealthPolicyPage.isCardShareButtonDisplayed();
        ReportStep.infoWithScreenshot("Health Policy Card share", "HealthPolicycardshare");
        viewHealthPolicyPage.KeyboardBack();
        manageHealthPolicyPage.clickShowCardBackButton();

        manageHealthPolicyPage.clickCardDownloadButton();
        ReportStep.infoWithScreenshot("Health Policy Card download button", "HealthPolicycarddownload");
        manageHealthPolicyPage.clickCardDownloadOkButton();

        }
        manageHealthPolicyPage.isGoBackButtonDisplayed();
        manageHealthPolicyPage.clickGoBackButton();
        ReportStep.infoWithScreenshot("Manage Health screen", "HomepageManage");
        
    }
     @Test(groups = { "functional", "sprint3", "viewhealth", "managehealth","3sprint3","fail" }, description = "Validate Manage Health Policy -  Manage Bank Account")
    public void manageHealthPolicyManageBankAccount() {

        ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);
        dashboardPage = createPage(DashboardPage::new);
        viewHealthPolicyPage = createPage(ViewHealthPolicyPage::new);
        manageHealthPolicyPage = createPage(ManageHealthPolicyPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");
        String bankBranch = String.join(" ", java.util.stream.IntStream.range(0, 6)
                .mapToObj(i -> java.util.UUID.randomUUID().toString().substring(0, 4))
                .toList());

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
          
        });

        dashboardPage.isDashboardDisplayed();
        ReportStep.infoWithScreenshot("Dashboard with Full Policy", "Dashboard first screen");

        dashboardPage.linkedHealthPolicyButton();
        DebugUtil.pause(5);
       // viewHealthPolicyPage.clickReadFullTCButton();
        DebugUtil.pause(5);
        ReportStep.infoWithScreenshot("Health T&C page", "HealthLinked");
        viewHealthPolicyPage.clickTCAgreeButton();
         DebugUtil.pause(5);
        Assert.assertTrue(viewHealthPolicyPage.isHealthCardHeadingDisplayed(), "Health Card Heading is not Available");
        ReportStep.infoWithScreenshot("Health Policy page", "HealthPolicy");
        
        viewHealthPolicyPage.scrollToGetMotorQuote();
        ReportStep.infoWithScreenshot("Health Policy scroll", "HealthPolicyScroll");
        viewHealthPolicyPage.clickManageHealthPolicyTab();
        Assert.assertTrue(viewHealthPolicyPage.isManageHealthPolicyTitleDisplayed(), "Manage Health Policy Title is not available");
        ReportStep.infoWithScreenshot("Health Policy manage", "HealthPolicyManager");


        // Manage health policy - sub component
        // Manage Bank Account
        
        manageHealthPolicyPage.isManageBankAccountButtonDisplayed();
         ReportStep.infoWithScreenshot("Manage Home screen", "homem");
        manageHealthPolicyPage.clickManageBankAccountButton();

        manageHealthPolicyPage.isEditBankAccountDisplayed();
         ReportStep.infoWithScreenshot("Edit BAnk  button", "Edit BAnk ");
        manageHealthPolicyPage.clickEditBankAccount();

        manageHealthPolicyPage.isBankBranchDisplayed();
         ReportStep.infoWithScreenshot("Bank branch button", "bank branch");
        manageHealthPolicyPage.clickBankBranch();
        manageHealthPolicyPage.enterBankBranch(bankBranch);

        DebugUtil.pause(5);

        //viewHealthPolicyPage.KeyboardBack();
        ssoPage.closeKeyboardIfVisible();
        

        manageHealthPolicyPage.isSendRequestDisplayed();
         ReportStep.infoWithScreenshot("Bank branch edited", "Bank branch edit");
        manageHealthPolicyPage.clickSendRequest();

        manageHealthPolicyPage.isRequestSentDisplayed();
        ReportStep.infoWithScreenshot("Request sent", "Requestsent");
        manageHealthPolicyPage.clickBackToManageHealthPolicyButton();
        ReportStep.infoWithScreenshot("Manage Health screen", "Homepageb");


        
    }
     @Test(groups = { "functional", "sprint3", "viewhealth", "managehealth","3sprint3" }, description = "Validate Manage Health Policy -  Download Certificates")
    public void manageHealthPolicyDownloadCertificates() {

        ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);
        dashboardPage = createPage(DashboardPage::new);
        viewHealthPolicyPage = createPage(ViewHealthPolicyPage::new);
        manageHealthPolicyPage = createPage(ManageHealthPolicyPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");
        String bankBranch = String.join(" ", java.util.stream.IntStream.range(0, 6)
                .mapToObj(i -> java.util.UUID.randomUUID().toString().substring(0, 4))
                .toList());

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
          
        });

        dashboardPage.isDashboardDisplayed();
        ReportStep.infoWithScreenshot("Dashboard with Full Policy", "Dashboard first screen");

        dashboardPage.linkedHealthPolicyButton();
        DebugUtil.pause(5);
       // viewHealthPolicyPage.clickReadFullTCButton();
        DebugUtil.pause(5);
        ReportStep.infoWithScreenshot("Health T&C page", "HealthLinked");
        viewHealthPolicyPage.clickTCAgreeButton();
         DebugUtil.pause(5);
        Assert.assertTrue(viewHealthPolicyPage.isHealthCardHeadingDisplayed(), "Health Card Heading is not Available");
        ReportStep.infoWithScreenshot("Health Policy page", "HealthPolicy");
        
        viewHealthPolicyPage.scrollToGetMotorQuote();
        ReportStep.infoWithScreenshot("Health Policy scroll", "HealthPolicyScroll");
        viewHealthPolicyPage.clickManageHealthPolicyTab();
        Assert.assertTrue(viewHealthPolicyPage.isManageHealthPolicyTitleDisplayed(), "Manage Health Policy Title is not available");
        ReportStep.infoWithScreenshot("Health Policy manage", "HealthPolicyManager");


        // Manage health policy - sub component

        // DOWNLOAD CERTIFICATES

        manageHealthPolicyPage.isDownloadCertificateDisplayed();
        ReportStep.infoWithScreenshot("Certificate", "Certificate");
        manageHealthPolicyPage.clickDownloadCertificate();

        manageHealthPolicyPage.isDownloadInsuranceDisplayed();
        ReportStep.infoWithScreenshot("Download", "Ins");
        manageHealthPolicyPage.clickDownloadInsurance();
        manageHealthPolicyPage.isCardDownloadOkDisplayed();
        ReportStep.infoWithScreenshot("Ok button", "CertificateOK");
        manageHealthPolicyPage.clickCardDownloadOkButton();
        if(manageHealthPolicyPage.isKeepBothDisplayed()){
        ReportStep.infoWithScreenshot("Keep Both", "Keep both");
            manageHealthPolicyPage.clickKeepBoth();
        }

        manageHealthPolicyPage.isSelectMemberDisplayed();

        manageHealthPolicyPage.isDownloadTravelDisplayed();
        manageHealthPolicyPage.clickDownloadTravel();
        manageHealthPolicyPage.isCardDownloadOkDisplayed();
        manageHealthPolicyPage.clickCardDownloadOkButton();
        if(manageHealthPolicyPage.isKeepBothDisplayed()){
        ReportStep.infoWithScreenshot("Keep Both", "Keep both1");
            manageHealthPolicyPage.clickKeepBoth();
        }

        manageHealthPolicyPage.isSelectMemberDisplayed();

        manageHealthPolicyPage.isDownloadCertificateDisplayed();
        manageHealthPolicyPage.clickDownloadCertificate();
         if(manageHealthPolicyPage.isKeepBothDisplayed()){
        ReportStep.infoWithScreenshot("download certificate", "Certif");
            manageHealthPolicyPage.clickKeepBoth();
        }
        manageHealthPolicyPage.isCardDownloadOkDisplayed();
        manageHealthPolicyPage.clickCardDownloadOkButton();
        if(manageHealthPolicyPage.isKeepBothDisplayed()){
        ReportStep.infoWithScreenshot("Keep Both", "Keep both2");
            manageHealthPolicyPage.clickKeepBoth();
        }

        manageHealthPolicyPage.isSelectMemberDisplayed();

        manageHealthPolicyPage.isDownloadMyBenefitsDisplayed();
        manageHealthPolicyPage.clickDownloadMyBenefits();
         if(manageHealthPolicyPage.isKeepBothDisplayed()){
        ReportStep.infoWithScreenshot("benefit", "benefit");
            manageHealthPolicyPage.clickKeepBoth();
        }
        manageHealthPolicyPage.isCardDownloadOkDisplayed();
        manageHealthPolicyPage.clickCardDownloadOkButton();
        if(manageHealthPolicyPage.isKeepBothDisplayed()){
        ReportStep.infoWithScreenshot("Keep Both", "Keep both3");
            manageHealthPolicyPage.clickKeepBoth();
        }

        manageHealthPolicyPage.isSelectMemberDisplayed();
        manageHealthPolicyPage.isBottomsheetCloseDisplayed();
        manageHealthPolicyPage.clickBottomsheetClose();
        ReportStep.infoWithScreenshot("Download certificate completed", "HealthPolicyCertificateCompleted");

    }

}
