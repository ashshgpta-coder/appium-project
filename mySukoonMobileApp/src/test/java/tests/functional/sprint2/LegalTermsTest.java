package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.LegalTermsPage;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.WelcomePage;
import framework.reports.ReportStep;
import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class LegalTermsTest extends BaseTest {

    private AppiumDriver driver;
    private WelcomePage welcomePage;
    private SSOLoginRegisterForgotPasswordPage ssoPage;
    private LegalTermsPage legalTermsPage;

    @Test(groups = { "functional", "sprint2",
            "legalterms" }, description = "Legal Terms - Validate Terms Modal Display and Components After Add Motor Policy")
    public void testTermsModalDisplayAndComponents() throws InterruptedException {

        driver = DriverManager.getDriver();
        welcomePage = new WelcomePage(driver);
        ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
        legalTermsPage = new LegalTermsPage(driver);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("registeredEmail");
        String password = (String) ssoData.get("defaultPassword");

        @SuppressWarnings("unchecked")
        Map<String, Object> motorPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
                "motorPolicy");
        @SuppressWarnings("unchecked")
        Map<String, Object> termsModalData = (Map<String, Object>) motorPolicyData.get("termsModal");
        @SuppressWarnings("unchecked")
        Map<String, Object> validationMessages = (Map<String, Object>) motorPolicyData.get("validationMessages");

        ReportStep.info("Navigating to Dashboard via Sign In flow");

        welcomePage.clickGetStarted();
        welcomePage.clickIamSukoonCustomer();
        welcomePage.clickSignInWithEmail();
        //Thread.sleep(5000);
        Assert.assertTrue(ssoPage.isSignInDisplayed(),"signin page not displayed");
        ssoPage.enterEmail(registeredEmail);
        ssoPage.enterPassword(password);
        ssoPage.clickLoginButton();

        ssoPage.clickSkipForNowButton();
        ssoPage.clickBiometricCloseButton();

        Assert.assertTrue(legalTermsPage.isDashboardDisplayed(),
                (String) validationMessages.get("dashboardDisplayed"));

        ReportStep.info("AC1: Validating Terms of Use modal displayed immediately after Add Motor Policy");

        legalTermsPage.clickAddMotorPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();

        Assert.assertTrue(legalTermsPage.isTermsModalDisplayed(),
                (String) validationMessages.get("termsModalDisplayed"));

        ReportStep.info("AC2: Validating Terms modal components - title, body, I Agree, close button");

        Assert.assertTrue(legalTermsPage.isModalTitleDisplayed(),
                (String) validationMessages.get("termsTitleDisplayed"));

        Assert.assertTrue(legalTermsPage.isModalBodyDisplayed(),
                (String) validationMessages.get("termsBodyDisplayed"));

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                (String) validationMessages.get("agreeButtonDisplayed"));

        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                (String) validationMessages.get("readFullTermsButtonDisplayed"));

        Assert.assertTrue(legalTermsPage.isCloseButtonDisplayed(),
                (String) validationMessages.get("closeButtonDisplayed"));

        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "TermsModal");
    }

//     @Test(groups = { "functional", "sprint2",
//             "legalterms" }, description = "Legal Terms - Validate I Agree Routes to Link Motor Policy Screen")
//     public void testAgreeButtonRoutesToLinkMotorPolicy() {

//         driver = DriverManager.getDriver();
//         welcomePage = new WelcomePage(driver);
//         ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
//         legalTermsPage = new LegalTermsPage(driver);

//         @SuppressWarnings("unchecked")
//         Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
//         String registeredEmail = (String) ssoData.get("registeredEmail");
//         String password = (String) ssoData.get("defaultPassword");

//         @SuppressWarnings("unchecked")
//         Map<String, Object> motorPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
//                 "motorPolicy");
//         @SuppressWarnings("unchecked")
//         Map<String, Object> validationMessages = (Map<String, Object>) motorPolicyData.get("validationMessages");

//         ReportStep.info("Navigating to Dashboard via Sign In flow");

//         welcomePage.clickGetStarted();
//         welcomePage.clickIamSukoonCustomer();
//         welcomePage.clickSignInWithEmail();

//         ssoPage.enterEmail(registeredEmail);
//         ssoPage.enterPassword(password);
//         ssoPage.clickLoginButton();

//         ssoPage.clickSkipForNowButton();
//         ssoPage.clickBiometricCloseButton();

//         legalTermsPage.clickAddMotorPolicyButton();
//         legalTermsPage.waitForTermsModalToLoad();

//         ReportStep.info("AC3: Validating I Agree button routes to Link Your Motor Policy screen");

//         legalTermsPage.clickAgreeButtonModal();
//         legalTermsPage.waitForLinkPolicyScreenToLoad();

