package tests.visual;

import data.DataLoader;
import framework.base.BaseVisualTest;
import framework.pages.FindBranchPage;
import framework.pages.FindSupportPage;
import framework.pages.HomePage;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.WelcomePage;
import framework.reports.ReportStep;
import org.testng.annotations.Test;

import java.util.Map;

public class Sprint_2 extends BaseVisualTest {

    @Test(groups = {"visual"}, description = "FindSupportScreenComponents")
    public void supportPageTest() throws Exception {
        FindSupportPage supportPage = new FindSupportPage(getDriver());
        HomePage homePage = new HomePage(getDriver());

        homePage.clickGetStarted();
        homePage.waitForiamSukoonCustomerScreenToLoad();
        supportPage.clickFindSupport();

        if (supportPage.isGetInTouchScreenDisplayed()) {
            ReportStep.infoWithScreenshot("FindSupport", "FindSupport");
            supportPage.scrollToTextUniversal("Browse FAQs");
            ReportStep.infoWithScreenshot("FindSupportScrolled", "FindSupportScrolled");
        }
    }

    @Test(groups = {"visual"}, description = "FindBranchScreenComponents")
    public void BranchPageTest() throws Exception {
        FindBranchPage branchPage = new FindBranchPage(getDriver());
        HomePage homePage = new HomePage(getDriver());

        homePage.clickGetStarted();
        homePage.waitForiamSukoonCustomerScreenToLoad();
        branchPage.clickFindBranchQuickLink();

        if (branchPage.isLocationPromptDisplayed()) {
            branchPage.clickLocationPromptAllow();
            ReportStep.info("Clicked Allow on first location prompt");

            if (branchPage.isSystemLocationPromptDisplayed()) {
                branchPage.clickSystemLocationPromptAllowWhileUsing();
            }
        }

        branchPage.waitForFindBranchScreenToLoad();
        branchPage.areBranchCardsDisplayed();
        ReportStep.infoWithScreenshot("findBranch", "findBranch");
    }

    @Test(groups = {"visual2"}, description = "medicalAssistanceScreenComponents")
    public void medicalAssistance() throws Exception {
        FindBranchPage branchPage = new FindBranchPage(getDriver());
        HomePage homePage = new HomePage(getDriver());

        homePage.clickGetStarted();
        homePage.waitForiamSukoonCustomerScreenToLoad();
        branchPage.clickMedicalQuickLink();
        ReportStep.infoWithScreenshot("Medical", "Medical");
    }

    @Test(groups = {"visual2"}, description = "ssoScreenComponents")
    public void ssoLoginPage() throws Exception {
        WelcomePage welcomePage = new WelcomePage(getDriver());
        SSOLoginRegisterForgotPasswordPage ssoPage =
                new SSOLoginRegisterForgotPasswordPage(getDriver());

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("registeredEmail");
        String password = (String) ssoData.get("defaultPassword");

        welcomePage.clickGetStarted();
        welcomePage.clickIamSukoonCustomer();
        welcomePage.clickSignInWithEmail();

        ssoPage.enterEmail(registeredEmail);
        ssoPage.enterPassword(password);
        ReportStep.infoWithScreenshot("ssoLoginScreen", "ssoLogin");
        ssoPage.clickLoginButton();

        ssoPage.clickSkipForNowButton();
        ReportStep.infoWithScreenshot("Biometric Screen1", "ssoLogin");

        if (ssoPage.isSkipForNowButtonPresent()) {
            ssoPage.clickBiometricCloseButton();
            ReportStep.infoWithScreenshot("Biometric Screen2", "ssoLogin");
        } else {
            ReportStep.info("Biometric popup screen not displayed. Continuing...");
        }

        ReportStep.infoWithScreenshot("Dashboard", "ssoLogin");
    }
}
