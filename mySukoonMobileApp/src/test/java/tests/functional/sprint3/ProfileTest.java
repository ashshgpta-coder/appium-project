package tests.functional.sprint3;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.pages.DashboardPage;
import framework.pages.ProfilePage;
import framework.pages.ViewHealthPolicyPage;
import framework.pages.ViewMotorPolicyPage;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.WelcomePage;
import framework.reports.ReportStep;
import framework.utils.DebugUtil;
import io.appium.java_client.AppiumDriver;

public class ProfileTest extends BaseTest {

    @Test(groups = { "functional", "sprint3", "profile" },
            description = "Validate Logout from profile screen for Health Policy")
    public void validateProfileFromHealthPolicy() {
        
        DashboardPage dashboardPage = createPage(DashboardPage::new);
        ViewHealthPolicyPage healthPolicyPage = createPage(ViewHealthPolicyPage::new);
        ProfilePage profilePage = createPage(ProfilePage::new);
        WelcomePage welcomePage = createPage(WelcomePage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
        });

        ReportStep.infoWithScreenshot("Dashboard screen", "DashboardHEalth");

        dashboardPage.linkedHealthPolicyButton();
        DebugUtil.pause(5);

        ReportStep.infoWithScreenshot("T&C screen", "T&CScreen");
        healthPolicyPage.clickTCAgreeButton();
        healthPolicyPage.isViewProfileDisplayed();

        ReportStep.infoWithScreenshot("view profile", "viewprofile");
       