//         Assert.assertTrue(legalTermsPage.isLinkPolicyScreenDisplayed(),
//                 (String) validationMessages.get("linkPolicyTitleDisplayed"));

//         Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
//                 (String) validationMessages.get("linkPolicyTitleTextMatch"));

//         ReportStep.infoWithScreenshot("Link Motor Policy screen displayed successfully", "LinkMotorPolicy");
//     }

//     @Test(groups = { "functional", "sprint2",
//             "legalterms" }, description = "Legal Terms - Validate Close Button Returns to Dashboard")
//     public void testCloseButtonReturnsToDashboard() {

//         driver = DriverManager.getDriver();
//         welcomePage = new WelcomePage(driver);
//         ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
//         legalTermsPage = new LegalTermsPage(driver);

//         @SuppressWarnings("unchecked")
//         Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
//         String registeredEmail = (String) ssoData.get("registeredEmail");
//         String password = (String) ssoData.get("defaultPassword");

//         @SuppressWarnings("unchecked")
//         Map<String, Object> motorPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
//                 "motorPolicy");
//         @SuppressWarnings("unchecked")
//         Map<String, Object> validationMessages = (Map<String, Object>) motorPolicyData.get("validationMessages");

//         ReportStep.info("Navigating to Dashboard via Sign In flow");

//         welcomePage.clickGetStarted();
//         welcomePage.clickIamSukoonCustomer();
//         welcomePage.clickSignInWithEmail();

//         ssoPage.enterEmail(registeredEmail);
//         ssoPage.enterPassword(password);
//         ssoPage.clickLoginButton();

//         ssoPage.clickSkipForNowButton();
//         ssoPage.clickBiometricCloseButton();

//         legalTermsPage.clickAddMotorPolicyButton();
//         legalTermsPage.waitForTermsModalToLoad();

//         ReportStep.info("AC4: Validating Close button dismisses modal and returns to dashboard");

//         legalTermsPage.clickCloseButton();
//         legalTermsPage.waitForDashboardToLoad();

//         Assert.assertTrue(legalTermsPage.isDashboardDisplayed(),
//                 (String) validationMessages.get("dashboardDisplayed"));

//         ReportStep.infoWithScreenshot("Dashboard displayed after closing Terms modal", "DashboardAfterClose");
//     }

//     @Test(groups = { "functional", "sprint2",
//             "legalterms" }, description = "Legal Terms - Validate Read Full Terms Opens Full Screen and Back Arrow Returns to Modal")
//     public void testReadFullTermsAndBackNavigation() {

//         driver = DriverManager.getDriver();
//         welcomePage = new WelcomePage(driver);
//         ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
//         legalTermsPage = new LegalTermsPage(driver);

//         @SuppressWarnings("unchecked")
//         Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
//         String registeredEmail = (String) ssoData.get("registeredEmail");
//         String password = (String) ssoData.get("defaultPassword");

//         @SuppressWarnings("unchecked")
//         Map<String, Object> motorPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
//                 "motorPolicy");
//         @SuppressWarnings("unchecked")
//         Map<String, Object> validationMessages = (Map<String, Object>) motorPolicyData.get("validationMessages");

//         ReportStep.info("Navigating to Dashboard via Sign In flow");

//         welcomePage.clickGetStarted();
//         welcomePage.clickIamSukoonCustomer();
//         welcomePage.clickSignInWithEmail();

//         ssoPage.enterEmail(registeredEmail);
//         ssoPage.enterPassword(password);
//         ssoPage.clickLoginButton();

//         ssoPage.clickSkipForNowButton();
//         ssoPage.clickBiometricCloseButton();

//         legalTermsPage.clickAddMotorPolicyButton();
//         legalTermsPage.waitForTermsModalToLoad();

//         ReportStep.info("AC5: Validating Read Full Terms & Conditions opens full screen with complete content");

//         legalTermsPage.clickReadFullTermsCTA();
//         legalTermsPage.waitForFullTermsScreenToLoad();

//         Assert.assertTrue(legalTermsPage.isFullTermsScreenDisplayed(),
//                 (String) validationMessages.get("fullTermsTitleDisplayed"));

//         Assert.assertTrue(legalTermsPage.isFullTermsTitleDisplayed(),
//                 (String) validationMessages.get("fullTermsTitleDisplayed"));

//         Assert.assertTrue(legalTermsPage.isFullTermsBodyDisplayed(),
//                 (String) validationMessages.get("fullTermsBodyDisplayed"));

//         Assert.assertTrue(legalTermsPage.isBackArrowDisplayed(),
//                 (String) validationMessages.get("backArrowDisplayed"));

//         Assert.assertTrue(legalTermsPage.isAgreeButtonFullDisplayed(),
//                 (String) validationMessages.get("fullTermsAgreeButtonDisplayed"));

