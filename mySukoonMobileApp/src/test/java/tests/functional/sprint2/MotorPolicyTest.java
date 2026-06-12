// package tests.functional.sprint2;

// import data.DataLoader;
// import framework.base.BaseTest;
// import framework.driver.DriverManager;
// import framework.pages.LegalTermsPage;
// import framework.pages.SSOLoginRegisterForgotPasswordPage;
// import framework.pages.WelcomePage;
// import framework.reports.ReportStep;
// import io.appium.java_client.AppiumDriver;
// import org.testng.Assert;
// import org.testng.annotations.Test;

// import java.util.Map;

// public class MotorPolicyTest extends BaseTest {

//         private AppiumDriver driver;
//         private WelcomePage welcomePage;
//         private SSOLoginRegisterForgotPasswordPage ssoPage;
//         private LegalTermsPage legalTermsPage;

//         @Test(groups = { "functional", "sprint2",
//                         "legaltermsNA" }, description = "Legal Terms - Validate Terms Modal Display and Components After Add Motor Policy")
//         public void testTermsModalDisplayAndComponents() throws InterruptedException {

//                 driver = DriverManager.getDriver();
//                 welcomePage = new WelcomePage(driver);
//                 ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
//                 legalTermsPage = new LegalTermsPage(driver);

//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
//                 String registeredEmail = (String) ssoData.get("registeredEmail");
//                 String password = (String) ssoData.get("defaultPassword");

//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> motorPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
//                                 "motorPolicy");
//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> termsModalData = (Map<String, Object>) motorPolicyData.get("termsModal");
//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> validationMessages = (Map<String, Object>) motorPolicyData
//                                 .get("validationMessages");

//                 ReportStep.info("Navigating to Dashboard via Sign In flow");

//                 welcomePage.clickGetStarted();
//                 welcomePage.clickIamSukoonCustomer();
//                 welcomePage.clickSignInWithEmail();
//                 // Thread.sleep(5000);
//                 Assert.assertTrue(ssoPage.isSignInDisplayed(), "signin page not displayed");
//                 ssoPage.enterEmail(registeredEmail);
//                 ssoPage.enterPassword(password);
//                 ssoPage.clickLoginButton();
//                 ssoPage.clickSkipForNowButton();
//                 if (ssoPage.isSkipForNowButtonPresent()) {
//                         ssoPage.clickBiometricCloseButton();

//                 } else {

//                         ReportStep.info("Biometric popup screen not displayed. Continuing...");
//                 }

//                 ReportStep.info("AC1: Validating Terms of Use modal displayed immediately after Add Motor Policy");


//                 // Assert.assertTrue(legalTermsPage.isDashboardDisplayed(),
//                 //                 (String) validationMessages.get("dashboardDisplayed"));


//                 legalTermsPage.clickAddMotorPolicyButton();
//                 legalTermsPage.waitForTermsModalToLoad();

//                 Assert.assertTrue(legalTermsPage.isTermsModalDisplayed(),
//                                 (String) validationMessages.get("termsModalDisplayed"));

//                 ReportStep.info("AC2: Validating Terms modal components - title, body, I Agree, close button");

//                 Assert.assertTrue(legalTermsPage.isModalTitleDisplayed(),
//                                 (String) validationMessages.get("termsTitleDisplayed"));

//                 Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
//                                 (String) validationMessages.get("agreeButtonDisplayed"));

//                 Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
//                                 (String) validationMessages.get("readFullTermsButtonDisplayed"));

//                 ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "TermsModal");
//         }

//         // Click on agree and verify link policy screen is displayed
//         @Test(groups = { "functional", "sprint2",
//                         "legaltermsNA" }, description = "Legal Terms - Validate I Agree Routes to Link Motor Policy Screen")
//         public void testAgreeButtonRoutesToLinkMotorPolicy() {

//                 driver = DriverManager.getDriver();
//                 welcomePage = new WelcomePage(driver);
//                 ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
//                 legalTermsPage = new LegalTermsPage(driver);

//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
//                 String registeredEmail = (String) ssoData.get("registeredEmail");
//                 String password = (String) ssoData.get("defaultPassword");

//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> motorPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
//                                 "motorPolicy");
//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> validationMessages = (Map<String, Object>) motorPolicyData
//                                 .get("validationMessages");

//                 ReportStep.info("Navigating to Dashboard via Sign In flow");

