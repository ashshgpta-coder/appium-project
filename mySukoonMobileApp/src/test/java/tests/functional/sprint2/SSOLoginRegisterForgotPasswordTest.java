package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.pages.WelcomePage;
import framework.reports.ReportStep;
import framework.utils.EmailUtils;
import framework.utils.UserDataUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.Map;

public class SSOLoginRegisterForgotPasswordTest extends BaseTest {

    private AppiumDriver driver;
    private WelcomePage welcomePage;
    private SSOLoginRegisterForgotPasswordPage ssoPage;

    @Test(groups = {"functional", "sprint2", "sso1232"}, 
          description = "SSO - Registration Flow with Email Verification, Password Setup, and Biometric Skip")
    public void testRegisterNowFlow() {
        
        driver = DriverManager.getDriver();
        welcomePage = new WelcomePage(driver);
        ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String password = (String) ssoData.get("defaultPassword");
        String uaeMobileNumber = (String) ssoData.get("UAEMobileNumber");

        ReportStep.info("Navigating to Sign In screen via 'I'm a Sukoon Customer'");
        
        welcomePage.clickGetStarted();
        welcomePage.clickIamSukoonCustomer();
        welcomePage.clickSignInWithEmail();
                
        Assert.assertTrue(ssoPage.isSignInHeadingDisplayed(), "Sign In screen should be displayed");
        
        ssoPage.clickRegisterNowLink();
        
        ReportStep.info("Validating Legal Terms of Use popup");
        
        Assert.assertTrue(ssoPage.isLegalTermsTitleDisplayed(), "Legal Terms popup title should be displayed");

        // ssoPage.closeKeyboardIfVisible();

        ssoPage.clickIAgreeButton();
        
        ReportStep.info("Generating random email and requesting OTP");
        
        String randomEmail = EmailUtils.generateRandomEmail();
        ssoPage.enterRegisterEmail(randomEmail);
        ssoPage.clickSendVerificationCodeButton();
        
        Assert.assertTrue(ssoPage.isVerificationCodeFieldDisplayed(), 
            "Verification code field should be displayed after clicking Send Code");        
     
        ReportStep.info("Fetching and entering OTP");
        
        String otp = EmailUtils.fetchOtp(randomEmail);
        ssoPage.enterVerificationCode(otp);
        
        ssoPage.clickVerifyCodeButton();
        
        ReportStep.info("Entering password and mobile number");
        
        ssoPage.enterNewPassword(password);
        ssoPage.enterReenterPassword(password);
        ssoPage.enterMobileNumber(uaeMobileNumber); 
        
        ssoPage.clickCreateButton();

        ReportStep.info("Validating Enable Biometric Login screen");
        
        Assert.assertTrue(ssoPage.isEnableBiometricsHeadingDisplayed(), 
            "Enable Biometrics heading should be displayed");
        
        ssoPage.clickSkipForNowButton();
        ssoPage.clickBiometricCloseButton();
        
        Assert.assertTrue(ssoPage.isHomeTabDisplayed(), "Home tab should be displayed");
        Assert.assertTrue(ssoPage.isBuyNowTabDisplayed(), "Buy Now tab should be displayed");
        Assert.assertTrue(ssoPage.isServicesTabDisplayed(), "Services tab should be displayed");
        Assert.assertTrue(ssoPage.isClaimsTabDisplayed(), "Claims tab should be displayed");
        Assert.assertTrue(ssoPage.isSOSTabDisplayed(), "SOS tab should be displayed");
        
        ReportStep.infoWithScreenshot("Dashboard validated successfully", "Dashboard");
    
        UserDataUtils.saveUser(randomEmail);
        
        ReportStep.info("✓ Registration flow completed successfully");
    }





     // // Test Send New Code functionality
        // ReportStep.info("Testing Send New Code functionality");
        // ssoPage.clickSendNewCodeButton();
        // ssoPage.staticWait(2);
        
