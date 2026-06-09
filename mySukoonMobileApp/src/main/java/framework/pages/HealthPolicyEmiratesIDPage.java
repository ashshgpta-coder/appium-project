package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HealthPolicyEmiratesIDPage extends BasePage {

    public HealthPolicyEmiratesIDPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // DASHBOARD
    // ================================

    private final By androidDashboardHomeTab = AppiumBy.accessibilityId("Home");
    private final By iosDashboardHomeTab = AppiumBy.accessibilityId("Home, tab, 1 of 5");
    private final By androidAddHealthPolicyButton = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"options-health-insurance\")");
    private final By iosAddPolicyButton = AppiumBy.accessibilityId("options-health-insurance");

    // ================================
    // POLICY SELECTION
    // ================================

    private final By androidEmiratesIdOption = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"emirates-id-option\")");
    private final By iosEmiratesIdOption = AppiumBy.accessibilityId("emirates-id-option");
    private final By iosBackButton = AppiumBy.accessibilityId("link-your-policy-header-left-button");
    private final By androidBackButton = AppiumBy.accessibilityId("Go back"); //new UiSelector().resourceId("link-your-policy-header-left-button")

    // ================================
    // EMIRATES ID FLOW / UPLOAD
    // ================================

    private final By androidEmiratesUpload = AppiumBy.accessibilityId("Scan Emirates ID using OCR");
    private final By androidGalleryUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-gallery");
    private final By androidFileUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-files");
    private final By iosEmiratesUpload = AppiumBy.accessibilityId("Scan Emirates ID using OCR");
    private final By iosGalleryUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-gallery");
    private final By iosFileUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-files");
    private final By iosFileBrowse = AppiumBy.accessibilityId("Browse");
    private final By iosFileChrome = AppiumBy.accessibilityId("Chrome");
    private final By iosFileInjected = AppiumBy.accessibilityId("Injected\\ Files");
    private final By iosFileSelect = AppiumBy.accessibilityId("test");

    // ================================
    // HEALTH CARD NUMBER SCREEN
    // ================================

    private final By androidEmiratesIdField = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"EmiratesIdScreen-step-1-input\")");
    private final By iosEmiratedIdField = AppiumBy.accessibilityId("EmiratesIdScreen-step-1-input");
    private final By androidHealthCardNextButton = AppiumBy.accessibilityId("NEXT");  //new UiSelector().resourceId("EmiratesIdScreen-step-1-cta")
    private final By iosHealthCardNextButton = AppiumBy.accessibilityId("NEXT");
    private final By androidDateOfBirthField = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"EmiratesIdScreen-step-2-input\")");
    private final By iosDateOfBirthField = AppiumBy.accessibilityId("EmiratesIdScreen-step-2-input");
    private final By androidVerifyAndLinkButton = AppiumBy.accessibilityId("Verify & Link Policy"); //new UiSelector().resourceId("EmiratesIdScreen-step-2-cta")
    private final By iosVerifyAndLinkButton = AppiumBy.accessibilityId("EmiratesIdScreen-step-2-cta");

    // ================================
    // VERIFYING / SUCCESS / ERROR
    // ================================

    private final By androidPolicyLinkedScreen = AppiumBy.accessibilityId("POLICY LINKED SUCCESSFULLY");
    private final By iosPolicyLinkedScreen = AppiumBy.accessibilityId("POLICY LINKED SUCCESSFULLY");
    private final By androidViewPolicyButton = AppiumBy.accessibilityId("View Policy Details");
    private final By iosViewPolicyButton = AppiumBy.accessibilityId("View Policy Details");
    private final By androidBackToHomePolicyLinkedButton = AppiumBy.accessibilityId("Back to Home");
    private final By iosBackToHomePolicyLinkedButton = AppiumBy.accessibilityId("Back to Home");
    private final By androidPolicyNotLinkedScreen = AppiumBy.accessibilityId("POLICY NOT LINKED");
    private final By iosPolicyNotLinkedScreen = AppiumBy.accessibilityId("POLICY NOT LINKED");
    private final By androidTryAgainButton = AppiumBy.accessibilityId("TRY Again");
    private final By iosTryAgainButton = AppiumBy.accessibilityId("TRY Again");
    private final By androidBackToHomePolicyNotLinkedButton = AppiumBy.accessibilityId("Back to Home");
    private final By iosBackToHomePolicyNotLinkedButton = AppiumBy.accessibilityId("Back to Home");

    // ================================
    // DASHBOARD
    // ================================

    public boolean isDashboardDisplayed() {
        return isDisplayed(androidDashboardHomeTab, iosDashboardHomeTab);
    }

    public boolean isAddHealthPolicyButtonDisplayed() {
        return isDisplayed(androidAddHealthPolicyButton, iosAddPolicyButton);
    }

    public void clickAddHealthPolicyButton() {
        click(androidAddHealthPolicyButton, iosAddPolicyButton);
    }

    // ================================
    // POLICY SELECTION
    // ================================

    public boolean isEmiratesIdOptionDisplayed() {
        return isDisplayed(androidEmiratesIdOption, iosEmiratesIdOption);
    }

    public void clickEmiratesIdOption() {
        click(androidEmiratesIdOption, iosEmiratesIdOption);
    }

    // ================================
    // EMIRATES ID FLOW / UPLOAD
    // ================================

    public void clickEmiratesUpload() {
        click(androidEmiratesUpload, iosEmiratesUpload);
    }

    public void clickGalleryUpload() {
        click(androidGalleryUpload, iosGalleryUpload);
    }

    public void clickFileUpload() {
        click(androidFileUpload, iosFileUpload);
    }

    public boolean isIosFileBrowseDisplayed() {
        return isDisplayed(iosFileBrowse, iosFileBrowse);
    }

    public void clickIosFileBrowse() {
        click(iosFileBrowse, iosFileBrowse);
    }

    public boolean isIosFileChromeDisplayed() {
        return isDisplayed(iosFileChrome, iosFileChrome);
    }

    public void clickIosFileChrome() {
        click(iosFileChrome, iosFileChrome);
    }

    public boolean isIosFileInjectedDisplayed() {
        return isDisplayed(iosFileInjected, iosFileInjected);
    }

    public void clickIosFileInjected() {
        click(iosFileInjected, iosFileInjected);
    }

    public boolean isIosFileSelectDisplayed() {
        return isDisplayed(iosFileSelect, iosFileSelect);
    }

    public void clickIosFileSelect() {
        click(iosFileSelect, iosFileSelect);
    }

    public void selectIosFileFromInjectedFiles() {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (!platform.equalsIgnoreCase("ios")) {
            return;
        }

        if (isIosFileBrowseDisplayed()) {
            clickIosFileBrowse();
        }

        if (isIosFileChromeDisplayed()) {
            clickIosFileChrome();
        }

        if (isIosFileInjectedDisplayed()) {
            clickIosFileInjected();
        }

        if (isIosFileSelectDisplayed()) {
            clickIosFileSelect();
        }
    }

    public boolean isEmiratedIDDisplayed() {
        return isDisplayed(androidEmiratesIdField, iosEmiratedIdField);
    }

          public void clickBackButton() {
        click(androidBackButton, iosBackButton);
    }

    public void enterEmiratesID(String emiratesID) {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            WebElement healthCardField = driver.findElement(iosEmiratedIdField);
            staticWait(5);
            healthCardField.sendKeys(emiratesID);
        } else {
            WebElement healthCardField = waitUtils.waitForVisibility(androidEmiratesIdField);
            healthCardField.click();
            healthCardField.clear();
            healthCardField.sendKeys(emiratesID);
        }
    }

    public void clickHealthCardNextButton() {
        click(androidHealthCardNextButton, iosHealthCardNextButton);
    }

    public boolean isDateOfBirthFieldDisplayed() {
        return isDisplayed(androidDateOfBirthField, iosDateOfBirthField);
    }

    public void enterDateOfBirth(String dateOfBirth) {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            WebElement dobField = driver.findElement(iosDateOfBirthField);
            staticWait(5);
            dobField.sendKeys(dateOfBirth);
        } else {
            WebElement dobField = waitUtils.waitForVisibility(androidDateOfBirthField);
            dobField.click();
            dobField.clear();
            dobField.sendKeys(dateOfBirth);
        }
    }

    public boolean isVerifyAndLinkDisplayed() {
        return isDisplayed(androidVerifyAndLinkButton, iosVerifyAndLinkButton);
    }

    public void clickVerifyAndLinkButton() {
        click(androidVerifyAndLinkButton, iosVerifyAndLinkButton);
    }

    // ================================
    // VERIFYING / SUCCESS / ERROR
    // ================================

    public boolean isPolicyLinkedScreenDisplayed() {
        return isDisplayed(androidPolicyLinkedScreen, iosPolicyLinkedScreen);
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

    public boolean isTryAgainButtonDisplayed() {
        return isDisplayed(androidTryAgainButton, iosTryAgainButton);
    }

    public boolean isBackToHomePolicyNotLinkedButtonDisplayed() {
        return isDisplayed(androidBackToHomePolicyNotLinkedButton, iosBackToHomePolicyNotLinkedButton);
    }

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

    public void waitForDateOfBirthScreenToLoad() {
        staticWait(2);
    }

    public void waitForVerificationToLoad() {
        staticWait(3);
    }
}
