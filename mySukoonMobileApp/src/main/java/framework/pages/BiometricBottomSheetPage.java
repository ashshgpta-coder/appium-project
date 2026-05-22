package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class BiometricBottomSheetPage extends BasePage {

    // ================================
    // LOCATORS - BIOMETRIC NOT ENABLED BOTTOM SHEET
    // ================================

    // TODO: Update with actual Accessibility IDs from Figma/Appium Inspector
    private final By biometricNotEnabledHeadingAndroid = AppiumBy.accessibilityId("TODO_BIOMETRIC_NOT_ENABLED_HEADING_ANDROID");
    private final By biometricNotEnabledHeadingIos = AppiumBy.accessibilityId("TODO_BIOMETRIC_NOT_ENABLED_HEADING_IOS");

    private final By biometricIconAndroid = AppiumBy.accessibilityId("TODO_BIOMETRIC_ICON_ANDROID");
    private final By biometricIconIos = AppiumBy.accessibilityId("TODO_BIOMETRIC_ICON_IOS");

    private final By biometricNotEnabledBodyTextAndroid = AppiumBy.accessibilityId("TODO_BIOMETRIC_NOT_ENABLED_BODY_TEXT_ANDROID");
    private final By biometricNotEnabledBodyTextIos = AppiumBy.accessibilityId("TODO_BIOMETRIC_NOT_ENABLED_BODY_TEXT_IOS");

    private final By enableBiometricsButtonAndroid = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRICS_BUTTON_ANDROID");
    private final By enableBiometricsButtonIos = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRICS_BUTTON_IOS");

    private final By bottomSheetCloseButtonAndroid = AppiumBy.accessibilityId("TODO_BOTTOM_SHEET_CLOSE_BUTTON_ANDROID");
    private final By bottomSheetCloseButtonIos = AppiumBy.accessibilityId("TODO_BOTTOM_SHEET_CLOSE_BUTTON_IOS");

    // ================================
    // LOCATORS - CONFIRMATION BOTTOM SHEET
    // ================================

    // TODO: Update with actual Accessibility IDs from Figma/Appium Inspector
    private final By confirmationHeadingAndroid = AppiumBy.accessibilityId("TODO_CONFIRMATION_HEADING_ANDROID");
    private final By confirmationHeadingIos = AppiumBy.accessibilityId("TODO_CONFIRMATION_HEADING_IOS");

    private final By confirmationTickIconAndroid = AppiumBy.accessibilityId("TODO_CONFIRMATION_TICK_ICON_ANDROID");
    private final By confirmationTickIconIos = AppiumBy.accessibilityId("TODO_CONFIRMATION_TICK_ICON_IOS");

    private final By confirmationBodyTextAndroid = AppiumBy.accessibilityId("TODO_CONFIRMATION_BODY_TEXT_ANDROID");
    private final By confirmationBodyTextIos = AppiumBy.accessibilityId("TODO_CONFIRMATION_BODY_TEXT_IOS");

    private final By continueButtonAndroid = AppiumBy.accessibilityId("TODO_CONTINUE_BUTTON_ANDROID");
    private final By continueButtonIos = AppiumBy.accessibilityId("TODO_CONTINUE_BUTTON_IOS");

    // ================================
    // LOCATORS - DASHBOARD & WELCOME BACK SCREEN
    // ================================

    // TODO: Update with actual Accessibility IDs from Figma/Appium Inspector
    private final By dashboardScreenAndroid = AppiumBy.accessibilityId("TODO_DASHBOARD_SCREEN_ANDROID");
    private final By dashboardScreenIos = AppiumBy.accessibilityId("TODO_DASHBOARD_SCREEN_IOS");

    private final By welcomeBackScreenAndroid = AppiumBy.accessibilityId("TODO_WELCOME_BACK_SCREEN_ANDROID");
    private final By welcomeBackScreenIos = AppiumBy.accessibilityId("TODO_WELCOME_BACK_SCREEN_IOS");

    // ================================
    // LOCATORS - BIOMETRIC SETUP PROMPT
    // ================================

    // TODO: Update with actual Accessibility IDs from Figma/Appium Inspector
    // Note: Biometric prompts are OS-level and may not be accessible via Appium on iOS
    private final By biometricSetupPromptAndroid = AppiumBy.accessibilityId("TODO_BIOMETRIC_SETUP_PROMPT_ANDROID");
    private final By biometricSetupPromptIos = AppiumBy.accessibilityId("TODO_BIOMETRIC_SETUP_PROMPT_IOS");

    // ================================
    // CONSTRUCTOR
    // ================================

    public BiometricBottomSheetPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // WAIT METHODS
    // ================================

    public void waitForBiometricNotEnabledBottomSheetToLoad() {
        waitUtils.waitForVisibility(
            getLocatorForPlatform(
                biometricNotEnabledHeadingAndroid,
                biometricNotEnabledHeadingIos
            )
        );
    }

    public void waitForConfirmationBottomSheetToLoad() {
        waitUtils.waitForVisibility(
            getLocatorForPlatform(
                confirmationHeadingAndroid,
                confirmationHeadingIos
            )
        );
    }

    public void waitForDashboardToLoad() {
        waitUtils.waitForVisibility(
            getLocatorForPlatform(
                dashboardScreenAndroid,
                dashboardScreenIos
            )
        );
    }

    // ================================
    // BIOMETRIC NOT ENABLED BOTTOM SHEET - DISPLAY VALIDATIONS
    // ================================

    public boolean isBiometricNotEnabledHeadingDisplayed() {
        return isDisplayed(
            biometricNotEnabledHeadingAndroid,
            biometricNotEnabledHeadingIos
        );
    }

    public String getBiometricNotEnabledHeadingText() {
        return getText(
            biometricNotEnabledHeadingAndroid,
            biometricNotEnabledHeadingIos
        );
    }

    public boolean isBiometricIconDisplayed() {
        return isDisplayed(
            biometricIconAndroid,
            biometricIconIos
        );
    }

    public boolean isBiometricNotEnabledBodyTextDisplayed() {
        return isDisplayed(
            biometricNotEnabledBodyTextAndroid,
            biometricNotEnabledBodyTextIos
        );
    }

    public String getBiometricNotEnabledBodyText() {
        return getText(
            biometricNotEnabledBodyTextAndroid,
            biometricNotEnabledBodyTextIos
        );
    }

    public boolean isEnableBiometricsButtonDisplayed() {
        return isDisplayed(
            enableBiometricsButtonAndroid,
            enableBiometricsButtonIos
        );
    }

    public String getEnableBiometricsButtonText() {
        return getText(
            enableBiometricsButtonAndroid,
            enableBiometricsButtonIos
        );
    }

    public boolean isBottomSheetCloseButtonDisplayed() {
        return isDisplayed(
            bottomSheetCloseButtonAndroid,
            bottomSheetCloseButtonIos
        );
    }

    public boolean areAllBiometricNotEnabledComponentsDisplayed() {
        return isBiometricNotEnabledHeadingDisplayed()
            && isBiometricIconDisplayed()
            && isBiometricNotEnabledBodyTextDisplayed()
            && isEnableBiometricsButtonDisplayed();
    }

    // ================================
    // CONFIRMATION BOTTOM SHEET - DISPLAY VALIDATIONS
    // ================================

    public boolean isConfirmationHeadingDisplayed() {
        return isDisplayed(
            confirmationHeadingAndroid,
            confirmationHeadingIos
        );
    }

    public String getConfirmationHeadingText() {
        return getText(
            confirmationHeadingAndroid,
            confirmationHeadingIos
        );
    }

    public boolean isConfirmationTickIconDisplayed() {
        return isDisplayed(
            confirmationTickIconAndroid,
            confirmationTickIconIos
        );
    }

    public boolean isConfirmationBodyTextDisplayed() {
        return isDisplayed(
            confirmationBodyTextAndroid,
            confirmationBodyTextIos
        );
    }

    public String getConfirmationBodyText() {
        return getText(
            confirmationBodyTextAndroid,
            confirmationBodyTextIos
        );
    }

    public boolean isContinueButtonDisplayed() {
        return isDisplayed(
            continueButtonAndroid,
            continueButtonIos
        );
    }

    public String getContinueButtonText() {
        return getText(
            continueButtonAndroid,
            continueButtonIos
        );
    }

    public boolean areAllConfirmationComponentsDisplayed() {
        return isConfirmationHeadingDisplayed()
            && isConfirmationTickIconDisplayed()
            && isConfirmationBodyTextDisplayed()
            && isContinueButtonDisplayed();
    }

    // ================================
    // NAVIGATION & ACTION METHODS
    // ================================

    public void clickEnableBiometricsButton() {
        click(
            enableBiometricsButtonAndroid,
            enableBiometricsButtonIos
        );
    }

    public void clickContinueButton() {
        click(
            continueButtonAndroid,
            continueButtonIos
        );
    }

    public void clickBottomSheetCloseButton() {
        click(
            bottomSheetCloseButtonAndroid,
            bottomSheetCloseButtonIos
        );
    }

    public void dismissBottomSheetByTappingOutside() {
        // TODO: Implement tap outside bottom sheet logic
        // This requires tapping on coordinates outside the bottom sheet area
        // Implementation depends on screen dimensions and bottom sheet size
        // For now, using close button as fallback
        clickBottomSheetCloseButton();
    }

    // ================================
    // BIOMETRIC SETUP VALIDATION
    // ================================

    public boolean validateBiometricSetupPromptInitiation() {
        try {
            // Note: Platform restrictions may limit biometric setup prompt validation
            // On iOS, biometric prompts are OS-level and may not be accessible via Appium
            // This is expected behavior and documented in acceptance criteria
            
            By locator = getLocatorForPlatform(
                biometricSetupPromptAndroid,
                biometricSetupPromptIos
            );
            
            // Use staticWait to allow time for biometric prompt to appear
            staticWait(3);
            
            return isDisplayed(
                biometricSetupPromptAndroid,
                biometricSetupPromptIos
            );
        } catch (Exception e) {
            // Biometric prompt may not be accessible via Appium (especially on iOS)
            return false;
        }
    }

    // ================================
    // DASHBOARD & ENTRY POINT VALIDATIONS
    // ================================

    public boolean isDashboardDisplayed() {
        return isDisplayed(
            dashboardScreenAndroid,
            dashboardScreenIos
        );
    }

    public boolean isWelcomeBackScreenDisplayed() {
        return isDisplayed(
            welcomeBackScreenAndroid,
            welcomeBackScreenIos
        );
    }

    public boolean isBiometricNotEnabledBottomSheetDisplayed() {
        return isBiometricNotEnabledHeadingDisplayed();
    }

    public boolean isBiometricNotEnabledBottomSheetNotDisplayed() {
        try {
            return !isBiometricNotEnabledHeadingDisplayed();
        } catch (Exception e) {
            return true;
        }
    }

    // ================================
    // HELPER METHOD - PLATFORM LOCATOR
    // ================================

    private By getLocatorForPlatform(By androidBy, By iosBy) {
        String platform = driver.getCapabilities()
                .getPlatformName()
                .name();
        return platform.equalsIgnoreCase("android") ? androidBy : iosBy;
    }
}