//         ReportStep.infoWithScreenshot("Full Terms screen validated successfully", "FullTermsScreen");

//         ReportStep.info("AC6: Validating Back arrow returns to Terms modal");

//         legalTermsPage.clickBackArrow();
//         legalTermsPage.waitForTermsModalToLoad();

//         Assert.assertTrue(legalTermsPage.isTermsModalDisplayed(),
//                 (String) validationMessages.get("returnedToModal"));

//         ReportStep.infoWithScreenshot("Returned to Terms modal successfully", "BackToModal");
//     }

//     @Test(groups = { "functional", "sprint2",
//             "legalterms" }, description = "Legal Terms - Validate I Agree on Full Screen Routes to Link Motor Policy")
//     public void testAgreeButtonOnFullScreenRoutesToLinkMotorPolicy() {

//         driver = DriverManager.getDriver();
//         welcomePage = new WelcomePage(driver);
//         ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
//         legalTermsPage = new LegalTermsPage(driver);

//         @SuppressWarnings("unchecked")
//         Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
//         String registeredEmail = (String) ssoData.get("registeredEmail");
//         String password = (String) ssoData.get("defaultPassword");

//         @SuppressWarnings("unchecked")
//         Map<String, Object> motorPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
//                 "motorPolicy");
//         @SuppressWarnings("unchecked")
//         Map<String, Object> validationMessages = (Map<String, Object>) motorPolicyData.get("validationMessages");

//         ReportStep.info("Navigating to Dashboard via Sign In flow");

//         welcomePage.clickGetStarted();
//         welcomePage.clickIamSukoonCustomer();
//         welcomePage.clickSignInWithEmail();

//         ssoPage.enterEmail(registeredEmail);
//         ssoPage.enterPassword(password);
//         ssoPage.clickLoginButton();

//         ssoPage.clickSkipForNowButton();
//         ssoPage.clickBiometricCloseButton();

//         legalTermsPage.clickAddMotorPolicyButton();
//         legalTermsPage.waitForTermsModalToLoad();

//         legalTermsPage.clickReadFullTermsCTA();
//         legalTermsPage.waitForFullTermsScreenToLoad();

//         ReportStep.info("AC7: Validating I Agree on full screen routes to Link Your Motor Policy screen");

//         legalTermsPage.clickAgreeButtonFull();
//         legalTermsPage.waitForLinkPolicyScreenToLoad();

//         Assert.assertTrue(legalTermsPage.isLinkPolicyScreenDisplayed(),
//                 (String) validationMessages.get("linkPolicyTitleDisplayed"));

//         ReportStep.infoWithScreenshot("Link Motor Policy screen displayed from Full Terms",
//                 "LinkMotorPolicyFromFull");
//     }

//     @Test(groups = { "functional", "sprint2",
//             "legalterms" }, description = "Legal Terms - Validate Loader Display During Content Fetch")
//     public void testLoaderDisplayDuringContentFetch() {

//         driver = DriverManager.getDriver();
//         welcomePage = new WelcomePage(driver);
//         ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
//         legalTermsPage = new LegalTermsPage(driver);

//         @SuppressWarnings("unchecked")
//         Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
//         String registeredEmail = (String) ssoData.get("registeredEmail");
//         String password = (String) ssoData.get("defaultPassword");

//         @SuppressWarnings("unchecked")
//         Map<String, Object> motorPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
//                 "motorPolicy");
//         @SuppressWarnings("unchecked")
//         Map<String, Object> validationMessages = (Map<String, Object>) motorPolicyData.get("validationMessages");

//         ReportStep.info("Navigating to Dashboard via Sign In flow");

//         welcomePage.clickGetStarted();
//         welcomePage.clickIamSukoonCustomer();
//         welcomePage.clickSignInWithEmail();

//         ssoPage.enterEmail(registeredEmail);
//         ssoPage.enterPassword(password);
//         ssoPage.clickLoginButton();

//         ssoPage.clickSkipForNowButton();
//         ssoPage.clickBiometricCloseButton();

//         ReportStep.info("Validating loader is displayed while Sitecore content is being fetched");

//         legalTermsPage.clickAddMotorPolicyButton();

//         boolean loaderDisplayed = legalTermsPage.isLoaderDisplayed();

//         if (loaderDisplayed) {
//             ReportStep.info("Loader displayed successfully during content fetch");
//         }

//         legalTermsPage.waitForLoaderToDisappear();

//         Assert.assertTrue(legalTermsPage.isTermsModalDisplayed(),
//                 (String) validationMessages.get("termsModalDisplayed"));

//         ReportStep.infoWithScreenshot("Terms modal displayed after loader disappears", "TermsAfterLoader");
//     }
}