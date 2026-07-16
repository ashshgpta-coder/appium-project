package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

import java.util.HashMap;
import java.util.Map;

public class ProfilePage extends BasePage {

    private static final int MAX_SCROLL_ATTEMPTS = 6;

    public ProfilePage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // SHARED LAYOUT
    // ================================
    private final By androidScreenContainer = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"policy-profile-screen-container\")");
    private final By iosScreenContainer = AppiumBy.accessibilityId("policy-profile-screen-container");

    private final By androidHeader = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"policy-profile-header\")");
    private final By iosHeader = AppiumBy.accessibilityId("policy-profile-header");

    private final By androidBackButton = AppiumBy.accessibilityId("Go back to the previous screen");
    private final By iosBackButton = AppiumBy.accessibilityId("policy-profile-header-left-button");

    private final By androidTitle = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"policy-profile-header-title\")");
    private final By iosTitle = AppiumBy.accessibilityId("policy-profile-header-title");

    private final By androidScrollView = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"policy-profile-scroll-view\")");
    private final By iosScrollView = AppiumBy.accessibilityId("policy-profile-scroll-view");

    // ================================
    // CONTENT / ACTIONS
    // ================================
    private final By androidAboutSection = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"policy-profile-about-section\")");
    private final By iosAboutSection = AppiumBy.accessibilityId("policy-profile-about-section");

    private final By androidTermsAndConditionsButton = AppiumBy.accessibilityId("Terms & Conditions");
    private final By iosTermsAndConditionsButton = AppiumBy.accessibilityId("policy-profile-terms-and-conditions");

    private final By androidPrivacyPolicyButton = AppiumBy.accessibilityId("Privacy Policy");
    private final By iosPrivacyPolicyButton = AppiumBy.accessibilityId("policy-profile-privacy-policy");

    private final By androidHelpAndSupportSection = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"policy-profile-help-and-support-section\")");
    private final By iosHelpAndSupportSection = AppiumBy.accessibilityId("policy-profile-help-and-support-section");

    private final By androidSupportCentreButton = AppiumBy.accessibilityId("Support Centre");
    private final By iosSupportCentreButton = AppiumBy.accessibilityId("policy-profile-support-centre");

    private final By androidSetupBiometricsToggle = AppiumBy.accessibilityId("Setup Biometrics");
    private final By iosSetupBiometricsToggle = AppiumBy.accessibilityId("setup-biometrics-toggle");

    private final By androidPushNotificationsToggle = AppiumBy.accessibilityId("Push Notifications");
    private final By iosPushNotificationsToggle = AppiumBy.accessibilityId("push-notifications-toggle");

    private final By androidShareFeedbackButton = AppiumBy.accessibilityId("Share your feedback button");
    private final By iosShareFeedbackButton = AppiumBy.accessibilityId("policy-profile-share-feedback-button");

    private final By androidLogoutButton = AppiumBy.accessibilityId("Logout button");
    private final By iosLogoutButton = AppiumBy.accessibilityId("policy-profile-logout-button");



    // NOTOFICATIONS

    private final By androidNotificationSettings = AppiumBy.accessibilityId("Open device settings to enable notifications");
    private final By iosNotificationSettings = AppiumBy.accessibilityId("notifications-off-settings");

    private final By androidNotificationClose = AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");
    private final By iosNotificationClose = AppiumBy.accessibilityId("notifications-off-modal-close-button");

    private final By androidPicSelect = AppiumBy.accessibilityId("Change profile photo");
    private final By iosPicSelect = AppiumBy.accessibilityId("policy-profile-avatar");

    private final By androidPicChoose = AppiumBy.accessibilityId("Choose an option");
    private final By iosPicChoose = AppiumBy.accessibilityId("Profile Picture"); //Profile Picture // Choose an option


    private final By androidPicCancel = AppiumBy.accessibilityId("Cancel");
    private final By iosPicCancel = AppiumBy.accessibilityId("delete-profile-picture-bottom-sheet-close-button"); // delete-profile-picture-bottom-sheet-close-button // policy-profile-photo-picker-sheet-cancel

    private final By androidTCBack = AppiumBy.accessibilityId("Go back to the previous screen");
    private final By iosTCBack = AppiumBy.accessibilityId("policy-terms-screen-header-left-button");

    private final By androidTC = AppiumBy.accessibilityId("Terms & Conditions");
    private final By iosTC= AppiumBy.accessibilityId("policy-terms-screen-header-title");

    private final By androidPrivacy = AppiumBy.accessibilityId("Privacy Policy");
    private final By iosPrivacy = AppiumBy.accessibilityId("policy-terms-screen-header-title");

    private final By androidPrivacyBack = AppiumBy.accessibilityId("Go back to the previous screen");
    private final By iosPrivacyBack= AppiumBy.accessibilityId("policy-terms-screen-header-left-button");

    private final By androidSupport = AppiumBy.accessibilityId("Help & Support");
    private final By iosSupport = AppiumBy.accessibilityId("Help & Support");

    private final By androidSupportBack = AppiumBy.accessibilityId("Home");
    private final By iosSupportBack= AppiumBy.accessibilityId("Home");

    private final By androidBiometricsEnable = AppiumBy.accessibilityId("Enable biometric authentication");
    private final By iosBiometricsEnable = AppiumBy.accessibilityId("biometrics-setup-sheet-main-cta");

    private final By androidBiometricsClose = AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");
    private final By iosBiometricsClose= AppiumBy.accessibilityId("bottom-sheet-modal-close-button");

    private final By androidBiometricsPass = AppiumBy.id("android:id/button1"); // new UiSelector().resourceId("android:id/button1")
    private final By iosBiometricsPass= AppiumBy.accessibilityId("Pass");  

    private final By androidBiometricsSet = AppiumBy.accessibilityId("Continue to app");
    private final By iosBiometricsSet= AppiumBy.accessibilityId("biometrics-setup-sheet-main-cta");  

    private final By androidBiometricsDisable = AppiumBy.accessibilityId("Disable biometrics");
    private final By iosBiometricsDisable= AppiumBy.accessibilityId("biometrics-setup-sheet-main-cta");

    private final By androidBiometricsDisableSuccessfull = AppiumBy.accessibilityId("app.screens.biometrics.disabled.accessibility.mainCTA.label"); // id - // biometrics-setup-sheet-main-cta
    private final By iosBiometricsDisableSuccessfull= AppiumBy.accessibilityId("biometrics-setup-sheet-main-cta");

    private final By androidFeedbackDropdown = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.ViewGroup\").instance(11)");
    private final By iosFeedbackDropdown= AppiumBy.accessibilityId("feedback-type-dropdown-input");   //feedback-type-dropdown-input

    private final By androidFeedbackMessage = AppiumBy.accessibilityId("Message text input");
    private final By iosFeedbackMessage= AppiumBy.accessibilityId("feedback-message-input");

    private final By androidFeedbackSubmit = AppiumBy.accessibilityId("Submit feedback");
    private final By iosFeedbackSubmit= AppiumBy.accessibilityId("feedback-submit-button");

    private final By androidFeedbackGeneral = AppiumBy.accessibilityId("General Feedback");
    private final By iosFeedbackGeneral= AppiumBy.accessibilityId("feedback-type-dropdown-option-feedback");  

    private final By androidFeedbackComplaint = AppiumBy.accessibilityId("Complaint");
    private final By iosFeedbackComplaint= AppiumBy.accessibilityId("feedback-type-dropdown-option-complaint");

    private final By androidFeedbackQuery = AppiumBy.accessibilityId("Query");
    private final By iosFeedbackQuery= AppiumBy.accessibilityId("feedback-type-dropdown-option-query");

    private final By androidFeedbackSuccessSubmitAnother = AppiumBy.accessibilityId("SUBMIT ANOTHER QUERY");
    private final By iosFeedbackSuccessSubmitAnother= AppiumBy.accessibilityId("feedback-success-screen-primary-action");

    private final By androidFeedbackSuccessReturnTo = AppiumBy.accessibilityId("RETURN TO PROFILE DETAILS");
    private final By iosFeedbackSuccessReturnTo= AppiumBy.accessibilityId("[object Object]-secondary-action");


    private final By androidDashboardLogoutButton = AppiumBy.accessibilityId("LOGOUT");
    private final By iosDashboardLogoutButton = AppiumBy.accessibilityId("logout-button");

    

    // ================================
    // IOS-ONLY PROFILE INFO
    // ================================
    private final By iosProfileAvatar = AppiumBy.accessibilityId("policy-profile-avatar");
    private final By iosProfileName = AppiumBy.accessibilityId("policy-profile-name");
    private final By iosDateOfBirth = AppiumBy.accessibilityId("policy-profile-info-date-of-birth");
    private final By iosMobileNumber = AppiumBy.accessibilityId("policy-profile-info-mobile-number");
    private final By iosEmail = AppiumBy.accessibilityId("policy-profile-info-email");

    public boolean isProfileScreenDisplayed() {
        return isDisplayed(androidHeader, iosHeader)
                && isDisplayed(androidTitle, iosTitle)
                && isAboutSectionDisplayed()
                && isHelpAndSupportSectionDisplayed()
                && isLogoutButtonDisplayed();
    }

    public String getProfileTitle() {
        return getText(androidTitle, iosTitle);
    }

    public boolean isProfileTitleDisplayed(String expectedTitle) {
        return getProfileTitle() != null
                && getProfileTitle().trim().equalsIgnoreCase(expectedTitle.trim());
    }

    public boolean isAboutSectionDisplayed() {
        return isDisplayed(androidAboutSection, iosAboutSection);
    }

    public boolean isTermsAndConditionsDisplayed() {
        return isDisplayed(androidTermsAndConditionsButton, iosTermsAndConditionsButton);
    }

    public boolean isPrivacyPolicyDisplayed() {
        return isDisplayed(androidPrivacyPolicyButton, iosPrivacyPolicyButton);
    }

    public boolean isHelpAndSupportSectionDisplayed() {
        return isDisplayed(androidHelpAndSupportSection, iosHelpAndSupportSection);
    }

    public boolean isSupportCentreDisplayed() {
        return isDisplayed(androidSupportCentreButton, iosSupportCentreButton);
    }

    public boolean isSetupBiometricsToggleDisplayed() {
        return isDisplayed(androidSetupBiometricsToggle, iosSetupBiometricsToggle);
    }

    public boolean isPushNotificationsToggleDisplayed() {
        return isDisplayed(androidPushNotificationsToggle, iosPushNotificationsToggle);
    }

    public boolean isShareFeedbackButtonDisplayed() {
        return isDisplayed(androidShareFeedbackButton, iosShareFeedbackButton);
    }

    public boolean isLogoutButtonDisplayed() {
        return isDisplayed(androidLogoutButton, iosLogoutButton);
    }

    public boolean isNotificationSettingsDisplayed() {
        return isDisplayed(androidNotificationSettings, iosNotificationSettings);
    }

    public boolean isNotificationCloseDisplayed() {
        return isDisplayed(androidNotificationClose, iosNotificationClose);
    }

    public boolean isPicChooseDisplayed() {
        return isDisplayed(androidPicChoose, iosPicChoose);
    }

    public boolean isPicCancelDisplayed() {
        return isDisplayed(androidPicCancel, iosPicCancel);
    }

    public boolean isTCBackDisplayed() {
        return isDisplayed(androidTCBack, iosTCBack);
    }

    public boolean isTCDisplayed() {
        return isDisplayed(androidTC, iosTC);
    }

    public boolean isPrivacyDisplayed() {
        return isDisplayed(androidPrivacy, iosPrivacy);
    }

    public boolean isPrivacyBackDisplayed() {
        return isDisplayed(androidPrivacyBack, iosPrivacyBack);
    }

    public boolean isSupportDisplayed() {
        return isDisplayed(androidSupport, iosSupport);
    }

    public boolean isSupportBackDisplayed() {
        return isDisplayed(androidSupportBack, iosSupportBack);
    }

    public boolean isBiometricsEnableDisplayed() {
        return isDisplayed(androidBiometricsEnable, iosBiometricsEnable);
    }

    public boolean isBiometricsCloseDisplayed() {
        return isDisplayed(androidBiometricsClose, iosBiometricsClose);
    }

    public boolean isBiometricsPassDisplayed() {
        return isDisplayed(androidBiometricsPass, iosBiometricsPass);
    }

    public boolean isBiometricsSetDisplayed() {
        return isDisplayed(androidBiometricsSet, iosBiometricsSet);
    }

    public boolean isBiometricsDisableDisplayed() {
        return isDisplayed(androidBiometricsDisable, iosBiometricsDisable);
    }

    public boolean isBiometricsDisableSuccessfulDisplayed() {
        return isDisplayed(androidBiometricsDisableSuccessfull, iosBiometricsDisableSuccessfull);
    }

    public boolean isFeedbackDropdownDisplayed() {
        return isDisplayed(androidFeedbackDropdown, iosFeedbackDropdown);
    }

    public boolean isFeedbackMessageDisplayed() {
        return isDisplayed(androidFeedbackMessage, iosFeedbackMessage);
    }

    public void enterFeedback(String message) {
        type(androidFeedbackMessage, iosFeedbackMessage, message);
        closeKeyboardIfVisible();
    }

    public boolean isFeedbackSubmitDisplayed() {
        return isDisplayed(androidFeedbackSubmit, iosFeedbackSubmit);
    }

    public boolean isFeedbackGeneralDisplayed() {
        return isDisplayed(androidFeedbackGeneral, iosFeedbackGeneral);
    }

    public boolean isFeedbackComplaintDisplayed() {
        return isDisplayed(androidFeedbackComplaint, iosFeedbackComplaint);
    }

    public boolean isFeedbackQueryDisplayed() {
        return isDisplayed(androidFeedbackQuery, iosFeedbackQuery);
    }

    public boolean isFeedbackSuccessSubmitAnotherDisplayed() {
        return isDisplayed(androidFeedbackSuccessSubmitAnother, iosFeedbackSuccessSubmitAnother);
    }

    public boolean isFeedbackSuccessReturnToDisplayed() {
        return isDisplayed(androidFeedbackSuccessReturnTo, iosFeedbackSuccessReturnTo);
    }

    public boolean isProfileAvatarDisplayed() {
        return isIOS() && isElementPresent(iosProfileAvatar);
    }

    public boolean isProfileNameDisplayed() {
        return isIOS() && isElementPresent(iosProfileName);
    }

    public boolean isDateOfBirthDisplayed() {
        return isIOS() && isElementPresent(iosDateOfBirth);
    }

    public boolean isMobileNumberDisplayed() {
        return isIOS() && isElementPresent(iosMobileNumber);
    }

    public boolean isEmailDisplayed() {
        return isIOS() && isElementPresent(iosEmail);
    }

         public boolean isDashboardLogoutButtonDisplayed() {
        return isDisplayed(androidDashboardLogoutButton, iosDashboardLogoutButton);
    }

      public void clickBiometricsDisableSuccessful() {
        click(androidBiometricsDisableSuccessfull, iosBiometricsDisableSuccessfull);
    }

     public void clickDashboardLogoutButton() {
        click(androidDashboardLogoutButton, iosDashboardLogoutButton);
    }

    public void clickBackButton() {
        click(androidBackButton, iosBackButton);
    }

    public void clickTermsAndConditions() {
        click(androidTermsAndConditionsButton, iosTermsAndConditionsButton);
    }

    public void clickPrivacyPolicy() {
        click(androidPrivacyPolicyButton, iosPrivacyPolicyButton);
    }

    public void clickSupportCentre() {
        click(androidSupportCentreButton, iosSupportCentreButton);
    }

    public void clickSetupBiometricsToggle() {
        click(androidSetupBiometricsToggle, iosSetupBiometricsToggle);
    }

    public void clickPushNotificationsToggle() {
        click(androidPushNotificationsToggle, iosPushNotificationsToggle);
    }

    public void clickShareFeedbackButton() {
        click(androidShareFeedbackButton, iosShareFeedbackButton);
    }

    public void clickLogoutButton() {
        click(androidLogoutButton, iosLogoutButton);
    }

    public void clickNotificationSettings() {
        click(androidNotificationSettings, iosNotificationSettings);
    }

    public void clickNotificationClose() {
        click(androidNotificationClose, iosNotificationClose);
    }

    public void clickPicChoose() {
        click(androidPicChoose, iosPicChoose);
    }


    public void clickPicSelect() {
        click(androidPicSelect, iosPicSelect);
    }

    public void clickPicCancel() {
        click(androidPicCancel, iosPicCancel);
    }

    public void clickTCBack() {
        click(androidTCBack, iosTCBack);
    }

    public void clickTC() {
        click(androidTC, iosTC);
    }

    public void clickPrivacy() {
        click(androidPrivacy, iosPrivacy);
    }

    public void clickPrivacyBack() {
        click(androidPrivacyBack, iosPrivacyBack);
    }

    public void clickSupport() {
        click(androidSupport, iosSupport);
    }

    public void clickSupportBack() {
        click(androidSupportBack, iosSupportBack);
    }

    public void clickBiometricsEnable() {
        click(androidBiometricsEnable, iosBiometricsEnable);
    }

    public void clickBiometricsClose() {
        click(androidBiometricsClose, iosBiometricsClose);
    }

    public void clickBiometricsPass() {
        click(androidBiometricsPass, iosBiometricsPass);
    }

    public void clickBiometricsSet() {
        click(androidBiometricsSet, iosBiometricsSet);
    }

    public void clickBiometricsDisable() {
        click(androidBiometricsDisable, iosBiometricsDisable);
    }

    public void clickFeedbackDropdown() {
        click(androidFeedbackDropdown, iosFeedbackDropdown);
    }

    public void clickFeedbackMessage() {
        click(androidFeedbackMessage, iosFeedbackMessage);
    }

    public void clickFeedbackSubmit() {
        click(androidFeedbackSubmit, iosFeedbackSubmit);
    }

    public void clickFeedbackGeneral() {
        click(androidFeedbackGeneral, iosFeedbackGeneral);
    }

    public void clickFeedbackComplaint() {
        click(androidFeedbackComplaint, iosFeedbackComplaint);
    }

    public void clickFeedbackQuery() {
        click(androidFeedbackQuery, iosFeedbackQuery);
    }

    public void clickFeedbackSuccessSubmitAnother() {
        click(androidFeedbackSuccessSubmitAnother, iosFeedbackSuccessSubmitAnother);
    }

    public void clickFeedbackSuccessReturnTo() {
        click(androidFeedbackSuccessReturnTo, iosFeedbackSuccessReturnTo);
    }

        public void scrollToFooterOfDashboard() {
        for (int i = 0; i < MAX_SCROLL_ATTEMPTS; i++) {
            if (isDashboardLogoutButtonDisplayed()) {
                return;
            }

            if (isIOS()) {
                scrollDownIOS();
            } else {
                scrollDown();
            }
        }
    }

    public void scrollToFooter() {
        for (int i = 0; i < MAX_SCROLL_ATTEMPTS; i++) {
            if (isSetupBiometricsToggleDisplayed()) {
                return;
            }

            if (isIOS()) {
                scrollDownIOS();
            } else {
                scrollDown();
            }
        }
    }

    public void scrollToPushNotificationsToggle() {
        for (int i = 0; i < MAX_SCROLL_ATTEMPTS; i++) {
            if (isPushNotificationsToggleDisplayed()) {
                return;
            }

            if (isIOS()) {
                scrollToPushNotificationsToggleIOS();
            } else {
                scrollToText("Push Notifications");
            }
        }
    }

    private void scrollToPushNotificationsToggleIOS() {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("direction", "down");
            params.put("predicateString", "label CONTAINS 'Push Notifications' OR name CONTAINS 'Push Notifications'");
            params.put("element", waitForVisibility(androidScrollView, iosScrollView));

            driver.executeScript("mobile: scroll", params);
        } catch (Exception e) {
            scrollDownIOS();
        }
    }

    public void scrollDownIOS() {
        scrollDown();
    }
}