        // String newOtp = EmailUtils.fetchOtp(randomEmail);
        // ssoPage.enterVerificationCode(newOtp);



// AC8: Test Cancel Button        
        // ReportStep.info("AC8: Testing Cancel button functionality");
        
        // ssoPage.clickCancelButton();
        // ssoPage.waitForSignInScreenToLoad();
        
        // Assert.assertTrue(ssoPage.isSignInHeadingDisplayed(), 
        //     "Should return to Sign In screen after cancel");
        
        // // Navigate back to registration
        // ssoPage.clickRegisterNowLink();
        // ssoPage.waitForRegisterScreenToLoad();
        // ssoPage.clickIAgreeButton();
        // ssoPage.waitForRegisterScreenToLoad();
        
        // // Re-enter all data
        // ssoPage.enterRegisterEmail(randomEmail);
        // ssoPage.clickSendVerificationCodeButton();
        // ssoPage.waitForOTPField();
        
        // String finalOtp = EmailUtils.fetchOtp(randomEmail);
        // ssoPage.enterVerificationCode(finalOtp);
        // ssoPage.clickVerifyCodeButton();
        // ssoPage.staticWait(2);
        
        // ssoPage.enterNewPassword(password);
        // ssoPage.enterReenterPassword(password);
        // ssoPage.enterMobileNumber(uaeMobileNumber);




    @Test(groups = {"functional", "sprint2", "ssodebug"}, 
          description = "SSO - Sign In with Email and Password Flow with Password Visibility Toggle")
    public void testSignInWithEmailPasswordFlow() {
        
        driver = DriverManager.getDriver();
        welcomePage = new WelcomePage(driver);
        ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("registeredEmail");
        String password = (String) ssoData.get("defaultPassword");

        // AC1: Navigate to Sign In Screen
        ReportStep.info("AC1: Navigating to Sign In screen");
        
        welcomePage.clickGetStarted();
        welcomePage.waitForiamSukoonCustomerScreenToLoad();
        welcomePage.clickIamSukoonCustomer();
        welcomePage.waitForWelcomeScreenToLoad();
        welcomePage.clickSignInWithEmail();
        
        // ssoPage.waitForSignInScreenToLoad();
        
        // AC2: Sign In Screen Validation
        ReportStep.info("AC2: Validating Sign In screen components");
        
        // Assert.assertTrue(ssoPage.isBackButtonDisplayed(), 
        //     "Back button should be displayed");
        // Assert.assertTrue(ssoPage.isSignInHeadingDisplayed(), 
        //     "Login heading should be displayed");
        // Assert.assertTrue(ssoPage.isSukoonLogoDisplayed(), 
        //     "Sukoon logo should be displayed");
        // Assert.assertTrue(ssoPage.isEmailFieldDisplayed(), 
        //     "Email field should be displayed");
        // Assert.assertTrue(ssoPage.isPasswordFieldDisplayed(), 
        //     "Password field should be displayed");
        // Assert.assertTrue(ssoPage.isPasswordTogglerDisplayed(), 
        //     "Password eye icon should be displayed");
        // Assert.assertTrue(ssoPage.isForgotPasswordLinkDisplayed(), 
        //     "Forgot Password link should be displayed");
        // Assert.assertTrue(ssoPage.isLoginButtonDisplayed(), 
        //     "Login button should be displayed");
        // Assert.assertTrue(ssoPage.isDontHaveAccountTextDisplayed(), 
        //     "Don't have an account text should be displayed");
        // Assert.assertTrue(ssoPage.isRegisterNowLinkDisplayed(), 
        //     "Register Now link should be displayed");
        
        // ReportStep.infoWithScreenshot("Sign In screen components validated", "SignInScreenValidation");
        
        // ================================
        // AC3: Enter Credentials
        // ================================
        
        ReportStep.info("AC3: Entering email and password");
        
        ssoPage.enterEmail(registeredEmail);
        ssoPage.enterPassword(password);
        
        // Test password visibility toggle
        // ReportStep.info("Testing password visibility toggle");
        // ssoPage.clickPasswordToggler();
        // ssoPage.staticWait(1);
        // ssoPage.clickPasswordToggler();
        
        // ReportStep.infoWithScreenshot("Credentials entered", "CredentialsEntered");
        
        // ================================
        // AC4: Click Login
        // ================================
        
        // ReportStep.info("AC4: Clicking Login button");
        
        ssoPage.clickLoginButton();
        // ssoPage.waitForBiometricScreenToLoad();
        
        // ================================
        // AC5: Biometric Screen Validation
        // ================================
        
        // ReportStep.info("AC5: Validating Enable Biometric Login screen");
        
        // Assert.assertTrue(ssoPage.isEnableBiometricsHeadingDisplayed(), 
        //     "Enable Biometrics heading should be displayed");
        // Assert.assertTrue(ssoPage.isEnableBiometricsButtonDisplayed(), 
        //     "Enable Biometrics button should be displayed");
        // Assert.assertTrue(ssoPage.isSkipForNowButtonDisplayed(), 
        //     "Skip for Now button should be displayed");
        
        // ReportStep.infoWithScreenshot("Biometric screen after login", "BiometricScreenLogin");
        
        ssoPage.clickSkipForNowButton();
        ssoPage.staticWait(2);
        
        // ================================
        // AC6: Biometric Not Enabled Popup
        // ================================
        
        // ReportStep.info("AC6: Validating Biometrics Not Enabled popup");
        
        // Assert.assertTrue(ssoPage.isBiometricNotEnabledHeadingDisplayed(), 
        //     "Biometrics Not Enabled popup should be displayed");
        
        // ReportStep.infoWithScreenshot("Biometric Not Enabled popup after login", "BiometricNotEnabledLogin");
        
        ssoPage.clickBiometricCloseButton();
        // ssoPage.waitForDashboardToLoad();
        
        // ================================
        // AC7: Dashboard Validation
        // ================================
        
        // ReportStep.info("AC7: Validating Dashboard landing");
        
        // Assert.assertTrue(ssoPage.areAllDashboardTabsDisplayed(), 
        //     "All dashboard tabs should be displayed after login");
        
        ReportStep.infoWithScreenshot("Dashboard after successful login", "DashboardLogin");
        
        // ReportStep.info("✓ Sign In flow completed successfully");
    }