//                 welcomePage.clickGetStarted();
//                 welcomePage.clickIamSukoonCustomer();
//                 welcomePage.clickSignInWithEmail();
//                   Assert.assertTrue(ssoPage.isSignInDisplayed(), "signin page not displayed");

//                 ssoPage.enterEmail(registeredEmail);
//                 ssoPage.enterPassword(password);
//                 ssoPage.clickLoginButton();

//                 ssoPage.clickSkipForNowButton();
//                 if (ssoPage.isSkipForNowButtonPresent()) {
//                         ssoPage.clickBiometricCloseButton();

//                 } else {

//                         ReportStep.info("Biometric popup screen not displayed. Continuing...");
//                 }

//                 legalTermsPage.clickAddMotorPolicyButton();
//                 legalTermsPage.waitForTermsModalToLoad();

//                 ReportStep.info("AC3: Validating I Agree button routes to Link Your Motor Policy screen");

//                 legalTermsPage.clickAgreeButtonModal();

//                 Assert.assertTrue(legalTermsPage.isLinkPolicyScreenLoaded(),
//                                 (String) validationMessages.get("linkPolicyTitleDisplayed"));

//                 ReportStep.infoWithScreenshot("Link Motor Policy screen displayed successfully", "LinkMotorPolicy");
//         }

//         // TC:2 Link Motor > pop up > agree > Mulkiya text box > go back > Link Motor > Mulkiya text box (no pop up)
//         //Pass
//         @Test(groups = { "functional", "sprint2",
//                         "legalterms" }, description = "Legal Terms - Validate I Agree screen is not displyed if already agreed")
//         public void testAgreeButtonReapperance() {

//                 driver = DriverManager.getDriver();
//                 welcomePage = new WelcomePage(driver);
//                 ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
//                 legalTermsPage = new LegalTermsPage(driver);

//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
//                 String registeredEmail = (String) ssoData.get("registeredEmail");
//                 String password = (String) ssoData.get("defaultPassword");

//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> motorPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
//                                 "motorPolicy");
//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> validationMessages = (Map<String, Object>) motorPolicyData
//                                 .get("validationMessages");

//                 ReportStep.info("Navigating to Dashboard via Sign In flow");

//                 welcomePage.clickGetStarted();
//                 welcomePage.clickIamSukoonCustomer();
//                 welcomePage.clickSignInWithEmail();
//                   Assert.assertTrue(ssoPage.isSignInDisplayed(), "signin page not displayed");
//                 ssoPage.enterEmail(registeredEmail);
//                 ssoPage.enterPassword(password);
//                 ssoPage.clickLoginButton();

//                 ssoPage.clickSkipForNowButton();
//                 if (ssoPage.isSkipForNowButtonPresent()) {
//                         ssoPage.clickBiometricCloseButton();

//                 } else {

//                         ReportStep.info("Biometric popup screen not displayed. Continuing...");
//                 }

//                 legalTermsPage.clickAddMotorPolicyButton();
//                 legalTermsPage.waitForTermsModalToLoad();

//                 ReportStep.info("AC3: Validating I Agree button routes to Link Your Motor Policy screen");

//                 legalTermsPage.clickAgreeButtonModal();

//                 Assert.assertTrue(legalTermsPage.isLinkPolicyScreenLoaded(),
//                                 (String) validationMessages.get("linkPolicyTitleDisplayed"));

//                 legalTermsPage.clickBackPolicyScreen();
//                 Assert.assertTrue(legalTermsPage.isWelcomeButtonDisplayed(),
//                                 (String) validationMessages.get("dashboardDisplayed"));

//                 legalTermsPage.clickAddMotorPolicyButton();
//                 Assert.assertTrue(legalTermsPage.isLinkPolicyScreenLoaded(),
//                                 (String) validationMessages.get("dashboardDisplayed"));

//                 ReportStep.infoWithScreenshot(
//                                 "Link Motor > pop up > agree > Mulkiya text box > go back > Link Motor > Mulkiya text box (no pop up)",
//                                 "LinkMotorPolicy");
//         }

//         // TC:1 Link Motor > pop up > Close > go back > Link Motor > pop up > Agree > Mulkiya text box"
//         //pass
//         @Test(groups = { "functional", "sprint2",
//                         "legalterms" }, description = "Legal Terms - Validate Close Button Returns to Dashboard")
//         public void testCloseButtonReturnsToDashboard() {

