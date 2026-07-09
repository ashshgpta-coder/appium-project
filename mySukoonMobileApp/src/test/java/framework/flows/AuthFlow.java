package framework.flows;

import data.DataLoader;
import framework.base.BaseTest;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.ViewHealthPolicyPage;
import framework.pages.WelcomePage;
import framework.reports.ReportStep;
import framework.utils.DebugUtil;
import io.appium.java_client.AppiumDriver;

import java.util.Map;

public final class AuthFlow {

    private AuthFlow() {
    }

    public static void openSignInScreen() {
        navigateToSignInScreen(BaseTest.getDriver());
    }

    public static void loginAndReachDashboard(Runnable afterLoginAction) {
        Map<String, Object> ssoData = getSsoData();

        loginAndReachDashboard(
                (String) ssoData.get("registeredEmail"),
                (String) ssoData.get("defaultPassword"),
                afterLoginAction);
    }

    public static void loginAndReachDashboard(String email, Runnable afterLoginAction) {
        Map<String, Object> ssoData = getSsoData();

        loginAndReachDashboard(
                email,
                (String) ssoData.get("defaultPassword"),
                afterLoginAction);
    }

    public static void loginAndReachDashboard(
            String email,
            String password,
            Runnable afterLoginAction) {

        AppiumDriver driver = BaseTest.getDriver();

        ReportStep.info("Navigating to Dashboard through Sign In flow");

        navigateToSignInScreen(driver);

        SSOLoginRegisterForgotPasswordPage ssoPage =
                new SSOLoginRegisterForgotPasswordPage(driver);
        ViewHealthPolicyPage viewHealthPolicyPage =
                new ViewHealthPolicyPage(driver);
         

        DebugUtil.pause(7);
        

        ReportStep.info("Sign In page displayed");

        ssoPage.isLoginButtonDisplayed();
        ssoPage.clickLoginButton();
        DebugUtil.pause(3);
        ssoPage.enterEmail(email);
        ReportStep.info("Email Id entered");
        viewHealthPolicyPage.KeyboardBack();
        ssoPage.enterPassword(password);
        ssoPage.closeKeyboardIfVisible();
        ssoPage.clickLoginButton();
        ReportStep.info("Log in button clicked");
         if(ssoPage.isAllowDisplayed()){
            ssoPage.clickAllow();
        }
        ssoPage.clickRemindMeLaterButton();
       

        if (afterLoginAction != null) {
            afterLoginAction.run();
        }
    }

    private static void navigateToSignInScreen(AppiumDriver driver) {
        WelcomePage welcomePage = new WelcomePage(driver);

        welcomePage.clickGetStarted();
        welcomePage.clickIamSukoonCustomer();
        welcomePage.clickSignInWithEmail();
        DebugUtil.pause();
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> getSsoData() {
        return (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
    }

    public static String resolveRegisteredEmail(Map<String, Object> ssoData, String registeredEmailKey) {
        if (registeredEmailKey != null && !registeredEmailKey.trim().isEmpty()) {
            String selectedKey = registeredEmailKey.trim();
            Object selectedEmail = ssoData.get(selectedKey);

            if (selectedEmail == null || selectedEmail.toString().trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "No email found in sukoon-content.json for registeredEmailKey='" + selectedKey + "'");
            }

            return selectedEmail.toString().trim();
        }

        return (String) ssoData.get("registeredEmail");
    }
}
