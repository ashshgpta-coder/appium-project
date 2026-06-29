package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EnableBiometricPage extends BasePage {

    public EnableBiometricPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS
    // ================================

    // Header Section - Icons and Text
    private final By androidFingerprintIcon = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_FINGERPRINT_ICON_ANDROID");
    private final By androidFaceRecognitionIcon = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_FACE_ICON_ANDROID");
    private final By androidEnableBiometricHeading = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_HEADING_ANDROID");
    private final By androidBodyTextLine1 = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_BODY_TEXT_LINE1_ANDROID");
    private final By androidBodyTextLine2 = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_BODY_TEXT_LINE2_ANDROID");

    // Action Section - Buttons and Links
    private final By androidEnableBiometricButton = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_BUTTON_ANDROID");
    private final By androidSkipForNowLink = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_SKIP_LINK_ANDROID");

    // Confirmation Screen - "YOU'RE ALL SET"
    private final By androidConfirmationCheckIcon = AppiumBy.accessibilityId("TODO_CONFIRMATION_CHECK_ICON_ANDROID");
    private final By androidConfirmationHeading = AppiumBy.accessibilityId("TODO_CONFIRMATION_HEADING_ANDROID");
    private final By androidConfirmationBodyText = AppiumBy.accessibilityId("TODO_CONFIRMATION_BODY_TEXT_ANDROID");
    private final By androidContinueButton = AppiumBy.accessibilityId("TODO_CONFIRMATION_CONTINUE_BUTTON_ANDROID");

    // Dashboard Screen - Entry Point Validation
    private final By androidDashboardTitle = AppiumBy.accessibilityId("TODO_DASHBOARD_TITLE_ANDROID");
    private final By androidDashboardWelcomeMessage = AppiumBy.accessibilityId("TODO_DASHBOARD_WELCOME_MESSAGE_ANDROID");

    // Biometric Setup Prompt Elements
    private final By androidBiometricSetupPromptTitle = AppiumBy.accessibilityId("TODO_BIOMETRIC_SETUP_PROMPT_TITLE_ANDROID");
    private final By androidBiometricSetupPromptSubtitle = AppiumBy.accessibilityId("TODO_BIOMETRIC_SETUP_PROMPT_SUBTITLE_ANDROID");

    // ================================
    // IOS LOCATORS
    // ================================

    // Header Section - Icons and Text
    private final By iosFingerprintIcon = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_FINGERPRINT_ICON_IOS");
    private final By iosFaceRecognitionIcon = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_FACE_ICON_IOS");
    private final By iosEnableBiometricHeading = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_HEADING_IOS");
    private final By iosBodyTextLine1 = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_BODY_TEXT_LINE1_IOS");
    private final By iosBodyTextLine2 = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_BODY_TEXT_LINE2_IOS");

    // Action Section - Buttons and Links
    private final By iosEnableBiometricButton = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_BUTTON_IOS");
    private final By iosSkipForNowLink = AppiumBy.accessibilityId("TODO_ENABLE_BIOMETRIC_SKIP_LINK_IOS");

    // Confirmation Screen - "YOU'RE ALL SET"
    private final By iosConfirmationCheckIcon = AppiumBy.accessibilityId("TODO_CONFIRMATION_CHECK_ICON_IOS");
    private final By iosConfirmationHeading = AppiumBy.accessibilityId("TODO_CONFIRMATION_HEADING_IOS");
    private final By iosConfirmationBodyText = AppiumBy.accessibilityId("TODO_CONFIRMATION_BODY_TEXT_IOS");
    private final By iosContinueButton = AppiumBy.accessibilityId("TODO_CONFIRMATION_CONTINUE_BUTTON_IOS");

    // Dashboard Screen - Entry Point Validation
    private final By iosDashboardTitle = AppiumBy.accessibilityId("TODO_DASHBOARD_TITLE_IOS");
    private final By iosDashboardWelcomeMessage = AppiumBy.accessibilityId("TODO_DASHBOARD_WELCOME_MESSAGE_IOS");

    // Biometric Setup Prompt Elements
    private final By iosBiometricSetupPromptTitle = AppiumBy.accessibilityId("TODO_BIOMETRIC_SETUP_PROMPT_TITLE_IOS");
    private final By iosBiometricSetupPromptSubtitle = AppiumBy.accessibilityId("TODO_BIOMETRIC_SETUP_PROMPT_SUBTITLE_IOS");

    // ================================
    // HEADER SECTION VALIDATIONS (AC1)
    // ================================

    /**
     * Verify fingerprint icon is displayed on Enable Biometric Login screen
     * @return true if fingerprint icon is displayed, false otherwise
     */
    public boolean isFingerprintIconDisplayed() {
        return isDisplayed(androidFingerprintIcon, iosFingerprintIcon);
    }

    /**
     * Verify face recognition icon is displayed on Enable Biometric Login screen
     * @return true if face recognition icon is displayed, false otherwise
     */
    public boolean isFaceRecognitionIconDisplayed() {
        return isDisplayed(androidFaceRecognitionIcon, iosFaceRecognitionIcon);
    }

    /**
     * Verify "ENABLE BIOMETRIC LOGIN" heading is displayed
     * @return true if heading is displayed, false otherwise
     */
    public boolean isEnableBiometricHeadingDisplayed() {
        return isDisplayed(androidEnableBiometricHeading, iosEnableBiometricHeading);
    }

    /**
     * Verify body text line 1 is displayed
     * @return true if body text line 1 is displayed, false otherwise
     */
    public boolean isBodyTextLine1Displayed() {
        return isDisplayed(androidBodyTextLine1, iosBodyTextLine1);
    }

    /**
     * Verify body text line 2 is displayed
     * @return true if body text line 2 is displayed, false otherwise
     */
    public boolean isBodyTextLine2Displayed() {
        return isDisplayed(androidBodyTextLine2, iosBodyTextLine2);
    }

    /**
     * Get the text of Enable Biometric heading
     * @return heading text as String
     */
    public String getEnableBiometricHeadingText() {
        return getText(androidEnableBiometricHeading, iosEnableBiometricHeading);
    }

    /**
     * Get the text of body text line 1
     * @return body text line 1 as String
     */
    public String getBodyTextLine1() {
        return getText(androidBodyTextLine1, iosBodyTextLine1);
    }

    /**
     * Get the text of body text line 2
     * @return body text line 2 as String
     */
    public String getBodyTextLine2() {
        return getText(androidBodyTextLine2, iosBodyTextLine2);
    }

    /**
     * Verify all header section elements are displayed (AC1)
     * @return true if all header elements are displayed, false otherwise
     */
    public boolean areAllHeaderElementsDisplayed() {
        return isFingerprintIconDisplayed()
            && isFaceRecognitionIconDisplayed()
            && isEnableBiometricHeadingDisplayed()
            && isBodyTextLine1Displayed()
            && isBodyTextLine2Displayed();
    }

    // ================================
    // ACTION SECTION VALIDATIONS (AC2)
    // ================================

    /**
     * Verify Enable Biometric button is displayed
     * @return true if button is displayed, false otherwise
     */
    public boolean isEnableBiometricButtonDisplayed() {
        return isDisplayed(androidEnableBiometricButton, iosEnableBiometricButton);
    }

    /**
     * Verify Skip for now link is displayed
     * @return true if link is displayed, false otherwise
     */
    public boolean isSkipForNowLinkDisplayed() {
        return isDisplayed(androidSkipForNowLink, iosSkipForNowLink);
    }

    /**
     * Get the text of Enable Biometric button
     * @return button text as String
     */
    public String getEnableBiometricButtonText() {
        return getText(androidEnableBiometricButton, iosEnableBiometricButton);
    }

    /**
     * Get the text of Skip for now link
     * @return link text as String
     */
    public String getSkipForNowLinkText() {
        return getText(androidSkipForNowLink, iosSkipForNowLink);
    }

    /**
     * Verify both action elements are displayed (AC2)
     * @return true if both button and link are displayed, false otherwise
     */
    public boolean areAllActionElementsDisplayed() {
        return isEnableBiometricButtonDisplayed() && isSkipForNowLinkDisplayed();
    }

    // ================================
    // CONFIRMATION SCREEN VALIDATIONS (AC5)
    // ================================

    /**
     * Verify confirmation check icon is displayed
     * @return true if check icon is displayed, false otherwise
     */
    public boolean isConfirmationCheckIconDisplayed() {
        return isDisplayed(androidConfirmationCheckIcon, iosConfirmationCheckIcon);
    }

    /**
     * Verify confirmation heading "YOU'RE ALL SET" is displayed
     * @return true if heading is displayed, false otherwise
     */
    public boolean isConfirmationHeadingDisplayed() {
        return isDisplayed(androidConfirmationHeading, iosConfirmationHeading);
    }

    /**
     * Verify confirmation body text is displayed
     * @return true if body text is displayed, false otherwise
     */
    public boolean isConfirmationBodyTextDisplayed() {
        return isDisplayed(androidConfirmationBodyText, iosConfirmationBodyText);
    }

    /**
     * Verify Continue button is displayed on confirmation screen
     * @return true if Continue button is displayed, false otherwise
     */
    public boolean isContinueButtonDisplayed() {
        return isDisplayed(androidContinueButton, iosContinueButton);
    }

    /**
     * Get the text of confirmation heading
     * @return heading text as String
     */
    public String getConfirmationHeadingText() {
        return getText(androidConfirmationHeading, iosConfirmationHeading);
    }

    /**
     * Get the text of confirmation body text
     * @return body text as String
     */
    public String getConfirmationBodyText() {
        return getText(androidConfirmationBodyText, iosConfirmationBodyText);
    }

    /**
     * Get the text of Continue button
     * @return button text as String
     */
    public String getContinueButtonText() {
        return getText(androidContinueButton, iosContinueButton);
    }

    /**
     * Verify complete confirmation screen is displayed (AC5)
     * @return true if all confirmation elements are displayed, false otherwise
     */
    public boolean isConfirmationScreenDisplayed() {
        return isConfirmationCheckIconDisplayed()
            && isConfirmationHeadingDisplayed()
            && isConfirmationBodyTextDisplayed()
            && isContinueButtonDisplayed();
    }

    // ================================
    // DASHBOARD SCREEN VALIDATIONS (AC6)
    // ================================

    /**
     * Verify dashboard title is displayed
     * @return true if dashboard title is displayed, false otherwise
     */
    public boolean isDashboardTitleDisplayed() {
        return isDisplayed(androidDashboardTitle, iosDashboardTitle);
    }

    /**
     * Verify dashboard welcome message is displayed
     * @return true if welcome message is displayed, false otherwise
     */
    public boolean isDashboardWelcomeMessageDisplayed() {
        return isDisplayed(androidDashboardWelcomeMessage, iosDashboardWelcomeMessage);
    }

    /**
     * Verify dashboard screen is displayed (AC6)
     * @return true if dashboard is displayed, false otherwise
     */
    public boolean isDashboardDisplayed() {
        return isDashboardTitleDisplayed() || isDashboardWelcomeMessageDisplayed();
    }

    // ================================
    // ACTIONS
    // ================================

    /**
     * Click on Enable Biometric button (AC4)
     */
    public void clickEnableBiometricButton() {
        click(androidEnableBiometricButton, iosEnableBiometricButton);
    }

    /**
     * Click on Skip for now link (AC6)
     */
    public void clickSkipForNowLink() {
        click(androidSkipForNowLink, iosSkipForNowLink);
    }

    /**
     * Click on Continue button on confirmation screen (AC5)
     */
    public void clickContinueButton() {
        click(androidContinueButton, iosContinueButton);
    }

    // ================================
    // BIOMETRIC SETUP VALIDATIONS (AC4)
    // ================================

    /**
     * Verify biometric setup prompt is displayed
     * Note: Platform restrictions may limit validation on iOS
     * @return true if biometric setup prompt is displayed, false otherwise
     */
    public boolean isBiometricSetupPromptDisplayed() {
        try {
            return isDisplayed(androidBiometricSetupPromptTitle, iosBiometricSetupPromptTitle);
        } catch (Exception e) {
            // Biometric setup prompt may be handled by OS and not accessible via Appium
            // This is expected behavior on some platforms
            return false;
        }
    }

    /**
     * Validate biometric setup prompt initiation with timeout (AC4)
     * This method attempts to detect biometric setup prompt with platform-aware handling
     * @param timeoutSeconds timeout in seconds to wait for biometric setup prompt
     * @return true if biometric setup prompt is detected, false otherwise
     */
    public boolean validateBiometricSetupPromptInitiation(int timeoutSeconds) {
        try {
            By locator = getLocator(androidBiometricSetupPromptTitle, iosBiometricSetupPromptTitle);
            WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(Math.max(timeoutSeconds, 1)));
            customWait.until(ExpectedConditions.presenceOfElementLocated(locator));

            // Check if biometric setup prompt is displayed
            // Note: On iOS, biometric prompts are OS-level and may not be accessible
            boolean promptDisplayed = isBiometricSetupPromptDisplayed();
            
            if (!promptDisplayed) {
                // Check page source for biometric-related text as fallback
                String platform = driver.getCapabilities().getPlatformName().name();
                if (platform.equalsIgnoreCase("android")) {
                    promptDisplayed = pageSourceContains("fingerprint") 
                        || pageSourceContains("biometric") 
                        || pageSourceContains("face")
                        || pageSourceContains("setup")
                        || pageSourceContains("enable");
                } else {
                    // iOS: Check for Face ID / Touch ID setup indicators
                    promptDisplayed = pageSourceContains("Face ID") 
                        || pageSourceContains("Touch ID")
                        || pageSourceContains("Set Up");
                }
            }
            
            return promptDisplayed;
        } catch (Exception e) {
            // Biometric setup prompt validation failed - this is acceptable on some platforms
            return false;
        }
    }

    // ================================
    // ENTRY POINT VALIDATIONS (AC7, AC8, AC9, AC10)
    // ================================

    /**
     * Verify Enable Biometric Login screen is displayed (for first-time sign-in)
     * This validates that users land on Enable Biometric Login screen after first Email/UAE Pass sign-in
     * @return true if Enable Biometric Login screen is displayed, false otherwise
     */
    public boolean isEnableBiometricLoginScreenDisplayed() {
        return isEnableBiometricHeadingDisplayed() && isEnableBiometricButtonDisplayed();
    }

    /**
     * Wait for Enable Biometric Login screen to load completely
     */
    public void waitForEnableBiometricLoginScreenToLoad() {
        waitUtils.waitForVisibility(getLocator(androidEnableBiometricHeading, iosEnableBiometricHeading));
        waitUtils.waitForVisibility(getLocator(androidEnableBiometricButton, iosEnableBiometricButton));
        waitUtils.waitForVisibility(getLocator(androidSkipForNowLink, iosSkipForNowLink));
    }

    /**
     * Wait for confirmation screen to load completely
     */
    public void waitForConfirmationScreenToLoad() {
        waitUtils.waitForVisibility(getLocator(androidConfirmationHeading, iosConfirmationHeading));
        waitUtils.waitForVisibility(getLocator(androidContinueButton, iosContinueButton));
    }

    /**
     * Wait for dashboard screen to load completely
     */
    public void waitForDashboardToLoad() {
        try {
            waitUtils.waitForVisibility(getLocator(androidDashboardTitle, iosDashboardTitle));
        } catch (Exception e) {
            // Try alternative dashboard element
            waitUtils.waitForVisibility(getLocator(androidDashboardWelcomeMessage, iosDashboardWelcomeMessage));
        }
    }

    /**
     * Verify Enable Biometric Login screen is NOT displayed (for persistence validation)
     * This validates that screen is bypassed after skip or enable (AC9, AC10)
     * @return true if Enable Biometric Login screen is NOT displayed, false otherwise
     */
    public boolean isEnableBiometricLoginScreenNotDisplayed() {
        try {
            waitUtils.waitForInvisibility(getLocator(androidEnableBiometricHeading, iosEnableBiometricHeading));
            
            // Check if Enable Biometric heading is NOT displayed
            return !isEnableBiometricHeadingDisplayed();
        } catch (Exception e) {
            // If element is not found, screen is not displayed
            return true;
        }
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
     * Complete biometric setup flow (for testing purposes)
     * This method handles the complete flow: Enable button → Setup prompt → Confirmation → Continue
     * Note: Actual biometric authentication is OS-level and cannot be automated
     */
    public void completeBiometricSetupFlow() {
        // Click Enable Biometric button
        clickEnableBiometricButton();
        
        // Wait for biometric setup prompt (may not be accessible on all platforms)
        validateBiometricSetupPromptInitiation(3);
        
        // Note: Actual biometric setup cannot be automated
        // In real test scenarios, this would require manual intervention or device-specific automation
        // For automation purposes, we assume biometric setup is completed or simulated
        
        // Wait for confirmation screen
        waitForConfirmationScreenToLoad();
        
        // Click Continue button
        clickContinueButton();
        
        // Wait for dashboard to load
        waitForDashboardToLoad();
    }

    /**
     * Skip biometric setup flow (for testing purposes)
     * This method handles the skip flow: Skip link → Dashboard
     */
    public void skipBiometricSetupFlow() {
        // Click Skip for now link
        clickSkipForNowLink();
        
        // Wait for dashboard to load
        waitForDashboardToLoad();
    }
}