//                 driver = DriverManager.getDriver();
//                 welcomePage = new WelcomePage(driver);
//                 ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
//                 legalTermsPage = new LegalTermsPage(driver);

//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
//                 String registeredEmail = (String) ssoData.get("registeredEmail");
//                 String password = (String) ssoData.get("defaultPassword");

//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> motorPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
//                                 "motorPolicy");
//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> validationMessages = (Map<String, Object>) motorPolicyData
//                                 .get("validationMessages");

//                 ReportStep.info("Navigating to Dashboard via Sign In flow");

//                 welcomePage.clickGetStarted();
//                 welcomePage.clickIamSukoonCustomer();
//                 welcomePage.clickSignInWithEmail();
//                   Assert.assertTrue(ssoPage.isSignInDisplayed(), "signin page not displayed");
//                 ssoPage.enterEmail(registeredEmail);
//                 ssoPage.enterPassword(password);
//                 ssoPage.clickLoginButton();

//                 ssoPage.clickSkipForNowButton();
//                 if (ssoPage.isSkipForNowButtonPresent()) {
//                         ssoPage.clickBiometricCloseButton();

//                 } else {

//                         ReportStep.info("Biometric popup screen not displayed. Continuing...");
//                 }
//                 // ssoPage.clickBiometricCloseButton();

//                 legalTermsPage.clickAddMotorPolicyButton();
//                 legalTermsPage.waitForTermsModalToLoad();

//                 ReportStep.info("AC4: Validating Close button dismisses modal and returns to dashboard");

//                 legalTermsPage.clickCloseButton();
//                 legalTermsPage.waitForDashboardToLoad();

//                 Assert.assertTrue(legalTermsPage.isWelcomeButtonDisplayed(),
//                                 (String) validationMessages.get("dashboardDisplayed"));

//                 legalTermsPage.clickAddMotorPolicyButton();
//                 Assert.assertTrue(legalTermsPage.isTermsModalDisplayed(),
//                                 (String) validationMessages.get("termsModalDisplayed"));

//                 legalTermsPage.clickAgreeButtonModal();
//                 Assert.assertTrue(legalTermsPage.isLinkPolicyScreenLoaded(),
//                                 (String) validationMessages.get("dashboardDisplayed"));

//                 ReportStep.infoWithScreenshot("Link Motor > pop up > Close > go back > Link Motor > pop up > Agree > Mulkiya text box", "DashboardAfterClose");
//         }

//         // tc:3 Link Motor > pop up > Read Full > Assert > agree >  Mulkiya text box
//         // pass
//         @Test(groups = { "functional", "sprint2",
//                         "legalterms6" }, description = "Legal Terms - Validate Read Full Terms Opens Full Screen and Back Arrow Returns to Modal")
//         public void testReadFullTermsAndBackNavigation() {

//                 driver = DriverManager.getDriver();
//                 welcomePage = new WelcomePage(driver);
//                 ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
//                 legalTermsPage = new LegalTermsPage(driver);

//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
//                 String registeredEmail = (String) ssoData.get("registeredEmail");
//                 String password = (String) ssoData.get("defaultPassword");

//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> motorPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
//                                 "motorPolicy");
//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> validationMessages = (Map<String, Object>) motorPolicyData
//                                 .get("validationMessages");
//                 String platform = driver.getCapabilities().getPlatformName().name();

//                 ReportStep.info("Navigating to Dashboard via Sign In flow");

//                 welcomePage.clickGetStarted();
//                 welcomePage.clickIamSukoonCustomer();
//                 welcomePage.clickSignInWithEmail();
//                  // Assert.assertTrue(ssoPage.isSignInDisplayed(), "signin page not displayed");
//                 ssoPage.enterEmail(registeredEmail);
//                 ssoPage.enterPassword(password);
//                 ssoPage.clickLoginButton();

//                 ssoPage.clickSkipForNowButton();
//                 if (ssoPage.isSkipForNowButtonPresent()) {
//                         ssoPage.clickBiometricCloseButton();

//                 } else {

//                         ReportStep.info("Biometric popup screen not displayed. Continuing...");
//                 }

//                 legalTermsPage.clickAddMotorPolicyButton();
//                 legalTermsPage.waitForTermsModalToLoad();

//                 ReportStep.info("AC5: Validating Read Full Terms & Conditions opens full screen with complete content");

//                 legalTermsPage.clickReadFullTermsCTA();
//                 legalTermsPage.waitForFullTermsScreenToLoad();

