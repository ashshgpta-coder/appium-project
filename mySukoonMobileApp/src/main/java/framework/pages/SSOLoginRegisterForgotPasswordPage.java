package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import java.util.Collections;
import java.util.HashMap;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import com.aventstack.extentreports.util.Assert;

import java.time.Duration;

public class SSOLoginRegisterForgotPasswordPage extends BasePage {

    public SSOLoginRegisterForgotPasswordPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS - SIGN IN SCREEN
    // ================================

    // Sign In Screen Elements
    private final By androidSignInHeading = AppiumBy.androidUIAutomator("new UiSelector().text(\"Login\")");
    private final By androidSukoonLogo = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"Layer_1\")");
    private final By androidBackButton = AppiumBy
            .androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(0)");
    private final By androidEmailField = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"signInName\")");
    private final By androidPasswordField = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"password\")");
    private final By androidPasswordToggler = AppiumBy.id("passwordToggler");
    private final By androidForgotPasswordLink = AppiumBy
            .androidUIAutomator("new UiSelector().text(\"Forgot your password?\")");
    private final By androidLoginButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"next\")");

    private final By androidRegisterNowLink = AppiumBy.accessibilityId("Register now");
    private final By androidDontHaveAccountText = AppiumBy
            .xpath("//android.widget.TextView[@text='Don't have an account?']");

    // ================================
    // IOS LOCATORS - SIGN IN SCREEN
    // ================================

    private final By iosSignInHeading = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"Login\"`]");
    private final By iosSukoonLogo = AppiumBy.xpath("//XCUIElementTypeOther[@name='mySukoon Sign In']");

    private final By iosBackButton = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeButton'");
    private final By iosEmailField = AppiumBy.accessibilityId("Email Address");
    private final By iosPasswordField = AppiumBy.accessibilityId("Password");
    private final By iosForgotPasswordLink = AppiumBy
            .iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Forgot your password?\"`]");
    private final By iosLoginButton = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"Login\"`]");
    private final By iosRegisterNowLink = AppiumBy
            .iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Register now\"`]");
    private final By iosDontHaveAccountText = AppiumBy.accessibilityId("Don't have an account?");

    // ================================
    // ANDROID LOCATORS - REGISTER SCREEN
    // ================================

    private final By androidRegisterHeading = AppiumBy.xpath("//android.widget.TextView[@text=\"Register\"]");
    private final By androidRegisterEmailField = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"email\")");
    private final By androidSendVerificationCodeButton = AppiumBy.accessibilityId("Send verification code");
    private final By androidVerificationCodeField = AppiumBy
            .androidUIAutomator("new UiSelector().resourceId(\"VerificationCode\")");
    private final By androidVerifyCodeButton = AppiumBy.accessibilityId("Verify code");
    private final By androidSendNewCodeButton = AppiumBy.accessibilityId("Send new code");
    private final By androidNewPasswordField = AppiumBy
            .androidUIAutomator("new UiSelector().resourceId(\"newPassword\")");
    private final By androidReenterPasswordField = AppiumBy
            .androidUIAutomator("new UiSelector().resourceId(\"reenterPassword\")");
    private final By androidCountryDropdown = AppiumBy.androidUIAutomator("new UiSelector().text(\"UAE (+971)\")");
    private final By androidMobileField = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"mobile\")");
    private final By androidCreateButton = AppiumBy.accessibilityId("Create");
    private final By androidCancelButton = AppiumBy.accessibilityId("Cancel");

    // Legal Terms Popup
    private final By androidLegalTermsTitle = AppiumBy
            .androidUIAutomator("new UiSelector().text(\"Legal Terms of Use\")");
    private final By androidIAgreeButton = AppiumBy.androidUIAutomator("new UiSelector().text(\"I agree\")");

    // ================================
    // IOS LOCATORS - REGISTER SCREEN
    // ================================

    private final By iosRegisterHeading = AppiumBy
            .iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Register\"`]");
    private final By iosRegisterEmailField = AppiumBy.accessibilityId("Email");
    private final By iosSendVerificationCodeButton = AppiumBy.accessibilityId("Send verification code");
    private final By iosVerificationCodeField = AppiumBy.accessibilityId("Verification Code");
    private final By iosVerifyCodeButton = AppiumBy.accessibilityId("Verify code");
    private final By iosSendNewCodeButton = AppiumBy.accessibilityId("Send new code");

    private final By iosNewPasswordField = AppiumBy.accessibilityId("New Password");
    private final By iosReenterPasswordField = AppiumBy.accessibilityId("Confirm New Password");
    private final By iosCountryDropdown = AppiumBy.accessibilityId("UAE (+971)");
    private final By iosMobileField = AppiumBy.accessibilityId("Mobile Phone");

    private final By iosCreateButton = AppiumBy.accessibilityId("Create");
    private final By iosCancelButton = AppiumBy.accessibilityId("Cancel");

    // Legal Terms Popup
    private final By iosLegalTermsTitle = AppiumBy
            .iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Legal Terms of Use\"`]");
    private final By iosIAgreeButton = AppiumBy.accessibilityId("I agree");

    // ================================
    // ANDROID LOCATORS - FORGOT PASSWORD SCREEN
    // ================================

    private final By androidForgotPasswordHeading = AppiumBy
            .xpath("//android.widget.TextView[@text='Forgot Password']");
    private final By androidForgotPasswordEmailField = AppiumBy
            .androidUIAutomator("new UiSelector().resourceId(\"email\")");
    private final By androidForgotPasswordSendCodeButton = AppiumBy.androidUIAutomator("Send verification code");
    private final By androidForgotPasswordContinueButton = AppiumBy.accessibilityId("Continue");
    private final By androidForgotPasswordCancelButton = AppiumBy.accessibilityId("Cancel");
    private final By androidEmailVerifiedMessage = AppiumBy
            .androidUIAutomator("new UiSelector().resourceId(\"emailVerificationSSPRControl_success_message\")");

    // ================================
    // IOS LOCATORS - FORGOT PASSWORD SCREEN
    // ================================

    private final By iosForgotPasswordHeading = AppiumBy
            .iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Forgot Password\"`]");
    private final By iosForgotPasswordEmailField = AppiumBy.accessibilityId("Email");

    private final By iosForgotPasswordSendCodeButton = AppiumBy.accessibilityId("Send verification code");
    private final By iosForgotPasswordSendNewCodebutton = AppiumBy.accessibilityId("Send new code");
    private final By iosForgotpasswordEmailVerifiedText = AppiumBy
            .iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Email verified! Please continue.\"`]");
    private final By iosForgotPasswordContinueButton = AppiumBy.accessibilityId("Continue");
    private final By iosForgotPasswordCancelButton = AppiumBy.accessibilityId("Cancel");

    // ================================
    // ANDROID LOCATORS - BIOMETRIC & DASHBOARD
    // ================================

    private final By androidEnableBiometricsHeading = AppiumBy.accessibilityId("Enable biometric login screen");
    private final By androidEnableBiometricsButton = AppiumBy
            .androidUIAutomator("new UiSelector().text(\"ENABLE BIOMETRICS\")");
    private final By androidSkipForNowButton = AppiumBy.androidUIAutomator("new UiSelector().text(\"Skip for now\")");
    private final By androidRemindMeLaterButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"biometrics-setup-sheet-main-cta\")"); // new UiSelector().text("REMIND ME LATER") // ios- biometrics-setup-sheet-main-cta // chain - **/XCUIElementTypeOther[`name == "biometrics-setup-sheet-main-cta"`]


    private final By androidBiometricNotEnabledHeading = AppiumBy
            .xpath("//android.widget.TextView[@text='BIOMETRICS NOT ENABLED']");
    private final By androidBiometricCloseButton = AppiumBy
            .androidUIAutomator("new UiSelector().className(\"com.horcrux.svg.PathView\").instance(12)");

    // Dashboard Bottom Navigation
    private final By androidHomeTab = AppiumBy.accessibilityId("Home");
    private final By androidBuyNowTab = AppiumBy.accessibilityId("Buy Now");
    private final By androidServicesTab = AppiumBy.accessibilityId("Services");
    private final By androidClaimsTab = AppiumBy.accessibilityId("Claims");
    private final By androidSOSTab = AppiumBy.accessibilityId("SOS");

    // ================================
    // IOS LOCATORS - BIOMETRIC & DASHBOARD
    // ================================

    private final By iosEnableBiometricsHeading = AppiumBy.accessibilityId("Enable biometric login screen");
    private final By iosEnableBiometricsButton = AppiumBy.accessibilityId("biometric-setup-screen-main-cta");
    private final By iosSkipForNowButton = AppiumBy.accessibilityId("biometric-setup-screen-skip-link");
    private final By iosRemindMeLaterButton = AppiumBy.accessibilityId("biometrics-setup-sheet-main-cta");
    

    private final By iosBiometricNotEnabledHeading = AppiumBy.accessibilityId("Enable biometric login screen");
    private final By iosBiometricCloseButton = AppiumBy.accessibilityId("bottom-sheet-modal-close-button"); //bottom-sheet-modal-close-button

    // Dashboard Bottom Navigation
    private final By iosHomeTab = AppiumBy.accessibilityId("Home");
    private final By iosBuyNowTab = AppiumBy.accessibilityId("Buy Now");
    private final By iosServicesTab = AppiumBy.accessibilityId("Services");
    private final By iosClaimsTab = AppiumBy.accessibilityId("Claims");
    private final By iosSOSTab = AppiumBy.accessibilityId("SOS");

    // ================================
    // SIGN IN SCREEN - VALIDATIONS
    // ================================

    public boolean isSignInHeadingDisplayed() {

        return isDisplayed(androidSignInHeading, iosSignInHeading);
    }

    // public boolean isSukoonLogoDisplayed() {
    // return isDisplayed(androidSukoonLogo, iosSukoonLogo);
    // }

    // public boolean isBackButtonDisplayed() {
    // return isDisplayed(androidBackButton, iosBackButton);
    // }

    // public boolean isEmailFieldDisplayed() {
    // return isDisplayed(androidEmailField, iosEmailField);
    // }

    // public boolean isPasswordFieldDisplayed() {
    // return isDisplayed(androidPasswordField, iosPasswordField);
    // }

    // public boolean isPasswordTogglerDisplayed() {
    // return isDisplayed(androidPasswordToggler, androidPasswordToggler);
    // Verify iOS locator
    // }

    // public boolean isForgotPasswordLinkDisplayed() {
    // return isDisplayed(androidForgotPasswordLink, iosForgotPasswordLink);
    // }

    // public boolean isLoginButtonDisplayed() {
    // return isDisplayed(androidLoginButton, iosLoginButton);
    // }

    // public boolean isRegisterNowLinkDisplayed() {
    // return isDisplayed(androidRegisterNowLink, iosRegisterNowLink);
    // }

    // public boolean isDontHaveAccountTextDisplayed() {
    // return isDisplayed(androidDontHaveAccountText, iosDontHaveAccountText);
    // }

    // ================================
    // SIGN IN SCREEN - ACTIONS
    // ================================

    // public void clickBackButton() {
    // click(androidBackButton, iosBackButton);
    // }

    public void enterEmail(String email) {

        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            //staticWait(4);
            

            WebElement emailField = waitUtils.waitForVisibility(iosEmailField);
          
            

            tap(iosEmailField);

            staticWait(2);

            emailField.clear();
            staticWait(1);
            emailField.sendKeys(email);

            System.out.println("Entered Email : "
                    + emailField.getAttribute("value"));

        } else {

            WebElement emailField = waitUtils.waitForVisibility(androidEmailField);

            emailField.click();
            emailField.clear();
            emailField.sendKeys(email);
        }
    }

    private Object EmailElementsDisplayed() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'EmailElementsDisplayed'");
    }

    public void enterPassword(String password) {
        type(androidPasswordField, iosPasswordField, password);
    }

    public void clickForgotPasswordLink() {
        click(androidForgotPasswordLink, iosForgotPasswordLink);
    }

    public void clickLoginButton() {
        click(androidLoginButton, iosLoginButton);
    }

    public void clickRegisterNowLink() {
        click(androidRegisterNowLink, iosRegisterNowLink);
    }

        public boolean isLoginButtonDisplayed() {
        return isDisplayed(androidLoginButton, iosLoginButton);
    }


    public boolean isVerificationCodeFieldDisplayed() {
        return isDisplayed(androidVerificationCodeField, iosVerificationCodeField);
    }


    public boolean isLegalTermsTitleDisplayed() {
        return isDisplayed(androidLegalTermsTitle, iosLegalTermsTitle);
    }

    // ================================
    // REGISTER SCREEN - ACTIONS
    // ================================

    public void tap(By locator) {
         staticWait(4);

        WebElement element = driver.findElement(locator);

        Point point = element.getLocation();

        Dimension size = element.getSize();

        int centerX = point.getX() + (size.getWidth() / 2);
        int centerY = point.getY() + (size.getHeight() / 2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(new Pause(finger, Duration.ofMillis(150)));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(tap));
    }

    public void clickIAgreeButton() {

        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("android")) {
            tap(androidIAgreeButton);

        } else {

            click(androidIAgreeButton, iosIAgreeButton);
        }
    }

    public void closeKeyboardIfVisible() {
        try {
            String platform = driver.getCapabilities().getPlatformName().name();
            if (platform.equalsIgnoreCase("ios")) {
                try {
                    driver.executeScript("mobile: dismissKeyboard", new HashMap<String, Object>());
                } catch (Exception dismissFailure) {
                    try {
                        tapAt(200, 260);
                    } catch (Exception tapFailure) {
                        try {
                            driver.findElement(AppiumBy.accessibilityId("Return")).click();
                        } catch (Exception returnKeyFailure) {
                            driver.navigate().back();
                        }
                    }
                }
            } else {
                driver.navigate().back();
            }
            System.out.println("Keyboard dismissed");
        } catch (Exception e) {
            System.out.println("Unable to dismiss keyboard");
        }
    }

    private void tapAt(int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(new Pause(finger, Duration.ofMillis(150)));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(tap));
    }

    public void enterRegisterEmail(String email) {
        type(androidRegisterEmailField, iosRegisterEmailField, email);
    }

    public void clickSendVerificationCodeButton() {
        click(androidSendVerificationCodeButton, iosSendVerificationCodeButton);
    }

    public void enterVerificationCode(String otp) {

        WebElement otpField;

        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {

            otpField = driver.findElement(iosVerificationCodeField);
            otpField.click();
            otpField.clear();

            for (char digit : otp.toCharArray()) {

                otpField.sendKeys(String.valueOf(digit));
            }

        } else {

            otpField = waitUtils.waitForVisibility(androidVerificationCodeField);

            tap(androidVerificationCodeField);

            otpField.click();
            otpField.clear();
            otpField.sendKeys(otp);
        }

        System.out.println("Entered OTP Value : " + otp);
    }

    public void clickVerifyCodeButton() {
        click(androidVerifyCodeButton, iosVerifyCodeButton);
    }

    public void clickSendNewCodeButton() {
        click(androidSendNewCodeButton, iosSendNewCodeButton);
    }

    public void enterNewPassword(String password) {

        By locator;

        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {

            locator = iosNewPasswordField;

        } else {

            locator = androidNewPasswordField;
        }

        driver.findElement(locator).click();

        for (char character : password.toCharArray()) {

            driver.findElement(locator).sendKeys(String.valueOf(character));
        }

        String enteredPassword = driver.findElement(locator).getAttribute("value");
        System.out.println("Entered New Password : " + enteredPassword);
    }

    public void enterReenterPassword(String password) {

        WebElement reenterPasswordField;

        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {

            reenterPasswordField = driver.findElement(iosReenterPasswordField);

        } else {

            reenterPasswordField = driver.findElement(androidReenterPasswordField);
        }

        reenterPasswordField.click();
        reenterPasswordField.clear();

        for (char character : password.toCharArray()) {

            reenterPasswordField.sendKeys(String.valueOf(character));
        }

        String enteredPassword = reenterPasswordField.getAttribute("value");

        System.out.println("Entered Reenter Password : " + enteredPassword);
    }

    public void selectCountry(String country) {
        click(androidCountryDropdown, iosCountryDropdown);

    }

    public void enterMobileNumber(String mobile) {

        WebElement mobileField;

        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {

            mobileField = driver.findElement(iosMobileField);

        } else {

            mobileField = driver.findElement(androidMobileField);
        }

        mobileField.click();
        mobileField.clear();

        for (char digit : mobile.toCharArray()) {

            mobileField.sendKeys(String.valueOf(digit));
        }

        String enteredMobile = mobileField.getAttribute("value");

        System.out.println("Entered Mobile Number : " + enteredMobile);
    }

    public void clickCreateButton() {

        click(androidCreateButton, iosCreateButton);
    }

    public void clickCancelButton() {
        click(androidCancelButton, iosCancelButton);
    }

    // FORGOT PASSWORD SCREEN - VALIDATIONS
    public boolean isForgotPasswordHeadingDisplayed() {
        return isDisplayed(androidForgotPasswordHeading, iosForgotPasswordHeading);
    }

    public boolean isEmailVerifiedMessageDisplayed() {
        return isDisplayed(androidEmailVerifiedMessage, iosForgotpasswordEmailVerifiedText);
    }

    public boolean isContinueButtonDisplayed() {
        return isDisplayed(androidForgotPasswordContinueButton, iosForgotPasswordContinueButton);
    }

    // FORGOT PASSWORD SCREEN - ACTIONS
    public void enterForgotPasswordEmail(String email) {

        WebElement emailField;

        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {

            emailField = waitUtils.waitForVisibility(iosForgotPasswordEmailField);

            tap(iosForgotPasswordEmailField);

            emailField.sendKeys(email);

        } else {

            emailField = waitUtils.waitForClickable(androidForgotPasswordEmailField);

            emailField.click();
            emailField.clear();
            emailField.sendKeys(email);
        }

        System.out.println("Entered forgot password email : " + email);
    }

    public void clickForgotPasswordSendCodeButton() {
        click(androidForgotPasswordSendCodeButton, iosForgotPasswordSendCodeButton);
    }

    public void clickContinueButton() {
        click(androidForgotPasswordContinueButton, iosForgotPasswordContinueButton);
    }

    public void clickForgotPasswordCancelButton() {
        click(androidForgotPasswordCancelButton, iosForgotPasswordCancelButton);
    }

    public boolean isSkipForNowButtonPresent() {

        try {
            return driver.findElements(iosSkipForNowButton).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    // ================================
    // BIOMETRIC SCREEN - VALIDATIONS
    // ================================

    public boolean isEnableBiometricsHeadingDisplayed() {
        return isDisplayed(androidEnableBiometricsHeading, iosEnableBiometricsHeading);
    }

    public boolean isEnableBiometricsButtonDisplayed() {
        return isDisplayed(androidEnableBiometricsButton, iosEnableBiometricsButton);
    }

    public boolean isSkipForNowButtonDisplayed() {
        return isDisplayed(androidSkipForNowButton, iosSkipForNowButton);
    }

    public boolean isBiometricNotEnabledHeadingDisplayed() {
        return isDisplayed(androidBiometricNotEnabledHeading, iosBiometricNotEnabledHeading);
    }

    // ================================
    // BIOMETRIC SCREEN - ACTIONS
    // ================================

    public void clickEnableBiometricsButton() {
        click(androidEnableBiometricsButton, iosEnableBiometricsButton);
    }

    public void clickSkipForNowButton() {
        click(androidSkipForNowButton, iosSkipForNowButton);
    }

     public void clickRemindMeLaterButton() {
        click(androidRemindMeLaterButton, iosRemindMeLaterButton);
    }

    public void clickBiometricCloseButton() {
        click(androidBiometricCloseButton, iosBiometricCloseButton);
    }

    // ================================
    // DASHBOARD - VALIDATIONS
    // ================================

    public boolean isHomeTabDisplayed() {
        return isDisplayed(androidHomeTab, iosHomeTab);
    }

    public boolean isBuyNowTabDisplayed() {
        return isDisplayed(androidBuyNowTab, iosBuyNowTab);
    }

    public boolean isServicesTabDisplayed() {
        return isDisplayed(androidServicesTab, iosServicesTab);
    }

    public boolean isClaimsTabDisplayed() {
        return isDisplayed(androidClaimsTab, iosClaimsTab);
    }

    public boolean isSOSTabDisplayed() {
        return isDisplayed(androidSOSTab, iosSOSTab);
    }

     public boolean isSignInDisplayed() {
        return (isDisplayed(androidEmailField, iosEmailField) && isDisplayed(androidPasswordField, iosPasswordField)) ;
    }

    // ================================
    // WAIT HELPERS
    // ================================

    // public void waitForSignInScreenToLoad() {
    // staticWait(6);
    // }

    // public void waitForRegisterScreenToLoad() {
    // staticWait(2);
    // }

    // public void waitForForgotPasswordScreenToLoad() {
    // staticWait(2);
    // }

    // public void waitForBiometricScreenToLoad() {
    // staticWait(6);
    // }

    // public void waitForDashboardToLoad() {
    // staticWait(4);
    // }

    // public void waitForOTPField() {
    // staticWait(2);
    // }

    // public void waitForRegistration() {
    // staticWait(6);
    // }
}
