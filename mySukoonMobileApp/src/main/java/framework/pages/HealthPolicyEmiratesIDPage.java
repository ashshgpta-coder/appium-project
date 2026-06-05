package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class HealthPolicyEmiratesIDPage extends BasePage {

    public HealthPolicyEmiratesIDPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS - DASHBOARD
    // ================================

    private final By androidAddHealthPolicyButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"options-health-insurance\")");
    private final By androidDashboardHomeTab = AppiumBy.accessibilityId("Home");

    // ================================
    // IOS LOCATORS - DASHBOARD
    // ================================

    private final By iosAddPolicyButton = AppiumBy.accessibilityId("options-health-insurance");
    private final By iosDashboardHomeTab = AppiumBy.accessibilityId("Home, tab, 1 of 5");

    // ================================
    // ANDROID LOCATORS - POLICY SELECTION
    // ================================

    private final By androidLinkHealthPolicyTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"link-your-policy-header-title\")");
    private final By androidLinkYourPolicyHeading = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"link-your-policy-heading\")");
    private final By androidEmiratesIdOption = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"emirates-id-option\")");
    private final By androidHealthCardOption = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"health-card-option\")");
    private final By androidBackButton = AppiumBy.accessibilityId("Go back");

    // ================================
    // IOS LOCATORS - POLICY SELECTION
    // ================================

    private final By iosLinkHealthPolicyTitle = AppiumBy.accessibilityId("Link Health Policy");
    private final By iosLinkYourPolicyHeading = AppiumBy.accessibilityId("LINK YOUR POLICY");
    private final By iosEmiratesIdOption = AppiumBy.accessibilityId("emirates-id-option");
    private final By iosHealthCardOption = AppiumBy.accessibilityId("Health Card Number");
    private final By iosBackButton = AppiumBy.accessibilityId("link-your-policy-header-left-button");

    // ================================
    // ANDROID LOCATORS - EMIRATES ID FLOW
    // ================================

    private final By androidEmiratesIdScreenTitle = AppiumBy.accessibilityId("EMIRATES ID NUMBER");
    private final By androidEmiratesIdInstruction = AppiumBy.accessibilityId("We\u2019ll use this to verify your policy and link it to your account");
    private final By androidEmiratesIdField = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"link-health-policy-emirates-id-screen-input\")");
    private final By androidEmiratesIdNextButton = AppiumBy.accessibilityId("NEXT");
    private final By androidEmiratesUpload = AppiumBy.accessibilityId("Scan Emirates ID using OCR");
    private final By androidGalleryUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-gallery");
    private final By androidFileUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-files");

    // ================================
    // IOS LOCATORS - EMIRATES ID FLOW
    // ================================

    private final By iosEmiratesIdScreenTitle = AppiumBy.accessibilityId("EMIRATES ID NUMBER");
    private final By iosEmiratesIdInstruction = AppiumBy.accessibilityId("We\u2019ll use this to verify your policy and link it to your account");
    private final By iosEmiratesIdField = AppiumBy.accessibilityId("Enter your 15-digit Emirates ID");
    private final By iosEmiratesIdNextButton = AppiumBy.accessibilityId("NEXT");
    private final By iosEmiratesUpload = AppiumBy.accessibilityId("Scan Emirates ID using OCR");
    private final By iosGalleryUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-gallery");
    private final By iosFileUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-files");

    // ================================
    // ANDROID LOCATORS - HEALTH CARD FLOW
    // ================================

    private final By androidHealthCardScreenTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"EmiratesIdScreen-step-1-heading\")");
    private final By androidHealthCardNumberField = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"EmiratesIdScreen-step-1-input\")");
    private final By androidHealthCardNextButton = AppiumBy.accessibilityId("NEXT");
    private final By androidDateOfBirthStepTitle = AppiumBy.accessibilityId("Add Date of Birth");
    private final By androidDateOfBirthField = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"EmiratesIdScreen-step-2-input\")");
    private final By androidVerifyAndLinkButton = AppiumBy.accessibilityId("Verify & Link Policy");
    private final By androidCalendarMonth = AppiumBy.accessibilityId("October 2025");

    // ================================
    // IOS LOCATORS - HEALTH CARD FLOW
    // ================================

    private final By iosHealthCardScreenTitle = AppiumBy.accessibilityId("HEALTH CARD NUMBER");
    private final By iosHealthCardNumberField = AppiumBy.accessibilityId("EmiratesIdScreen-step-1-input");
    private final By iosHealthCardNextButton = AppiumBy.accessibilityId("EmiratesIdScreen-step-1-cta");
    private final By iosDateOfBirthStepTitle = AppiumBy.accessibilityId("Add Date of Birth");
    private final By iosDateOfBirthField = AppiumBy.accessibilityId("EmiratesIdScreen-step-2-input");
    private final By iosVerifyAndLinkButton = AppiumBy.accessibilityId("EmiratesIdScreen-step-2-cta");
    private final By iosCalendarMonth = AppiumBy.accessibilityId("October 2025");

    // ================================
    // ANDROID LOCATORS - VERIFYING / SUCCESS / ERROR
    // ================================

    private final By androidVerifyingDetailsTitle = AppiumBy.accessibilityId("Verifying your details...");
    private final By androidVerifyingDetailsBody = AppiumBy.accessibilityId("This may take a few seconds");
    private final By androidPolicyLinkedScreen = AppiumBy.accessibilityId("POLICY LINKED SUCCESSFULLY");
    private final By androidPolicyLinkedText = AppiumBy.accessibilityId("View your coverage, track renewals, and file claims anytime from the app");
    private final By androidViewPolicyButton = AppiumBy.accessibilityId("View Policy Details");
    private final By androidBackToHomePolicyLinkedButton = AppiumBy.accessibilityId("Back to Home");
    private final By androidPolicyNotLinkedScreen = AppiumBy.accessibilityId("POLICY NOT LINKED");
    private final By androidPolicyNotLinkedText = AppiumBy.accessibilityId("Please enter valid Emirates ID or Health Card Number");
    private final By androidTryAgainButton = AppiumBy.accessibilityId("TRY Again");
    private final By androidBackToHomePolicyNotLinkedButton = AppiumBy.accessibilityId("Back to Home");

    // ================================
    // IOS LOCATORS - VERIFYING / SUCCESS / ERROR
    // ================================

    private final By iosVerifyingDetailsTitle = AppiumBy.accessibilityId("Verifying your details...");
    private final By iosVerifyingDetailsBody = AppiumBy.accessibilityId("This may take a few seconds");
    private final By iosPolicyLinkedScreen = AppiumBy.accessibilityId("POLICY LINKED SUCCESSFULLY");
    private final By iosPolicyLinkedText = AppiumBy.accessibilityId("View your coverage, track renewals, and file claims anytime from the app");
    private final By iosViewPolicyButton = AppiumBy.accessibilityId("View Policy Details");
    private final By iosBackToHomePolicyLinkedButton = AppiumBy.accessibilityId("Back to Home");
    private final By iosPolicyNotLinkedScreen = AppiumBy.accessibilityId("POLICY NOT LINKED");
    private final By iosPolicyNotLinkedText = AppiumBy.accessibilityId("Please enter valid Emirates ID or Health Card Number");
    private final By iosTryAgainButton = AppiumBy.accessibilityId("TRY Again");
    private final By iosBackToHomePolicyNotLinkedButton = AppiumBy.accessibilityId("Back to Home");

    // ================================
    // DASHBOARD - VALIDATIONS
    // ================================

    public boolean isDashboardDisplayed() {
        return isDisplayed(androidDashboardHomeTab, iosDashboardHomeTab);
    }

    public boolean isAddHealthPolicyButtonDisplayed() {
        return isDisplayed(androidAddHealthPolicyButton, iosAddPolicyButton);
    }

    // ================================
    // DASHBOARD - ACTIONS
    // ================================

    public void clickAddHealthPolicyButton() {
        click(androidAddHealthPolicyButton, iosAddPolicyButton);
    }

    // ================================
    // POLICY SELECTION - VALIDATIONS
    // ================================

        public boolean isLinkHealthPolicyTitleDisplayed() {
        return isDisplayed(androidLinkHealthPolicyTitle, iosLinkHealthPolicyTitle);
    }

    public boolean isLinkYourPolicyHeadingDisplayed() {
        return isDisplayed(androidLinkYourPolicyHeading, iosLinkYourPolicyHeading);
    }

    public boolean isEmiratesIdOptionDisplayed() {
        return isDisplayed(androidEmiratesIdOption, iosEmiratesIdOption);
    }

    public boolean isHealthCardOptionDisplayed() {
        return isDisplayed(androidHealthCardOption, iosHealthCardOption);
    }

    // ================================
    // POLICY SELECTION - ACTIONS
    // ================================

    public void clickEmiratesIdOption() {
        click(androidEmiratesIdOption, iosEmiratesIdOption);
    }

    public void clickHealthCardOption() {
        click(androidHealthCardOption, iosHealthCardOption);
    }

    // ================================
    // EMIRATES ID FLOW - VALIDATIONS
    // ================================

    public boolean isEmiratesIdScreenDisplayed() {
        return isDisplayed(androidEmiratesIdScreenTitle, iosEmiratesIdScreenTitle);
    }

    public boolean isEmiratesIdInstructionDisplayed() {
        return isDisplayed(androidEmiratesIdInstruction, iosEmiratesIdInstruction);
    }

    public boolean isEmiratesIdFieldDisplayed() {
        return isDisplayed(androidEmiratesIdField, iosEmiratesIdField);
    }

    public boolean isEmiratesIdNextButtonDisplayed() {
        return isDisplayed(androidEmiratesIdNextButton, iosEmiratesIdNextButton);
    }

    // ================================
    // EMIRATES ID FLOW - ACTIONS
    // ================================

    public void enterEmiratesId(String emiratesId) {
        type(androidEmiratesIdField, iosEmiratesIdField, emiratesId);
    }

    public void clickEmiratesIdNextButton() {
        click(androidEmiratesIdNextButton, iosEmiratesIdNextButton);
    }

    public void clickEmiratesUpload() {
        click(androidEmiratesUpload, iosEmiratesUpload);
    }

    public void clickGalleryUpload() {
        click(iosGalleryUpload, iosGalleryUpload);
    }
     public void clickFileUpload() {
        click(androidFileUpload, iosFileUpload);
    }




    // ================================
    // HEALTH CARD FLOW - VALIDATIONS
    // ================================

    public boolean isHealthCardScreenDisplayed() {
        return isDisplayed(androidHealthCardScreenTitle, iosHealthCardScreenTitle);
    }

    public boolean isHealthCardNumberFieldDisplayed() {
        return isDisplayed(androidHealthCardNumberField, iosHealthCardNumberField);
    }

    public boolean isHealthCardNextButtonDisplayed() {
        return isDisplayed(androidHealthCardNextButton, iosHealthCardNextButton);
    }

    public boolean isDateOfBirthStepDisplayed() {
        return isDisplayed(androidDateOfBirthStepTitle, iosDateOfBirthStepTitle);
    }

    public boolean isDateOfBirthFieldDisplayed() {
        return isDisplayed(androidDateOfBirthField, iosDateOfBirthField);
    }

    public boolean isVerifyAndLinkDisplayed() {
        return isDisplayed(androidVerifyAndLinkButton, iosVerifyAndLinkButton);
    }

    public boolean isCalendarMonthDisplayed() {
        return isDisplayed(androidCalendarMonth, iosCalendarMonth);
    }

    // ================================
    // HEALTH CARD FLOW - ACTIONS
    // ================================

    public void enterHealthCardNumber(String healthCardNumber) {
        type(androidHealthCardNumberField, iosHealthCardNumberField, healthCardNumber);
    }

    public void clickHealthCardNextButton() {
        click(androidHealthCardNextButton, iosHealthCardNextButton);
    }

    public void enterDateOfBirth(String dateOfBirth) {
        type(androidDateOfBirthField, iosDateOfBirthField, dateOfBirth);
    }

    public void clickVerifyAndLinkButton() {
        click(androidVerifyAndLinkButton, iosVerifyAndLinkButton);
    }

    // ================================
    // VERIFYING / SUCCESS / ERROR - VALIDATIONS
    // ================================

    public boolean isVerifyingDetailsDisplayed() {
        return isDisplayed(androidVerifyingDetailsTitle, iosVerifyingDetailsTitle);
    }

    public boolean isVerifyingDetailsBodyDisplayed() {
        return isDisplayed(androidVerifyingDetailsBody, iosVerifyingDetailsBody);
    }

    public boolean isPolicyLinkedScreenDisplayed() {
        return isDisplayed(androidPolicyLinkedScreen, iosPolicyLinkedScreen);
    }

    public boolean isPolicyLinkedTextDisplayed() {
        return isDisplayed(androidPolicyLinkedText, iosPolicyLinkedText);
    }

    public boolean isViewPolicyButtonDisplayed() {
        return isDisplayed(androidViewPolicyButton, iosViewPolicyButton);
    }

    public boolean isBackToHomePolicyLinkedButtonDisplayed() {
        return isDisplayed(androidBackToHomePolicyLinkedButton, iosBackToHomePolicyLinkedButton);
    }

    public boolean isPolicyNotLinkedScreenDisplayed() {
        return isDisplayed(androidPolicyNotLinkedScreen, iosPolicyNotLinkedScreen);
    }

    public boolean isPolicyNotLinkedTextDisplayed() {
        return isDisplayed(androidPolicyNotLinkedText, iosPolicyNotLinkedText);
    }

    public boolean isTryAgainButtonDisplayed() {
        return isDisplayed(androidTryAgainButton, iosTryAgainButton);
    }

    public boolean isBackToHomePolicyNotLinkedButtonDisplayed() {
        return isDisplayed(androidBackToHomePolicyNotLinkedButton, iosBackToHomePolicyNotLinkedButton);
    }

    // ================================
    // VERIFYING / SUCCESS / ERROR - ACTIONS
    // ================================

    public void clickViewPolicyButton() {
        click(androidViewPolicyButton, iosViewPolicyButton);
    }

    public void clickBackToHomePolicyLinkedButton() {
        click(androidBackToHomePolicyLinkedButton, iosBackToHomePolicyLinkedButton);
    }

    public void clickTryAgainButton() {
        click(androidTryAgainButton, iosTryAgainButton);
    }

    public void clickBackToHomePolicyNotLinkedButton() {
        click(androidBackToHomePolicyNotLinkedButton, iosBackToHomePolicyNotLinkedButton);
    }

    // ================================
    // WAIT HELPERS
    // ================================

    public void waitForDashboardToLoad() {
        staticWait(3);
    }

    public void waitForPolicySelectionToLoad() {
        staticWait(2);
    }

    public void waitForEmiratesIdScreenToLoad() {
        staticWait(2);
    }

    public void waitForHealthCardScreenToLoad() {
        staticWait(2);
    }

    public void waitForDateOfBirthScreenToLoad() {
        staticWait(2);
    }

    public void waitForVerificationToLoad() {
        staticWait(3);
    }

    public void waitForPolicyLinkedScreenToLoad() {
        staticWait(2);
    }

    public void waitForPolicyNotLinkedScreenToLoad() {
        staticWait(2);
    }
}
