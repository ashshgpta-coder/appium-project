package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;

import java.util.Collections;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.time.Duration;

public class SSOLoginRegisterForgotPasswordPage extends BasePage {

    public SSOLoginRegisterForgotPasswordPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS - SIGN IN SCREEN
    // ================================

    // Sign In Screen Elements
    private final By androidSignInHeading = AppiumBy.xpath("//android.widget.TextView[@text='Login']");
    private final By androidSukoonLogo = AppiumBy.id("Layer_1");
    private final By androidBackButton = AppiumBy
            .androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(0)");
    private final By androidEmailField = AppiumBy.id("signInName");
    private final By androidPasswordField = AppiumBy.id("password");
    private final By androidPasswordToggler = AppiumBy.id("passwordToggler");
    private final By androidForgotPasswordLink = AppiumBy.id("forgotPassword");
    private final By androidLoginButton = AppiumBy.id("next");

    private final By androidRegisterNowLink = AppiumBy.accessibilityId("Register now");
    private final By androidDontHaveAccountText = AppiumBy
            .xpath("//android.widget.TextView[@text='Don't have an account?']");

    // ================================
    // IOS LOCATORS - SIGN IN SCREEN
    // ================================

    // private final By iosSignInHeading =
    // AppiumBy.xpath("//XCUIElementTypeStaticText[@value='Login']");
    private final By iosSignInHeading = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"Login\"`]");
    private final By iosSukoonLogo = AppiumBy.xpath("//XCUIElementTypeOther[@name='mySukoon Sign In']"); // locator not
                                                                                                         // available
                                                                                                         // for logo
    // private final By iosBackButton =
    // AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"Sukoon
    // Login\"`]/XCUIElementTypeOther[1]/XCUIElementTypeButton");

    // private final By iosBackButton =AppiumBy.accessibilityId("back");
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
    private final By androidRegisterEmailField = AppiumBy.id("email");
    private final By androidSendVerificationCodeButton = AppiumBy.accessibilityId("Send verification code");
    private final By androidVerificationCodeField = AppiumBy.id("VerificationCode");
    private final By androidVerifyCodeButton = AppiumBy.accessibilityId("Verify code");
    private final By androidSendNewCodeButton = AppiumBy.accessibilityId("Send new code");
    private final By androidNewPasswordField = AppiumBy.id("newPassword");
    private final By androidReenterPasswordField = AppiumBy.id("reenterPassword");
    private final By androidCountryDropdown = AppiumBy.androidUIAutomator("new UiSelector().text(\"UAE (+971)\")");
    private final By androidMobileField = AppiumBy.id("mobile");
    private final By androidCreateButton = AppiumBy.accessibilityId("Create");
    private final By androidCancelButton = AppiumBy.accessibilityId("Cancel");
    // private final By androidChangeEmailButton =
    // AppiumBy.xpath("//android.widget.Button[contains(@content-desc, 'Change')]");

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
    // private final By iosChangeEmailButton = AppiumBy.accessibilityId("Change
    // e-mail");

    // Legal Terms Popup
    private final By iosLegalTermsTitle = AppiumBy
            .iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Legal Terms of Use\"`]");
    private final By iosIAgreeButton = AppiumBy.accessibilityId("I agree");

    // ================================
    // ANDROID LOCATORS - FORGOT PASSWORD SCREEN
    // ================================

    private final By androidForgotPasswordHeading = AppiumBy
            .xpath("//android.widget.TextView[@text='Forgot Password']");
    private final By androidForgotPasswordEmailField = AppiumBy.id("signInName");
    private final By androidForgotPasswordSendCodeButton = AppiumBy.id("emailVerificationControl_but_send_code");
    private final By androidForgotPasswordContinueButton = AppiumBy.id("continue");
    private final By androidForgotPasswordCancelButton = AppiumBy.id("cancel");
    private final By androidEmailVerifiedMessage = AppiumBy
            .xpath("//android.widget.TextView[contains(@text, 'Email verified')]");

    // ================================
    // IOS LOCATORS - FORGOT PASSWORD SCREEN
    // ================================

    private final By iosForgotPasswordHeading = AppiumBy.xpath("//XCUIElementTypeStaticText[@value='Forgot Password']");
    private final By iosForgotPasswordEmailField = AppiumBy.xpath("//XCUIElementTypeTextField[@name='Email Address']");
    private final By iosForgotPasswordSendCodeButton = AppiumBy
            .xpath("//XCUIElementTypeButton[contains(@name, 'Send verification code')]");
    private final By iosForgotPasswordContinueButton = AppiumBy.xpath("//XCUIElementTypeButton[@name='Continue']");
    private final By iosForgotPasswordCancelButton = AppiumBy.xpath("//XCUIElementTypeButton[@name='Cancel']");
    private final By iosEmailVerifiedMessage = AppiumBy
            .xpath("//XCUIElementTypeStaticText[contains(@value, 'Email verified')]");

    // ================================
    // ANDROID LOCATORS - BIOMETRIC & DASHBOARD
    // ================================

    private final By androidEnableBiometricsHeading = AppiumBy.accessibilityId("Enable biometric login screen");
    private final By androidEnableBiometricsButton = AppiumBy
            .androidUIAutomator("new UiSelector().text(\"ENABLE BIOMETRICS\")");
    private final By androidSkipForNowButton = AppiumBy.androidUIAutomator("new UiSelector().text(\"Skip for now\")");

    private final By androidBiometricNotEnabledHeading = AppiumBy
            .xpath("//android.widget.TextView[@text='BIOMETRICS NOT ENABLED']");
    private final By androidBiometricCloseButton = AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");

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

    private final By iosBiometricNotEnabledHeading = AppiumBy.accessibilityId("Enable biometric login screen");
    private final By iosBiometricCloseButton = AppiumBy.accessibilityId("bottom-sheet-modal-close-button");

    // Dashboard Bottom Navigation
    private final By iosHomeTab = AppiumBy.accessibilityId("Home, tab, 1 of 5");
    private final By iosBuyNowTab = AppiumBy.accessibilityId("Buy Now, tab, 2 of 5");
    private final By iosServicesTab = AppiumBy.accessibilityId("Services, tab, 3 of 5");
    private final By iosClaimsTab = AppiumBy.accessibilityId("Claims, tab, 4 of 5");
    private final By iosSOSTab = AppiumBy.accessibilityId("SOS, tab, 5 of 5");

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
    // return isDisplayed(androidPasswordToggler, androidPasswordToggler); // TODO:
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

        By locator;
        String platform = driver.getCapabilities().getPlatformName().name();
        if (platform.equalsIgnoreCase("ios")) {

            locator = iosEmailField;

        } else {

            locator = androidEmailField;
        }

        driver.findElement(locator).click();
        staticWait(2);

        driver.findElement(locator).sendKeys(email);
        staticWait(2);
    }

    // public void enterEmail(String email) {
    // type(androidEmailField, iosEmailField, email);
    // }

    public void enterPassword(String password) {
        type(androidPasswordField, iosPasswordField, password);
    }

    // public void clickPasswordToggler() {
    // click(androidPasswordToggler, androidPasswordToggler);
    // }

    public void clickForgotPasswordLink() {
        click(androidForgotPasswordLink, iosForgotPasswordLink);
    }

    public void clickLoginButton() {
        click(androidLoginButton, iosLoginButton);
    }

    public void clickRegisterNowLink() {
        click(androidRegisterNowLink, iosRegisterNowLink);
    }

    // ================================
    // REGISTER SCREEN - VALIDATIONS
    // ================================

    // public boolean isRegisterHeadingDisplayed() {
    // return isDisplayed(androidRegisterHeading, iosRegisterHeading);
    // }

    // public boolean isRegisterEmailFieldDisplayed() {
    // return isDisplayed(androidRegisterEmailField, iosRegisterEmailField);
    // }

    // public boolean isSendVerificationCodeButtonDisplayed() {
    // return isDisplayed(androidSendVerificationCodeButton,
    // iosSendVerificationCodeButton);
    // }

    public boolean isVerificationCodeFieldDisplayed() {
        return isDisplayed(androidVerificationCodeField, iosVerificationCodeField);
    }

    // public boolean isVerifyCodeButtonDisplayed() {
    // return isDisplayed(androidVerifyCodeButton, iosVerifyCodeButton);
    // }

    // public boolean isSendNewCodeButtonDisplayed() {
    // return isDisplayed(androidSendNewCodeButton, iosSendNewCodeButton);
    // }

    // public boolean isNewPasswordFieldDisplayed() {
    // return isDisplayed(androidNewPasswordField, iosNewPasswordField);
    // }

    // public boolean isReenterPasswordFieldDisplayed() {
    // return isDisplayed(androidReenterPasswordField, iosReenterPasswordField);
    // }

    // public boolean isCountryDropdownDisplayed() {
    // return isDisplayed(androidCountryDropdown, iosCountryDropdown);
    // }

    // public boolean isMobileFieldDisplayed() {
    // return isDisplayed(androidMobileField, iosMobileField);
    // }

    // public boolean isCreateButtonDisplayed() {
    // return isDisplayed(androidCreateButton, iosCreateButton);
    // }

    // public boolean isCancelButtonDisplayed() {
    // return isDisplayed(androidCancelButton, iosCancelButton);
    // }

    public boolean isLegalTermsTitleDisplayed() {
        return isDisplayed(androidLegalTermsTitle, iosLegalTermsTitle);
    }

    // public boolean isIAgreeButtonDisplayed() {

    // return isDisplayed(androidIAgreeButton, iosIAgreeButton);
    // }

    // public String getLegalTermsTitle() {
    // return getText(androidLegalTermsTitle, iosLegalTermsTitle);
    // }

    // ================================
    // REGISTER SCREEN - ACTIONS
    // ================================

    public void tap(By locator) {

        WebElement element = driver.findElement(locator);

        Point point = element.getLocation();

        Dimension size = element.getSize();

        int centerX = point.getX() + (size.getWidth() / 2);
        int centerY = point.getY() + (size.getHeight() / 2);

        PointerInput finger = new PointerInput(
                PointerInput.Kind.TOUCH,
                "finger");

        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                centerX,
                centerY));

        tap.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        tap.addAction(new Pause(finger,
                Duration.ofMillis(150)));

        tap.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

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

            driver.navigate().back();

            System.out.println("Keyboard dismissed");

            staticWait(3);

        } catch (Exception e) {

            System.out.println("Unable to dismiss keyboard");
        }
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

        } else {

            otpField = driver.findElement(androidVerificationCodeField);
        }

        otpField.click();

        staticWait(2);

        otpField.clear();

        staticWait(1);

        for (char digit : otp.toCharArray()) {

            otpField.sendKeys(String.valueOf(digit));

            staticWait(1);
        }

        staticWait(2);

        String enteredOtp = otpField.getAttribute("value");

        System.out.println("Entered OTP Value : " + enteredOtp);

    }

    public void clickVerifyCodeButton() {
        click(androidVerifyCodeButton, iosVerifyCodeButton);
    }

    public void clickSendNewCodeButton() {
        click(androidSendNewCodeButton, iosSendNewCodeButton);
    }

    public void enterNewPassword(String password) {

        By locator;

        String platform = driver.getCapabilities()
                .getPlatformName()
                .name();

        if (platform.equalsIgnoreCase("ios")) {

            locator = iosNewPasswordField;

        } else {

            locator = androidNewPasswordField;
        }

        driver.findElement(locator).click();

        staticWait(2);

        for (char character : password.toCharArray()) {

            driver.findElement(locator)
                    .sendKeys(String.valueOf(character));

            staticWait(1);
        }

        String enteredPassword = driver.findElement(locator)
                .getAttribute("value");

        System.out.println(
                "Entered New Password : " +
                        enteredPassword);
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

        staticWait(1);

        reenterPasswordField.clear();

        staticWait(1);

        for (char character : password.toCharArray()) {

            reenterPasswordField.sendKeys(String.valueOf(character));

            staticWait(1);
        }

        staticWait(1);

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

        staticWait(1);

        mobileField.clear();

        staticWait(1);

        for (char digit : mobile.toCharArray()) {

            mobileField.sendKeys(String.valueOf(digit));

            staticWait(1);
        }

        staticWait(1);

        String enteredMobile = mobileField.getAttribute("value");

        System.out.println("Entered Mobile Number : " + enteredMobile);
    }

    public void clickCreateButton() {

        click(androidCreateButton, iosCreateButton);
    }

    public void clickCancelButton() {
        click(androidCancelButton, iosCancelButton);
    }

    // ================================
    // FORGOT PASSWORD SCREEN - VALIDATIONS
    // ================================

    public boolean isForgotPasswordHeadingDisplayed() {
        return isDisplayed(androidForgotPasswordHeading, iosForgotPasswordHeading);
    }

    public boolean isEmailVerifiedMessageDisplayed() {
        return isDisplayed(androidEmailVerifiedMessage, iosEmailVerifiedMessage);
    }

    public boolean isContinueButtonDisplayed() {
        return isDisplayed(androidForgotPasswordContinueButton, iosForgotPasswordContinueButton);
    }

    // ================================
    // FORGOT PASSWORD SCREEN - ACTIONS
    // ================================

    public void enterForgotPasswordEmail(String email) {
        type(androidForgotPasswordEmailField, iosForgotPasswordEmailField, email);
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