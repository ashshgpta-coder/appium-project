package framework.flows;

import data.DataLoader;
import framework.base.BaseTest;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.WelcomePage;
import framework.reports.ReportStep;
import io.appium.java_client.AppiumDriver;
import org.testng.Assert;

import java.util.Map;

public final class AuthFlow {

    private AuthFlow() {
    }

    public static void openSignInScreen() {
        AppiumDriver driver = BaseTest.getDriver();
        WelcomePage welcomePage = new WelcomePage(driver);

        welcomePage.clickGetStarted();
        welcomePage.clickIamSukoonCustomer();
        welcomePage.clickSignInWithEmail();
    }

    public static void loginAndReachDashboard(Runnable waitForDashboardToLoad) {
        Map<String, Object> ssoData = getSsoData();

        loginAndReachDashboard(
                (String) ssoData.get("registeredEmail"),
                (String) ssoData.get("defaultPassword"),
                waitForDashboardToLoad);
    }

    public static void loginAndReachDashboard(String email, Runnable waitForDashboardToLoad) {
        Map<String, Object> ssoData = getSsoData();

        loginAndReachDashboard(
                email,
                (String) ssoData.get("defaultPassword"),
                waitForDashboardToLoad);
    }

    public static void loginAndReachDashboard(
            String email,
            String password,
            Runnable waitForDashboardToLoad) {

        AppiumDriver driver = BaseTest.getDriver();

        WelcomePage welcomePage = new WelcomePage(driver);
        SSOLoginRegisterForgotPasswordPage ssoPage =
                new SSOLoginRegisterForgotPasswordPage(driver);

        ReportStep.info("Navigating to dashboard through Sign In flow");

        welcomePage.clickGetStarted();
        welcomePage.clickIamSukoonCustomer();
        welcomePage.clickSignInWithEmail();

        Assert.assertTrue(
                ssoPage.isSignInHeadingDisplayed(),
                "Login heading should be displayed");

        ReportStep.info("Sign In page displayed");

        ssoPage.clickLoginButton();
        ssoPage.enterEmail(email);
        ssoPage.enterPassword(password);
        ssoPage.closeKeyboardIfVisible();
        ssoPage.clickLoginButton();
        ssoPage.clickSkipForNowButton();

        if (waitForDashboardToLoad != null) {
            waitForDashboardToLoad.run();
        }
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