//                 if (platform.equalsIgnoreCase("android")) {

//                         legalTermsPage.scrollToText("15. Governing Law and Jurisdiction");

//                 } else {
//                         legalTermsPage.scrollToBottomIOS();
//                 }

//                 Assert.assertTrue(legalTermsPage.isFullTermsBodyDisplayed(),
//                                 (String) validationMessages.get("fullTermsBodyDisplayed"));

//                 Assert.assertTrue(legalTermsPage.isBackArrowDisplayed(),
//                                 (String) validationMessages.get("backArrowDisplayed"));

//                 Assert.assertTrue(legalTermsPage.isAgreeButtonFullDisplayed(),
//                                 (String) validationMessages.get("fullTermsAgreeButtonDisplayed"));

//                 ReportStep.infoWithScreenshot("Full Terms screen validated successfully", "FullTermsScreen");

//                 ReportStep.info("AC6: Validating Back arrow returns to Terms modal");
//                 legalTermsPage.clickFullTcAgree();
//                 Assert.assertTrue(legalTermsPage.isLinkPolicyScreenLoaded(),
//                                 (String) validationMessages.get("dashboardDisplayed"));

//                 ReportStep.infoWithScreenshot("Link Motor > pop up > Read Full > Assert > agree >  Mulkiya text box", "BackToModal");
//         }

//         // tc4:Link Morot > popup > agree > enter mulkiya > enter chasis number > success
//         //pass
//         @Test(groups = { "functional", "sprint2",
//                         "legalterms5" }, description = "Legal Terms - Validate linking of motor policy")
//         public void testLinkMotorPolicy() throws InterruptedException {

//                 driver = DriverManager.getDriver();
//                 welcomePage = new WelcomePage(driver);
//                 ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);
//                 legalTermsPage = new LegalTermsPage(driver);

//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
//                 // Map<String, Object> motorData = (Map<String, Object>)
//                 // DataLoader.get("sukoon-content.json", "motorPolicy");

//                 String registeredEmail = (String) ssoData.get("registeredEmail");
//                 String password = (String) ssoData.get("defaultPassword");

//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> motorPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
//                                 "motorPolicy");

//                 String tcNumber = (String) motorPolicyData.get("tcNumber");
//                 String chasisNumber = (String) motorPolicyData.get("chasisNumber");
//                 @SuppressWarnings("unchecked")
//                 Map<String, Object> validationMessages = (Map<String, Object>) motorPolicyData
//                                 .get("validationMessages");

//                 ReportStep.info("Navigating to Dashboard via Sign In flow");

//                 welcomePage.clickGetStarted();
//                 welcomePage.clickIamSukoonCustomer();
//                 welcomePage.clickSignInWithEmail();
//                // Assert.assertTrue(ssoPage.isSignInDisplayed(), "signin page not displayed");
//                 ssoPage.enterEmail(registeredEmail);
//                 ssoPage.enterPassword(password);
//                 ssoPage.clickLoginButton();

//                 ssoPage.clickSkipForNowButton();
//                 if (ssoPage.isSkipForNowButtonPresent()) {
//                         ssoPage.clickBiometricCloseButton();

//                 } else {

//                         ReportStep.info("Biometric popup screen not displayed. Continuing...");
//                 }
//                 // ssoPage.clickBiometricCloseButton();

//                 legalTermsPage.clickAddMotorPolicyButton();
//                 legalTermsPage.waitForTermsModalToLoad();


//                 legalTermsPage.clickAgreeButtonModal();
//                 // legalTermsPage.isForLinkPolicyScreenToLoad();

//                 Assert.assertTrue(legalTermsPage.isLinkPolicyScreenLoaded(),
//                                 (String) validationMessages.get("linkPolicyTitleDisplayed"));

//                 // Take TC data from json

//                 legalTermsPage.enterMotorTC(tcNumber);

//                 legalTermsPage.clicknextButtonLinkPolicy();

//                 legalTermsPage.enterChasis(chasisNumber);
//                 legalTermsPage.clicknextButtonLinkPolicyChasis();
//                 if(legalTermsPage.isPolicyLinked()){
//                               ReportStep.info("policyLinked Successfully");
//                           ReportStep.infoWithScreenshot("end to end flow linking success", "LinkMotorPolicy");}
//                  else{
//                         ReportStep.info("policy not Linked ");}
//                  }             
//                 // validation policy linked successfully screen pending with new data

              
        

// }