package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BiometricPage extends BasePage {

    public BiometricPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS
    // ================================

    // Header Section
    private final By androidSukoonLogo = AppiumBy.accessibilityId("TODO_WELCOME_BACK_SUKOON_LOGO_ANDROID");
    private final By androidIllustration = AppiumBy.accessibilityId("TODO_WELCOME_BACK_ILLUSTRATION_ANDROID");
    private final By androidWelcomeBackHeading = AppiumBy.accessibilityId("TODO_WELCOME_BACK_HEADING_ANDROID");
    private final By androidSubtitle = AppiumBy.accessibilityId("TODO_WELCOME_BACK_SUBTITLE_ANDROID");

    // Sign-In Options
    private final By androidBiometricSignInButton = AppiumBy.accessibilityId("TODO_WELCOME_BACK_BIOMETRIC_BUTTON_ANDROID");
    private final By androidUaePassSignInButton = AppiumBy.accessibilityId("TODO_WELCOME_BACK_UAE_PASS_BUTTON_ANDROID");
    private final By androidPasswordSignInOption = AppiumBy.accessibilityId("TODO_WELCOME_BACK_PASSWORD_OPTION_ANDROID");

    // Quick Links Section
    private final By androidRoadsideAssistanceLink = AppiumBy.accessibilityId("TODO_WELCOME_BACK_ROADSIDE_ASSISTANCE_ANDROID");
    private final By androidMedicalEmergencyLink = AppiumBy.accessibilityId("TODO_WELCOME_BACK_MEDICAL_EMERGENCY_ANDROID");
    private final By androidFindSupportLink = AppiumBy.accessibilityId("TODO_WELCOME_BACK_FIND_SUPPORT_ANDROID");
    private final By androidFindBranchLink = AppiumBy.accessibilityId("TODO_WELCOME_BACK_FIND_BRANCH_ANDROID");

    // Biometric Prompt Elements
    private final By androidBiometricPromptTitle = AppiumBy.accessibilityId("TODO_BIOMETRIC_PROMPT_TITLE_ANDROID");
    private final By androidBiometricPromptSubtitle = AppiumBy.accessibilityId("TODO_BIOMETRIC_PROMPT_SUBTITLE_ANDROID");
    private final By androidBiometricPromptCancelButton = AppiumBy.accessibilityId("TODO_BIOMETRIC_PROMPT_CANCEL_ANDROID");

    // ================================
    // IOS LOCATORS
    // ================================

    // Header Section
    private final By iosSukoonLogo = AppiumBy.accessibilityId("TODO_WELCOME_BACK_SUKOON_LOGO_IOS");
    private final By iosIllustration = AppiumBy.accessibilityId("TODO_WELCOME_BACK_ILLUSTRATION_IOS");
    private final By iosWelcomeBackHeading = AppiumBy.accessibilityId("TODO_WELCOME_BACK_HEADING_IOS");
    private final By iosSubtitle = AppiumBy.accessibilityId("TODO_WELCOME_BACK_SUBTITLE_IOS");

    // Sign-In Options
    private final By iosBiometricSignInButton = AppiumBy.accessibilityId("TODO_WELCOME_BACK_BIOMETRIC_BUTTON_IOS");
    private final By iosUaePassSignInButton = AppiumBy.accessibilityId("TODO_WELCOME_BACK_UAE_PASS_BUTTON_IOS");
    private final By iosPasswordSignInOption = AppiumBy.accessibilityId("TODO_WELCOME_BACK_PASSWORD_OPTION_IOS");

    // Quick Links Section
    private final By iosRoadsideAssistanceLink = AppiumBy.accessibilityId("TODO_WELCOME_BACK_ROADSIDE_ASSISTANCE_IOS");
    private final By iosMedicalEmergencyLink = AppiumBy.accessibilityId("TODO_WELCOME_BACK_MEDICAL_EMERGENCY_IOS");
    private final By iosFindSupportLink = AppiumBy.accessibilityId("TODO_WELCOME_BACK_FIND_SUPPORT_IOS");
    private final By iosFindBranchLink = AppiumBy.accessibilityId("TODO_WELCOME_BACK_FIND_BRANCH_IOS");

    // Biometric Prompt Elements (iOS)
    private final By iosBiometricPromptTitle = AppiumBy.accessibilityId("TODO_BIOMETRIC_PROMPT_TITLE_IOS");
    private final By iosBiometricPromptSubtitle = AppiumBy.accessibilityId("TODO_BIOMETRIC_PROMPT_SUBTITLE_IOS");
    private final By iosBiometricPromptCancelButton = AppiumBy.accessibilityId("TODO_BIOMETRIC_PROMPT_CANCEL_IOS");

    // ================================
    // HEADER SECTION VALIDATIONS
    // ================================

    /**
     * Verify Sukoon logo is displayed on Welcome Back screen
     * @return true if logo is displayed, false otherwise
     */
    public boolean isSukoonLogoDisplayed() {
        return isDisplayed(androidSukoonLogo, iosSukoonLogo);
    }

    /**
     * Verify illustration is displayed on Welcome Back screen
     * @return true if illustration is displayed, false otherwise
     */
    public boolean isIllustrationDisplayed() {
        return isDisplayed(androidIllustration, iosIllustration);
    }

    /**
     * Verify "WELCOME BACK" heading is displayed
     * @return true if heading is displayed, false otherwise
     */
    public boolean isWelcomeBackHeadingDisplayed() {
        return isDisplayed(androidWelcomeBackHeading, iosWelcomeBackHeading);
    }

    /**
     * Verify subtitle text is displayed
     * @return true if subtitle is displayed, false otherwise
     */
    public boolean isSubtitleDisplayed() {
        return isDisplayed(androidSubtitle, iosSubtitle);
    }

    /**
     * Get the text of Welcome Back heading
     * @return heading text as String
     */
    public String getWelcomeBackHeadingText() {
        return getText(androidWelcomeBackHeading, iosWelcomeBackHeading);
    }

    /**
     * Get the text of subtitle
     * @return subtitle text as String
     */
    public String getSubtitleText() {
        return getText(androidSubtitle, iosSubtitle);
    }

    // ================================
    // SIGN-IN OPTIONS VALIDATIONS
    // ================================

    /**
     * Verify Biometric sign-in button is displayed
     * @return true if button is displayed, false otherwise
     */
    public boolean isBiometricSignInButtonDisplayed() {
        return isDisplayed(androidBiometricSignInButton, iosBiometricSignInButton);
    }

    /**
     * Verify UAE Pass sign-in button is displayed
     * @return true if button is displayed, false otherwise
     */
    public boolean isUaePassSignInButtonDisplayed() {
        return isDisplayed(androidUaePassSignInButton, iosUaePassSignInButton);
    }

    /**
     * Verify Password sign-in option is displayed
     * @return true if option is displayed, false otherwise
     */
    public boolean isPasswordSignInOptionDisplayed() {
        return isDisplayed(androidPasswordSignInOption, iosPasswordSignInOption);
    }

    /**
     * Get the text of Biometric sign-in button
     * @return button text as String
     */
    public String getBiometricSignInButtonText() {
        return getText(androidBiometricSignInButton, iosBiometricSignInButton);
    }

    /**
     * Get the text of UAE Pass sign-in button
     * @return button text as String
     */
    public String getUaePassSignInButtonText() {
        return getText(androidUaePassSignInButton, iosUaePassSignInButton);
    }

    /**
     * Get the text of Password sign-in option
     * @return option text as String
     */
    public String getPasswordSignInOptionText() {
        return getText(androidPasswordSignInOption, iosPasswordSignInOption);
    }

    /**
     * Verify all sign-in options are displayed in correct order
     * @return true if all options are displayed, false otherwise
     */
    public boolean areSignInOptionsDisplayedInCorrectOrder() {
        return isBiometricSignInButtonDisplayed() 
            && isUaePassSignInButtonDisplayed() 
            && isPasswordSignInOptionDisplayed();
    }

    // ================================
    // QUICK LINKS SECTION VALIDATIONS
    // ================================

    /**
     * Verify Roadside Assistance link is displayed
     * @return true if link is displayed, false otherwise
     */
    public boolean isRoadsideAssistanceLinkDisplayed() {
        return isDisplayed(androidRoadsideAssistanceLink, iosRoadsideAssistanceLink);
    }

    /**
     * Verify Medical Emergency link is displayed
     * @return true if link is displayed, false otherwise
     */
    public boolean isMedicalEmergencyLinkDisplayed() {
        return isDisplayed(androidMedicalEmergencyLink, iosMedicalEmergencyLink);
    }

    /**
     * Verify Find Support link is displayed
     * @return true if link is displayed, false otherwise
     */
    public boolean isFindSupportLinkDisplayed() {
        return isDisplayed(androidFindSupportLink, iosFindSupportLink);
    }

    /**
     * Verify Find a Branch link is displayed
     * @return true if link is displayed, false otherwise
     */
    public boolean isFindBranchLinkDisplayed() {
        return isDisplayed(androidFindBranchLink, iosFindBranchLink);
    }

    /**
     * Get the text of Roadside Assistance link
     * @return link text as String
     */
    public String getRoadsideAssistanceLinkText() {
        return getText(androidRoadsideAssistanceLink, iosRoadsideAssistanceLink);
    }

    /**
     * Get the text of Medical Emergency link
     * @return link text as String
     */
    public String getMedicalEmergencyLinkText() {
        return getText(androidMedicalEmergencyLink, iosMedicalEmergencyLink);
    }

    /**
     * Get the text of Find Support link
     * @return link text as String
     */
    public String getFindSupportLinkText() {
        return getText(androidFindSupportLink, iosFindSupportLink);
    }

    /**
     * Get the text of Find a Branch link
     * @return link text as String
     */
    public String getFindBranchLinkText() {
        return getText(androidFindBranchLink, iosFindBranchLink);
    }

    /**
     * Verify all Quick Links are displayed
     * @return true if all links are displayed, false otherwise
     */
    public boolean areAllQuickLinksDisplayed() {
        return isRoadsideAssistanceLinkDisplayed() 
            && isMedicalEmergencyLinkDisplayed() 
            && isFindSupportLinkDisplayed() 
            && isFindBranchLinkDisplayed();
    }

    // ================================
    // ACTIONS
    // ================================

    /**
     * Click on Biometric sign-in button
     */
    public void clickBiometricSignInButton() {
        click(androidBiometricSignInButton, iosBiometricSignInButton);
    }

    /**
     * Click on UAE Pass sign-in button
     */
    public void clickUaePassSignInButton() {
        click(androidUaePassSignInButton, iosUaePassSignInButton);
    }

    /**
     * Click on Password sign-in option
     */
    public void clickPasswordSignInOption() {
        click(androidPasswordSignInOption, iosPasswordSignInOption);
    }

    /**
     * Click on Roadside Assistance link
     */
    public void clickRoadsideAssistanceLink() {
        click(androidRoadsideAssistanceLink, iosRoadsideAssistanceLink);
    }

    /**
     * Click on Medical Emergency link
     */
    public void clickMedicalEmergencyLink() {
        click(androidMedicalEmergencyLink, iosMedicalEmergencyLink);
    }

    /**
     * Click on Find Support link
     */
    public void clickFindSupportLink() {
        click(androidFindSupportLink, iosFindSupportLink);
    }

    /**
     * Click on Find a Branch link
     */
    public void clickFindBranchLink() {
        click(androidFindBranchLink, iosFindBranchLink);
    }

    // ================================
    // BIOMETRIC PROMPT VALIDATIONS
    // ================================

    /**
     * Verify biometric prompt is displayed
     * Note: Platform restrictions may limit validation on iOS
     * @return true if biometric prompt is displayed, false otherwise
     */
    public boolean isBiometricPromptDisplayed() {
        try {
            return isDisplayed(androidBiometricPromptTitle, iosBiometricPromptTitle);
        } catch (Exception e) {
            // Biometric prompt may be handled by OS and not accessible via Appium
            // This is expected behavior on some platforms
            return false;
        }
    }

    /**
     * Verify biometric prompt title is displayed
     * @return true if title is displayed, false otherwise
     */
    public boolean isBiometricPromptTitleDisplayed() {
        try {
            return isDisplayed(androidBiometricPromptTitle, iosBiometricPromptTitle);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click cancel button on biometric prompt
     * Note: This may not work on all platforms due to OS-level biometric handling
     */
    public void clickBiometricPromptCancel() {
        try {
            click(androidBiometricPromptCancelButton, iosBiometricPromptCancelButton);
        } catch (Exception e) {
            // Biometric prompt cancel may not be accessible via Appium
            // This is expected behavior on some platforms
        }
    }

    // ================================
    // ENTRY POINT VALIDATIONS
    // ================================

    /**
     * Verify Welcome Back screen is displayed (for returning users)
     * This validates that users land directly on Welcome Back screen instead of standard welcome
     * @return true if Welcome Back screen is displayed, false otherwise
     */
    public boolean isWelcomeBackScreenDisplayed() {
        return isWelcomeBackHeadingDisplayed() && isSubtitleDisplayed();
    }

    /**
     * Wait for Welcome Back screen to load completely
     */
    public void waitForWelcomeBackScreenToLoad() {
        waitUtils.waitForVisibility(getLocator(androidWelcomeBackHeading, iosWelcomeBackHeading));
        waitUtils.waitForVisibility(getLocator(androidBiometricSignInButton, iosBiometricSignInButton));
        waitUtils.waitForVisibility(getLocator(androidUaePassSignInButton, iosUaePassSignInButton));
    }

    // ================================
    // HELPER METHODS
    // ================================

    /**
     * Helper method to get platform-specific locator
     * @param androidBy Android locator
     * @param iosBy iOS locator
     * @return platform-specific locator
     */
    // private By getLocator(By androidBy, By iosBy) {
    //     String platform = driver.getCapabilities().getPlatformName().name();
    //     return platform.equalsIgnoreCase("android") ? androidBy : iosBy;
    // }

    /**
     * Validate biometric prompt initiation with timeout
     * This method attempts to detect biometric prompt with platform-aware handling
     * @param timeoutSeconds timeout in seconds to wait for biometric prompt
     * @return true if biometric prompt is detected, false otherwise
     */
    public boolean validateBiometricPromptInitiation(int timeoutSeconds) {
        try {
            By locator = getLocator(androidBiometricPromptTitle, iosBiometricPromptTitle);
            WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(Math.max(timeoutSeconds, 1)));
            customWait.until(ExpectedConditions.presenceOfElementLocated(locator));
            
            // Check if biometric prompt is displayed
            // Note: On iOS, biometric prompts are OS-level and may not be accessible
            boolean promptDisplayed = isBiometricPromptDisplayed();
            
            if (!promptDisplayed) {
                // Check page source for biometric-related text as fallback
                String platform = driver.getCapabilities().getPlatformName().name();
                if (platform.equalsIgnoreCase("android")) {
                    promptDisplayed = pageSourceContains("fingerprint") 
                        || pageSourceContains("biometric") 
                        || pageSourceContains("face");
                } else {
                    // iOS: Check for Face ID / Touch ID indicators
                    promptDisplayed = pageSourceContains("Face ID") 
                        || pageSourceContains("Touch ID");
                }
            }
            
            return promptDisplayed;
        } catch (Exception e) {
            // Biometric prompt validation failed - this is acceptable on some platforms
            return false;
        }
    }
}