        healthPolicyPage.clickViewProfile();
       
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Health Profile"),
                "Health profile title is not displayed");
        ReportStep.infoWithScreenshot("Profile Screen", "ProfileScreen");

        profilePage.clickPicSelect();
        profilePage.isPicCancelDisplayed();
        ReportStep.infoWithScreenshot("Profile pic screen", "ProfilepicScreenHealth");
        profilePage.clickPicCancel();
        
        
        profilePage.scrollToPushNotificationsToggle();
        Assert.assertTrue(profilePage.isPushNotificationsToggleDisplayed());
        profilePage.isLogoutButtonDisplayed();
         ReportStep.infoWithScreenshot("scroll till logout", "Logoutbuttondisplayed");
        profilePage.clickLogoutButton();
        welcomePage.isSignInEmailButtonDisplayed();
       

        ReportStep.infoWithScreenshot("Health profile screen", "ProfileHealth");
    }

    @Test(groups = { "functional", "sprint3", "profile" },
            description = "Validate Logout from profile screen for Motor Policy")
    public void validateLogoutFromMotorPolicy() {
        
        DashboardPage dashboardPage = createPage(DashboardPage::new);
        ViewHealthPolicyPage healthPolicyPage = createPage(ViewHealthPolicyPage::new);
        ProfilePage profilePage = createPage(ProfilePage::new);
        WelcomePage welcomePage = createPage(WelcomePage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
        });

        ReportStep.infoWithScreenshot("Dashboard screen", "DashboardMotor");

        dashboardPage.clickMotorLinkedDashboard();
        DebugUtil.pause(5);

        ReportStep.infoWithScreenshot("T&C screen", "T&CScreen");
       // healthPolicyPage.clickTCAgreeButton();
        
        healthPolicyPage.isViewProfileDisplayed();

        ReportStep.infoWithScreenshot("view profile", "viewprofileMotor");
       
        healthPolicyPage.clickViewProfile();
       
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Motor Profile"),
                "Motor profile title is not displayed");
        ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenMotor");

        profilePage.clickPicSelect();
        
        profilePage.isPicCancelDisplayed();
        ReportStep.infoWithScreenshot("Profile pic screen", "ProfilepicScreenMotor");
        profilePage.clickPicCancel();
        
        profilePage.scrollToPushNotificationsToggle();
        Assert.assertTrue(profilePage.isPushNotificationsToggleDisplayed());
        profilePage.isLogoutButtonDisplayed();
        ReportStep.infoWithScreenshot("scroll till logout", "LogoutbuttondisplayedMotor");
        profilePage.clickLogoutButton();
        welcomePage.isSignInEmailButtonDisplayed();
       

        ReportStep.infoWithScreenshot("Sign in page displayed", "SigninPageMotor");
    }


    @Test(groups = { "functional", "sprint3", "profile" },
            description = "Validate logout from Dashboard")
    public void validateLogoutFromDashboard() {
        DashboardPage dashboardPage = createPage(DashboardPage::new);
        ViewMotorPolicyPage motorPolicyPage = createPage(ViewMotorPolicyPage::new);
        ProfilePage profilePage = createPage(ProfilePage::new);
        WelcomePage welcomePage = createPage(WelcomePage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("registeredEmail");
        String password = (String) ssoData.get("defaultPassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
        });

        profilePage.scrollToFooterOfDashboard();
         ReportStep.infoWithScreenshot("Dashboard scroll", "Dashboardscroll");
        profilePage.clickDashboardLogoutButton();
        welcomePage.isSignInEmailButtonDisplayed();

         ReportStep.infoWithScreenshot("Sign in page displayed", "SigninPageDashboard");
    }

    @Test(groups = { "functional", "sprint3", "profile" },
            description = "Validate About and support from profile screen for Health Policy")
    public void validateAboutAndSupportHealthPolicy() {
        
        DashboardPage dashboardPage = createPage(DashboardPage::new);
        ViewHealthPolicyPage healthPolicyPage = createPage(ViewHealthPolicyPage::new);
        ProfilePage profilePage = createPage(ProfilePage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
        });

        ReportStep.infoWithScreenshot("Dashboard screen", "DashboardHealthA");

        dashboardPage.linkedHealthPolicyButton();
        DebugUtil.pause(5);

        ReportStep.infoWithScreenshot("T&C screen", "T&CScreenA");
        healthPolicyPage.clickTCAgreeButton();
        healthPolicyPage.isViewProfileDisplayed();

        ReportStep.infoWithScreenshot("view profile", "viewprofileA");
       
        healthPolicyPage.clickViewProfile();
       
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Health Profile"),
                "Health profile title is not displayed");
         ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenA");
        
        profilePage.scrollToPushNotificationsToggle();
        Assert.assertTrue(profilePage.isPushNotificationsToggleDisplayed());
        ReportStep.infoWithScreenshot("scroll down in profile", "TAndCclick");
        profilePage.clickTermsAndConditions();
        profilePage.isTCDisplayed();
        ReportStep.infoWithScreenshot("view T&C", "T&C screen");
        profilePage.clickTCBack();
         Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Health Profile"),
                "Health profile title is not displayed");
         ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenA");


        profilePage.scrollToPushNotificationsToggle();
        Assert.assertTrue(profilePage.isPushNotificationsToggleDisplayed());
        ReportStep.infoWithScreenshot("scroll down in profile", "Privacyclick");
        profilePage.clickPrivacyPolicy();
        profilePage.isPrivacyDisplayed();
        ReportStep.infoWithScreenshot("view privacy", "privacy screen");
        profilePage.clickPrivacyBack();
         Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Health Profile"),
                "Health profile title is not displayed");
         ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenPrivacy");


        profilePage.scrollToPushNotificationsToggle();
        Assert.assertTrue(profilePage.isPushNotificationsToggleDisplayed());
        ReportStep.infoWithScreenshot("scroll down in profile", "suppoertclick");
        profilePage.clickSupportCentre();
        profilePage.isSupportDisplayed();
        ReportStep.infoWithScreenshot("view support", "supportview");
        profilePage.clickSupportBack();
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Health Profile"),
                "Health profile title is not displayed");
        ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenSupport");
       
       

        ReportStep.infoWithScreenshot("Health profile screen", "ProfileHealth");
    }

    @Test(groups = { "functional", "sprint3", "profile" },
            description = "Validate About and support from profile screen for Motor Policy")
    public void validateAboutAndSupportMotorPolicy() {
        
        
        DashboardPage dashboardPage = createPage(DashboardPage::new);
        ViewHealthPolicyPage healthPolicyPage = createPage(ViewHealthPolicyPage::new);
        ProfilePage profilePage = createPage(ProfilePage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
        });

        ReportStep.infoWithScreenshot("Dashboard screen", "DashboardMotor");

        dashboardPage.clickMotorLinkedDashboard();
        DebugUtil.pause(5);

        ReportStep.infoWithScreenshot("T&C screen", "T&CScreen");
       // healthPolicyPage.clickTCAgreeButton();
        
        healthPolicyPage.isViewProfileDisplayed();

        ReportStep.infoWithScreenshot("view profile", "viewprofileMotor");
       
        healthPolicyPage.clickViewProfile();
       
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Motor Profile"),
                "Motor profile title is not displayed");
        ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenMotor");
        
        profilePage.scrollToPushNotificationsToggle();
        Assert.assertTrue(profilePage.isPushNotificationsToggleDisplayed());
        ReportStep.infoWithScreenshot("scroll down in profile", "Privacyclick");
        profilePage.clickPrivacyPolicy();
        profilePage.isPrivacyDisplayed();
        ReportStep.infoWithScreenshot("view privacy", "privacy screen");
        profilePage.clickPrivacyBack();
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Motor Profile"),
                "Motor profile title is not displayed");
        ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenPrivacy");


        profilePage.scrollToPushNotificationsToggle();
        Assert.assertTrue(profilePage.isPushNotificationsToggleDisplayed());
        ReportStep.infoWithScreenshot("scroll down in profile", "suppoertclick");
        profilePage.clickSupportCentre();
        profilePage.isSupportDisplayed();
        ReportStep.infoWithScreenshot("view support", "supportview");
        profilePage.clickSupportBack();
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Motor Profile"),
                "Motor profile title is not displayed");
        ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenSupport");
       

        ReportStep.infoWithScreenshot("Health profile screen", "ProfileHealth");
    }

    @Test(groups = { "functional", "sprint3", "profile" },
            description = "Validate Biometrics Toggle from profile screen for Motor Policy")
    public void validateBiometricToggleforMotorPolicy() {
        
        
        DashboardPage dashboardPage = createPage(DashboardPage::new);
        ViewHealthPolicyPage healthPolicyPage = createPage(ViewHealthPolicyPage::new);
        ProfilePage profilePage = createPage(ProfilePage::new);
        SSOLoginRegisterForgotPasswordPage ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
        });

        ReportStep.infoWithScreenshot("Dashboard screen", "DashboardMotor");

        dashboardPage.clickMotorLinkedDashboard();
        DebugUtil.pause(5);

        ReportStep.infoWithScreenshot("T&C screen", "T&CScreen");
       // healthPolicyPage.clickTCAgreeButton();
        
        healthPolicyPage.isViewProfileDisplayed();

        ReportStep.infoWithScreenshot("view profile", "viewprofileMotor");
       
        healthPolicyPage.clickViewProfile();
       
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Motor Profile"),
                "Motor profile title is not displayed");
         ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenMotor");
        
        profilePage.scrollToPushNotificationsToggle();
        Assert.assertTrue(profilePage.isPushNotificationsToggleDisplayed());
        ReportStep.infoWithScreenshot("scroll down in profile", "BiometricToggle");
        profilePage.clickSetupBiometricsToggle();
        ssoPage.clickRemindMeLaterButton();


        // profilePage.isBiometricsEnableDisplayed();
        // ReportStep.infoWithScreenshot("Biometrics Enabled", "Biometricsenbale");
        // profilePage.clickBiometricsEnable();
        // profilePage.isBiometricsPassDisplayed();
        // ReportStep.infoWithScreenshot("Pass Biometric", "BiometricPass");
        // profilePage.clickBiometricsPass();
        // profilePage.isBiometricsSetDisplayed();
        // ReportStep.infoWithScreenshot("Pass Biometric set", "BiometricPassSet");
        // profilePage.clickBiometricsSet();

        // profilePage.clickSetupBiometricsToggle();
        // profilePage.isBiometricsDisableDisplayed();
        // ReportStep.infoWithScreenshot("Biometrics Disabled", "BiometricsDisabled");
        // profilePage.clickBiometricsDisable();
        // profilePage.isBiometricsDisableSuccessfulDisplayed();
        // ReportStep.infoWithScreenshot("Biometrics  disable screen", "BiometricsDisabledscreen");
        // profilePage.clickBiometricsDisableSuccessful();

        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Motor Profile"),
                "Motor profile title is not displayed");
        ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenbiometrics");
    }

     @Test(groups = { "functional", "sprint3", "profile" },
            description = "Validate Biometrics Toggle from profile screen for Health Policy")
    public void validateBiometricToggleforHealthPolicy() {
        
        
        DashboardPage dashboardPage = createPage(DashboardPage::new);
        ViewHealthPolicyPage healthPolicyPage = createPage(ViewHealthPolicyPage::new);
        ProfilePage profilePage = createPage(ProfilePage::new);
        WelcomePage welcomePage = createPage(WelcomePage::new);
        SSOLoginRegisterForgotPasswordPage ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
        });

        ReportStep.infoWithScreenshot("Dashboard screen", "DashboardHEalth");

        dashboardPage.linkedHealthPolicyButton();
        DebugUtil.pause(5);

        ReportStep.infoWithScreenshot("T&C screen", "T&CScreen");
        healthPolicyPage.clickTCAgreeButton();
        healthPolicyPage.isViewProfileDisplayed();

        ReportStep.infoWithScreenshot("view profile", "viewprofile");
       
        healthPolicyPage.clickViewProfile();
       
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Health Profile"),
                "Health profile title is not displayed");
         ReportStep.infoWithScreenshot("Profile Screen", "ProfileScreen");
        
        profilePage.scrollToPushNotificationsToggle();
        Assert.assertTrue(profilePage.isPushNotificationsToggleDisplayed());
        ReportStep.infoWithScreenshot("scroll down in profile", "BiometricToggle");
        profilePage.clickSetupBiometricsToggle();
        ssoPage.clickRemindMeLaterButton();
        // profilePage.isBiometricsEnableDisplayed();
        // ReportStep.infoWithScreenshot("Biometrics Enabled", "Biometricsenbale");
        // profilePage.clickBiometricsEnable();
        // profilePage.isBiometricsPassDisplayed();
        // ReportStep.infoWithScreenshot("Pass Biometric", "BiometricPass");
        // profilePage.clickBiometricsPass();
        // profilePage.isBiometricsSetDisplayed();
        // ReportStep.infoWithScreenshot("Pass Biometric set", "BiometricPassSet");
        // profilePage.clickBiometricsSet();

        // profilePage.clickSetupBiometricsToggle();
        // profilePage.isBiometricsDisableDisplayed();
        // ReportStep.infoWithScreenshot("Biometrics Disabled", "BiometricsDisabled");
        // profilePage.clickBiometricsDisable();
        // profilePage.isBiometricsDisableSuccessfulDisplayed();
        // ReportStep.infoWithScreenshot("Biometrics  disable screen", "BiometricsDisabledscreen");
        // profilePage.clickBiometricsDisableSuccessful();

         Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Health Profile"),
                "Health profile title is not displayed");
         ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenbiometrics");
    }


    @Test(groups = { "functional", "sprint3", "profile" },
            description = "Validate Notification Toggle from profile screen for Motor Policy")
    public void validateNotificationToggleforMotorPolicy() {
        
        
        DashboardPage dashboardPage = createPage(DashboardPage::new);
        ViewHealthPolicyPage healthPolicyPage = createPage(ViewHealthPolicyPage::new);
        ProfilePage profilePage = createPage(ProfilePage::new);
        SSOLoginRegisterForgotPasswordPage ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
        });

        ReportStep.infoWithScreenshot("Dashboard screen", "DashboardMotor");

        dashboardPage.clickMotorLinkedDashboard();
        DebugUtil.pause(5);

        ReportStep.infoWithScreenshot("T&C screen", "T&CScreen");
       // healthPolicyPage.clickTCAgreeButton();
        
        healthPolicyPage.isViewProfileDisplayed();

        ReportStep.infoWithScreenshot("view profile", "viewprofileMotor");
       
        healthPolicyPage.clickViewProfile();
       
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Motor Profile"),
                "Motor profile title is not displayed");
         ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenMotor");
        
        profilePage.scrollToPushNotificationsToggle();
        Assert.assertTrue(profilePage.isPushNotificationsToggleDisplayed());
        ReportStep.infoWithScreenshot("scroll down in profile", "BiometricToggle");
        profilePage.clickPushNotificationsToggle();

        ReportStep.infoWithScreenshot("Notifications Toggle", "NotificationToggle");

        profilePage.clickPushNotificationsToggle();

        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Motor Profile"),
                "Motor profile title is not displayed");
        ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenbiometrics");
    }

     @Test(groups = { "functional", "sprint3", "profile" },
            description = "Validate Notificatiin Toggle from profile screen for Health Policy")
    public void validateNotificationToggleforHealthPolicy() {
        
        
        DashboardPage dashboardPage = createPage(DashboardPage::new);
        ViewHealthPolicyPage healthPolicyPage = createPage(ViewHealthPolicyPage::new);
        ProfilePage profilePage = createPage(ProfilePage::new);
        SSOLoginRegisterForgotPasswordPage ssoPage = createPage(SSOLoginRegisterForgotPasswordPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
        });

        ReportStep.infoWithScreenshot("Dashboard screen", "DashboardHEalth");

        dashboardPage.linkedHealthPolicyButton();
        DebugUtil.pause(5);

        ReportStep.infoWithScreenshot("T&C screen", "T&CScreen");
        healthPolicyPage.clickTCAgreeButton();
        healthPolicyPage.isViewProfileDisplayed();

        ReportStep.infoWithScreenshot("view profile", "viewprofile");
       
        healthPolicyPage.clickViewProfile();
       
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Health Profile"),
                "Health profile title is not displayed");
         ReportStep.infoWithScreenshot("Profile Screen", "ProfileScreen");
        
        profilePage.scrollToPushNotificationsToggle();
        Assert.assertTrue(profilePage.isPushNotificationsToggleDisplayed());
        ReportStep.infoWithScreenshot("scroll down in profile", "BiometricToggle");
        profilePage.clickPushNotificationsToggle();

        ReportStep.infoWithScreenshot("Notifications Toggle", "NotificationToggle");

        profilePage.clickPushNotificationsToggle();

         Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Health Profile"),
                "Health profile title is not displayed");
         ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenbiometrics");
    }

     @Test(groups = { "functional", "sprint3", "profile","feedback" },
            description = "Validate General Feedback from profile screen for Health Policy")
    public void validateFeedbackHealthPolicy() {
        
        
        DashboardPage dashboardPage = createPage(DashboardPage::new);
        ViewHealthPolicyPage healthPolicyPage = createPage(ViewHealthPolicyPage::new);
        ProfilePage profilePage = createPage(ProfilePage::new);
        WelcomePage welcomePage = createPage(WelcomePage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
        });

        ReportStep.infoWithScreenshot("Dashboard screen", "DashboardHEalth");

        dashboardPage.linkedHealthPolicyButton();
        DebugUtil.pause(5);

        ReportStep.infoWithScreenshot("T&C screen", "T&CScreen");
        healthPolicyPage.clickTCAgreeButton();
        healthPolicyPage.isViewProfileDisplayed();

        ReportStep.infoWithScreenshot("view profile", "viewprofile");
       
        healthPolicyPage.clickViewProfile();
       
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Health Profile"),
                "Health profile title is not displayed");
        ReportStep.infoWithScreenshot("Profile Screen", "ProfileScreen");

        profilePage.clickShareFeedbackButton();
        profilePage.isFeedbackDropdownDisplayed();
        profilePage.clickFeedbackDropdown();
        ReportStep.infoWithScreenshot("Feedback Screen", "Feedscreen");
        profilePage.clickFeedbackGeneral();
        profilePage.enterFeedback("general feedback sent");
        //closeKeyboardIfVisible();
        ReportStep.infoWithScreenshot("Feedback form filled", "formfilled");
        profilePage.clickFeedbackSubmit();
        DebugUtil.pause(10);
        profilePage.isFeedbackSuccessReturnToDisplayed();
        profilePage.isFeedbackSuccessSubmitAnotherDisplayed();
         ReportStep.infoWithScreenshot("Feedback succes", "feedsuccess");
        profilePage.clickFeedbackSuccessReturnTo();
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Health Profile"),
                "Health profile title is not displayed");
        ReportStep.infoWithScreenshot("Profile Screen", "ProfileScreen");
        
    }

     @Test(groups = { "functional", "sprint3", "profile","feedback" },
            description = "Validate Complaint Feedback from profile screen for Motor Policy")
    public void validateFeedbackComplaintMotorPolicy() {
        
        
       DashboardPage dashboardPage = createPage(DashboardPage::new);
        ViewHealthPolicyPage healthPolicyPage = createPage(ViewHealthPolicyPage::new);
        ProfilePage profilePage = createPage(ProfilePage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
        });

        ReportStep.infoWithScreenshot("Dashboard screen", "DashboardMotor");

        dashboardPage.clickMotorLinkedDashboard();
        DebugUtil.pause(5);

        ReportStep.infoWithScreenshot("T&C screen", "T&CScreen");
       // healthPolicyPage.clickTCAgreeButton();
        
        healthPolicyPage.isViewProfileDisplayed();

        ReportStep.infoWithScreenshot("view profile", "viewprofileMotor");
       
        healthPolicyPage.clickViewProfile();
       
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Motor Profile"),
                "Motor profile title is not displayed");
         ReportStep.infoWithScreenshot("Profile screen", "ProfileScreenMotor");
        

        profilePage.clickShareFeedbackButton();
        profilePage.isFeedbackDropdownDisplayed();
        profilePage.clickFeedbackDropdown();
        ReportStep.infoWithScreenshot("Feedback Screen", "Feedscreen");
        profilePage.clickFeedbackComplaint();
        profilePage.enterFeedback("companint feedback sent");
        healthPolicyPage.KeyboardBack();
        ReportStep.infoWithScreenshot("Feedback form filled", "formfilled");
        profilePage.clickFeedbackSubmit();
        DebugUtil.pause(10);
        profilePage.isFeedbackSuccessReturnToDisplayed();
        profilePage.isFeedbackSuccessSubmitAnotherDisplayed();
         ReportStep.infoWithScreenshot("Feedback succes", "feedsuccess");
        profilePage.clickFeedbackSuccessSubmitAnother();
        profilePage.isFeedbackDropdownDisplayed();
        ReportStep.infoWithScreenshot("Profile Screen", "ProfileScreen");



        profilePage.isFeedbackDropdownDisplayed();
        profilePage.clickFeedbackDropdown();
        ReportStep.infoWithScreenshot("Feedback Screen", "Feedscreen");
        profilePage.clickFeedbackQuery();
        profilePage.enterFeedback("Query feedback sent");
        healthPolicyPage.KeyboardBack();
        ReportStep.infoWithScreenshot("Feedback form filled", "formfilled");
        profilePage.clickFeedbackSubmit();
        DebugUtil.pause(10);
        profilePage.isFeedbackSuccessReturnToDisplayed();
        profilePage.isFeedbackSuccessSubmitAnotherDisplayed();
         ReportStep.infoWithScreenshot("Feedback succes", "feedsuccess");
        profilePage.clickFeedbackSuccessReturnTo();
        Assert.assertTrue(profilePage.isProfileTitleDisplayed("My Motor Profile"),
                "Motor profile title is not displayed");
        ReportStep.infoWithScreenshot("Profile Screen", "ProfileScreen");
        
        
    }

}