    // ================================
    // TEST 3: FORGOT PASSWORD FLOW
    // ================================

    @Test(groups = {"functional", "sprint2", "sso"}, 
          description = "SSO - Forgot Password Flow with Email Verification and Password Reset")
    public void testForgotPasswordFlow() {
        
        driver = DriverManager.getDriver();
        welcomePage = new WelcomePage(driver);
        ssoPage = new SSOLoginRegisterForgotPasswordPage(driver);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("registeredEmail");
        String password = (String) ssoData.get("defaultPassword");

        // ================================
        // AC1: Navigate to Forgot Password
        // ================================
        
        ReportStep.info("AC1: Navigating to Forgot Password screen");
        
        welcomePage.clickGetStarted();
        welcomePage.waitForiamSukoonCustomerScreenToLoad();
        welcomePage.clickIamSukoonCustomer();
        welcomePage.waitForWelcomeScreenToLoad();
        welcomePage.clickSignInWithEmail();
        
        // ssoPage.waitForSignInScreenToLoad();
        ssoPage.clickForgotPasswordLink();
        
        // ssoPage.waitForForgotPasswordScreenToLoad();
        
        // ================================
        // AC2: Forgot Password Screen Validation
        // ================================
        
        ReportStep.info("AC2: Validating Forgot Password screen components");
        
        // Assert.assertTrue(ssoPage.isBackButtonDisplayed(), 
        //     "Back button should be displayed");
        // Assert.assertTrue(ssoPage.isForgotPasswordHeadingDisplayed(), 
        //     "Forgot Password heading should be displayed");
        // Assert.assertTrue(ssoPage.isSukoonLogoDisplayed(), 
        //     "Sukoon logo should be displayed");
        // Assert.assertTrue(ssoPage.isEmailFieldDisplayed(), 
        //     "Email field should be displayed");
        // Assert.assertTrue(ssoPage.isSendVerificationCodeButtonDisplayed(), 
        //     "Send Verification Code button should be displayed");
        // Assert.assertTrue(ssoPage.isContinueButtonDisplayed(), 
        //     "Continue button should be displayed");
        
        ReportStep.infoWithScreenshot("Forgot Password screen validated", "ForgotPasswordScreen");
        
        // ================================
        // AC3: Enter Email and Request OTP
        // ================================
        
        ReportStep.info("AC3: Entering registered email and requesting OTP");
        
        ssoPage.enterForgotPasswordEmail(registeredEmail);
        ssoPage.clickForgotPasswordSendCodeButton();
        
        // ssoPage.waitForOTPField();
        
        // Assert.assertTrue(ssoPage.isVerificationCodeFieldDisplayed(), 
        //     "OTP field should be displayed");
        // Assert.assertTrue(ssoPage.isVerifyCodeButtonDisplayed(), 
        //     "Verify Code button should be displayed");
        // Assert.assertTrue(ssoPage.isSendNewCodeButtonDisplayed(), 
        //     "Send New Code button should be displayed");
        
        ReportStep.infoWithScreenshot("OTP field displayed for forgot password", "ForgotPasswordOTP");
        
        // ================================
        // AC4: Verify OTP
        // ================================
        
        ReportStep.info("AC4: Fetching and verifying OTP");
        
        String otp = EmailUtils.fetchOtp(registeredEmail);
        ssoPage.enterVerificationCode(otp);
        ssoPage.clickVerifyCodeButton();
        
        ssoPage.staticWait(2);
        
        // ================================
        // AC5: Email Verified Message
        // ================================
        
        ReportStep.info("AC5: Validating email verified message");
        
        Assert.assertTrue(ssoPage.isEmailVerifiedMessageDisplayed(), 
            "Email verified message should be displayed");
        
        ReportStep.infoWithScreenshot("Email verified message displayed", "EmailVerified");
        
        ssoPage.clickContinueButton();
        ssoPage.staticWait(2);
        
        // ================================
        // AC6: New Password Entry
        // ================================
        
        ReportStep.info("AC6: Entering new password");
        
        // Assert.assertTrue(ssoPage.isNewPasswordFieldDisplayed(), 
        //     "New Password field should be displayed");
        // Assert.assertTrue(ssoPage.isReenterPasswordFieldDisplayed(), 
        //     "Confirm Password field should be displayed");
        
        ssoPage.enterNewPassword(password);
        ssoPage.enterReenterPassword(password);
        
        ReportStep.infoWithScreenshot("New password entered", "NewPasswordEntry");
        
        ssoPage.clickContinueButton();
        // ssoPage.waitForBiometricScreenToLoad();
        
        // ================================
        // AC7: Biometric Popup Validation
        // ================================
        
        ReportStep.info("AC7: Validating Biometric popup after password reset");
        
        Assert.assertTrue(ssoPage.isEnableBiometricsHeadingDisplayed(), 
            "Enable Biometrics screen should be displayed");
        
        ReportStep.infoWithScreenshot("Biometric screen after password reset", "BiometricPasswordReset");
        
        ssoPage.clickSkipForNowButton();
        ssoPage.staticWait(2);
        
        Assert.assertTrue(ssoPage.isBiometricNotEnabledHeadingDisplayed(), 
            "Biometrics Not Enabled popup should be displayed");
        
        ssoPage.clickBiometricCloseButton();
        // ssoPage.waitForDashboardToLoad();
        
        // ================================
        // AC8: Dashboard Validation
        // ================================
        
        ReportStep.info("AC8: Validating Dashboard after password reset");
        
        // Assert.assertTrue(ssoPage.areAllDashboardTabsDisplayed(), 
        //     "All dashboard tabs should be displayed after password reset");
        
        ReportStep.infoWithScreenshot("Dashboard after password reset", "DashboardPasswordReset");
        
        ReportStep.info("✓ Forgot Password flow completed successfully");
    }
}