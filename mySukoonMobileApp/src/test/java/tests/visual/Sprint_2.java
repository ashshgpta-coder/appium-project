package tests.visual;

import framework.pages.HomePage;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.WelcomePage;
import framework.pages.WelcomePage;
import framework.reports.ReportStep;
import io.appium.java_client.AppiumDriver;
import framework.pages.FindBranchPage;
import framework.pages.FindSupportPage;

import java.util.Map;

import org.testng.annotations.Test;

import data.DataLoader;
import framework.base.BaseVisualTest;
import framework.driver.DriverManager;

public class Sprint_2 extends BaseVisualTest {

    @Test(groups = { "visual" }, description = "FindSupportScreenComponents")

    public void supportPageTest() throws Exception {

        // Normal flow

        FindSupportPage supportPage = new FindSupportPage(getDriver());
        HomePage homePage = new HomePage(getDriver());
        homePage.clickGetStarted();
        homePage.waitForiamSukoonCustomerScreenToLoad();
        supportPage.clickFindSupport();

        // Standard visual validation
        // assertVisualMatch(true,"Design team
        // approved","carousalOneAndroid","carousalOneIos");
        if (supportPage.isGetInTouchScreenDisplayed()) {
            ReportStep.infoWithScreenshot("FindSupport", "FindSupport");
            supportPage.scrollToTextUniversal("Browse FAQs");
            ReportStep.infoWithScreenshot("FindSupportScrolled", "FindSupportScrolled");
        }

        // assertVisualMatch("findSupportAndroid", "findSupportIos");
        // assertVisualMatch(BaselineType.REAL,"onboardingCarousal1Android","onboardingCarousal1Ios");
    }

    @Test(groups = { "visual" }, description = "FindBranchScreenComponents")

    public void BranchPageTest() throws Exception {

        // Normal flow

        FindBranchPage branchPage = new FindBranchPage(getDriver());
        HomePage homePage = new HomePage(getDriver());
        homePage.clickGetStarted();
        homePage.waitForiamSukoonCustomerScreenToLoad();
        branchPage.clickFindBranchQuickLink();
        if (branchPage.isLocationPromptDisplayed()) {

            // ReportStep.infoWithScreenshot("First location permission prompt",
            // "locationPrompt1");

            branchPage.clickLocationPromptAllow();
            ReportStep.info("Clicked Allow on first location prompt");

            // Handle second system-level location permission prompt
            if (branchPage.isSystemLocationPromptDisplayed()) {
                // ReportStep.info("Second system-level location permission prompt displayed");
                // ReportStep.infoWithScreenshot("Second location permission prompt",
                // "locationPrompt2");

                branchPage.clickSystemLocationPromptAllowWhileUsing();
                // ReportStep.info("Clicked Allow While Using App on second location prompt");
            }
        }

        // Standard visual validation

        // approved","carousalOneAndroid","carousalOneIos");

        branchPage.waitForFindBranchScreenToLoad();
        branchPage.areBranchCardsDisplayed();
        ReportStep.infoWithScreenshot("findBranch", "findBranch");

        // assertVisualMatch("findBranchAndroid", "findBranchIos");
        // assertVisualMatch(BaselineType.REAL,"onboardingCarousal1Android","onboardingCarousal1Ios");
    }

      @Test(groups = { "visual2" }, description = "medicalAssistanceScreenComponents")

    public void medicalAssistance() throws Exception {

        // Normal flow

        FindBranchPage branchPage = new FindBranchPage(getDriver());
        HomePage homePage = new HomePage(getDriver());
        homePage.clickGetStarted();
        homePage.waitForiamSukoonCustomerScreenToLoad();
        branchPage.clickMedicalQuickLink();
        ReportStep.infoWithScreenshot("Medical", "Medical");

        // assertVisualMatch("findBranchAndroid", "findBranchIos");
        // assertVisualMatch(BaselineType.REAL,"onboardingCarousal1Android","onboardingCarousal1Ios");
    }












    @Test(groups = { "visual2" }, description = "ssoScreenComponents")

    public void ssoLoginPage() throws Exception {

        // Normal flow

        WelcomePage welcomePage = new WelcomePage(getDriver());
        SSOLoginRegisterForgotPasswordPage ssoPage = new SSOLoginRegisterForgotPasswordPage(getDriver());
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

        // Standard visual validation
        // assertVisualMatch(true,"Design team
        // approved","carousalOneASndroid","carousalOneIos");

        ReportStep.infoWithScreenshot("Dashboard", "ssoLogin");

        // assertVisualMatch("ssoLoginAndroid", "ssoLoginIos");
        // assertVisualMatch(BaselineType.REAL,"onboardingCarousal1Android","onboardingCarousal1Ios");
    }

}
