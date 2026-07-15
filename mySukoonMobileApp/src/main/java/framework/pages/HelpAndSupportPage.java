package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class HelpAndSupportPage extends BasePage {

    private static final int MAX_SCROLL_ATTEMPTS = 8;

    private enum SelectedTab {
        HEALTH,
        MOTOR
    }

    private SelectedTab selectedTab = SelectedTab.HEALTH;

    public HelpAndSupportPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // SHARED LOCATORS
    // ================================
    private final By androidSupportHeader = AppiumBy.accessibilityId("support-tab-header");
    private final By iosSupportHeader = AppiumBy.accessibilityId("support-tab-header");

    private final By androidSupportHeaderTitle = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"support-tab-header-title\")");
    private final By iosSupportHeaderTitle = AppiumBy.accessibilityId("support-tab-header-title");

    private final By androidSupportSectionTitle = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"support-section-title\")");
    private final By iosSupportSectionTitle = AppiumBy.accessibilityId("support-section-title");

    private final By androidGeneralCard = AppiumBy.accessibilityId("support-general-card");
    private final By iosGeneralCard = AppiumBy.accessibilityId("support-general-card");

    private final By androidGeneralPhone0 = AppiumBy.accessibilityId("support-general-phone-0");
    private final By iosGeneralPhone0 = AppiumBy.accessibilityId("support-general-phone-0");

    private final By androidGeneralPhone1 = AppiumBy.accessibilityId("support-general-phone-1");
    private final By iosGeneralPhone1 = AppiumBy.accessibilityId("support-general-phone-1");

    private final By androidGeneralEmail = AppiumBy.accessibilityId("support-general-email");
    private final By iosGeneralEmail = AppiumBy.accessibilityId("support-general-email");

    private final By androidHealthTab = AppiumBy.accessibilityId("support-tab-health");
    private final By iosHealthTab = AppiumBy.accessibilityId("support-tab-health");

    private final By androidMotorTab = AppiumBy.accessibilityId("support-tab-motor");
    private final By iosMotorTab = AppiumBy.accessibilityId("support-tab-motor");

    private final By androidHelpFab = AppiumBy.accessibilityId("help-fab");
    private final By iosHelpFab = AppiumBy.accessibilityId("help-fab");

    private final By androidSupportScroll = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"support-tab-scroll\")");
    private final By iosSupportScroll = AppiumBy.accessibilityId("support-tab-scroll");

    private final By androidNotificationsButton = AppiumBy.accessibilityId("support-tab-notifications");
    private final By iosNotificationsButton = AppiumBy.accessibilityId("support-tab-notifications");

    // ================================
    // HEALTH TAB LOCATORS
    // ================================
    private final By androidHealthPreAuthorization = AppiumBy.accessibilityId("Pre-Authorization");
    private final By iosHealthPreAuthorization = AppiumBy.accessibilityId("Pre-Authorization");

    private final By androidHealthClaimReimbursement = AppiumBy.accessibilityId("Claim Reimbursement Inquiries");
    private final By iosHealthClaimReimbursement = AppiumBy.accessibilityId("Claim Reimbursement Inquiries");

    private final By androidHealthComplaint = AppiumBy.accessibilityId("Complaint");
    private final By iosHealthComplaint = AppiumBy.accessibilityId("Complaint");

    private final By androidHealthGlobalEmergency = AppiumBy.accessibilityId("Global Emergency Services");
    private final By iosHealthGlobalEmergency = AppiumBy.accessibilityId("Global Emergency Services");

    private final By androidHealthInternationalDirectBilling = AppiumBy.accessibilityId("International Direct Billing");
    private final By iosHealthInternationalDirectBilling = AppiumBy.accessibilityId("International Direct Billing");

    private final By androidHealthEmployeeAssistant = AppiumBy.accessibilityId("Employee Assistant Program (EAP)");
    private final By iosHealthEmployeeAssistant = AppiumBy.accessibilityId("Employee Assistant Program (EAP)");

    private final By androidHealthTelehealth = AppiumBy.accessibilityId("Telehealth Consultation");
    private final By iosHealthTelehealth = AppiumBy.accessibilityId("Telehealth Consultation");

    private final By androidHealthWebsite = AppiumBy.accessibilityId("Website");
    private final By iosHealthWebsite = AppiumBy.accessibilityId("Website");

    private final By androidHealthGlossary = AppiumBy.accessibilityId("Glossary");
    private final By iosHealthGlossary = AppiumBy.accessibilityId("Glossary");

    private final By androidHealthFaq = AppiumBy.accessibilityId("FAQ");
    private final By iosHealthFaq = AppiumBy.accessibilityId("FAQ");

    // ================================
    // MOTOR TAB LOCATORS
    // ================================
    private final By androidMotorClaimIntimation = AppiumBy.accessibilityId("Claim Intimation & General Inquiries");
    private final By iosMotorClaimIntimation = AppiumBy.accessibilityId("Claim Intimation & General Inquiries");

    private final By androidMotorRoadsideAssistance = AppiumBy.accessibilityId("Roadside Assistance (24/7)");
    private final By iosMotorRoadsideAssistance = AppiumBy.accessibilityId("Roadside Assistance (24/7)");

    private final By androidMotorComplaint = AppiumBy.accessibilityId("Complaint");
    private final By iosMotorComplaint = AppiumBy.accessibilityId("Complaint");

    private final By androidMotorPolicyCancellation = AppiumBy.accessibilityId("Policy Cancellation");
    private final By iosMotorPolicyCancellation = AppiumBy.accessibilityId("Policy Cancellation");

    private final By androidMotorNoClaimLetter = AppiumBy.accessibilityId("No Claim Letter");
    private final By iosMotorNoClaimLetter = AppiumBy.accessibilityId("No Claim Letter");

    private final By androidMotorGarageDetails = AppiumBy.accessibilityId("Garage Details");
    private final By iosMotorGarageDetails = AppiumBy.accessibilityId("Garage Details");

    private final By androidMotorWebsite = AppiumBy.accessibilityId("Website");
    private final By iosMotorWebsite = AppiumBy.accessibilityId("Website");

    private final By androidMotorGlossary = AppiumBy.accessibilityId("Glossary");
    private final By iosMotorGlossary = AppiumBy.accessibilityId("Glossary");

    // ================================
    // SCREEN VALIDATIONS
    // ================================
    public boolean isHelpAndSupportHeaderDisplayed() {
        return isDisplayed(androidSupportHeader, iosSupportHeader)
                && isDisplayed(androidSupportHeaderTitle, iosSupportHeaderTitle);
    }

    public boolean isSupportSectionTitleDisplayed() {
        return isDisplayed(androidSupportSectionTitle, iosSupportSectionTitle);
    }

    public boolean isGeneralCardDisplayed() {
        return isDisplayed(androidGeneralCard, iosGeneralCard);
    }

    public boolean isGeneralPhone0Displayed() {
        return isDisplayed(androidGeneralPhone0, iosGeneralPhone0);
    }

    public boolean isGeneralPhone1Displayed() {
        return isDisplayed(androidGeneralPhone1, iosGeneralPhone1);
    }

    public boolean isGeneralEmailDisplayed() {
        return isDisplayed(androidGeneralEmail, iosGeneralEmail);
    }

    public boolean isHealthTabDisplayed() {
        return isDisplayed(androidHealthTab, iosHealthTab);
    }

    public boolean isMotorTabDisplayed() {
        return isDisplayed(androidMotorTab, iosMotorTab);
    }

    public boolean isHelpFabDisplayed() {
        return isDisplayed(androidHelpFab, iosHelpFab);
    }

    public boolean isNotificationsButtonDisplayed() {
        return isDisplayed(androidNotificationsButton, iosNotificationsButton);
    }

    public boolean isHealthPreAuthorizationDisplayed() {
        return isDisplayed(androidHealthPreAuthorization, iosHealthPreAuthorization);
    }

    public boolean isHealthClaimReimbursementDisplayed() {
        return isDisplayed(androidHealthClaimReimbursement, iosHealthClaimReimbursement);
    }

    public boolean isHealthComplaintDisplayed() {
        return isDisplayed(androidHealthComplaint, iosHealthComplaint);
    }

    public boolean isHealthGlobalEmergencyDisplayed() {
        return isDisplayed(androidHealthGlobalEmergency, iosHealthGlobalEmergency);
    }

    public boolean isHealthInternationalDirectBillingDisplayed() {
        return isDisplayed(androidHealthInternationalDirectBilling, iosHealthInternationalDirectBilling);
    }

    public boolean isHealthEmployeeAssistantDisplayed() {
        return isDisplayed(androidHealthEmployeeAssistant, iosHealthEmployeeAssistant);
    }

    public boolean isHealthTelehealthDisplayed() {
        return isDisplayed(androidHealthTelehealth, iosHealthTelehealth);
    }

    public boolean isHealthWebsiteDisplayed() {
        return isDisplayed(androidHealthWebsite, iosHealthWebsite);
    }

    public boolean isHealthGlossaryDisplayed() {
        return isDisplayed(androidHealthGlossary, iosHealthGlossary);
    }

    public boolean isHealthFaqDisplayed() {
        return isDisplayed(androidHealthFaq, iosHealthFaq);
    }

    public boolean isMotorClaimIntimationDisplayed() {
        return isDisplayed(androidMotorClaimIntimation, iosMotorClaimIntimation);
    }

    public boolean isMotorRoadsideAssistanceDisplayed() {
        return isDisplayed(androidMotorRoadsideAssistance, iosMotorRoadsideAssistance);
    }

    public boolean isMotorComplaintDisplayed() {
        return isDisplayed(androidMotorComplaint, iosMotorComplaint);
    }

    public boolean isMotorPolicyCancellationDisplayed() {
        return isDisplayed(androidMotorPolicyCancellation, iosMotorPolicyCancellation);
    }

    public boolean isMotorNoClaimLetterDisplayed() {
        return isDisplayed(androidMotorNoClaimLetter, iosMotorNoClaimLetter);
    }

    public boolean isMotorGarageDetailsDisplayed() {
        return isDisplayed(androidMotorGarageDetails, iosMotorGarageDetails);
    }

    public boolean isMotorWebsiteDisplayed() {
        return isDisplayed(androidMotorWebsite, iosMotorWebsite);
    }

    public boolean isMotorGlossaryDisplayed() {
        return isDisplayed(androidMotorGlossary, iosMotorGlossary);
    }

    // ================================
    // TAB ACTIONS
    // ================================
    public void clickHealthTab() {
        click(androidHealthTab, iosHealthTab);
        selectedTab = SelectedTab.HEALTH;
    }

    public void clickMotorTab() {
        click(androidMotorTab, iosMotorTab);
        selectedTab = SelectedTab.MOTOR;
    }

    // ================================
    // GENERAL ACTIONS
    // ================================
    public void clickGeneralPhone0() {
        click(androidGeneralPhone0, iosGeneralPhone0);
    }

    public void clickGeneralPhone1() {
        click(androidGeneralPhone1, iosGeneralPhone1);
    }

    public void clickGeneralEmail() {
        click(androidGeneralEmail, iosGeneralEmail);
    }

    public void clickHelpFab() {
        click(androidHelpFab, iosHelpFab);
    }

    public void clickNotificationsButton() {
        click(androidNotificationsButton, iosNotificationsButton);
    }

    // ================================
    // HEALTH ACTIONS
    // ================================
    public void clickHealthPreAuthorization() {
        click(androidHealthPreAuthorization, iosHealthPreAuthorization);
    }

    public void clickHealthClaimReimbursement() {
        click(androidHealthClaimReimbursement, iosHealthClaimReimbursement);
    }

    public void clickHealthComplaint() {
        click(androidHealthComplaint, iosHealthComplaint);
    }

    public void clickHealthGlobalEmergency() {
        click(androidHealthGlobalEmergency, iosHealthGlobalEmergency);
    }

    public void clickHealthInternationalDirectBilling() {
        click(androidHealthInternationalDirectBilling, iosHealthInternationalDirectBilling);
    }

    public void clickHealthEmployeeAssistant() {
        click(androidHealthEmployeeAssistant, iosHealthEmployeeAssistant);
    }

    public void clickHealthTelehealth() {
        click(androidHealthTelehealth, iosHealthTelehealth);
    }

    public void clickHealthWebsite() {
        click(androidHealthWebsite, iosHealthWebsite);
    }

    public void clickHealthGlossary() {
        click(androidHealthGlossary, iosHealthGlossary);
    }

    public void clickHealthFaq() {
        click(androidHealthFaq, iosHealthFaq);
    }

    // ================================
    // MOTOR ACTIONS
    // ================================
    public void clickMotorClaimIntimation() {
        click(androidMotorClaimIntimation, iosMotorClaimIntimation);
    }

    public void clickMotorRoadsideAssistance() {
        click(androidMotorRoadsideAssistance, iosMotorRoadsideAssistance);
    }

    public void clickMotorComplaint() {
        click(androidMotorComplaint, iosMotorComplaint);
    }

    public void clickMotorPolicyCancellation() {
        click(androidMotorPolicyCancellation, iosMotorPolicyCancellation);
    }

    public void clickMotorNoClaimLetter() {
        click(androidMotorNoClaimLetter, iosMotorNoClaimLetter);
    }

    public void clickMotorGarageDetails() {
        click(androidMotorGarageDetails, iosMotorGarageDetails);
    }

    public void clickMotorWebsite() {
        click(androidMotorWebsite, iosMotorWebsite);
    }

    public void clickMotorGlossary() {
        click(androidMotorGlossary, iosMotorGlossary);
    }

    // ================================
    // SCROLL HELPERS
    // ================================
    public void scrollToBottom() {
        for (int i = 0; i < MAX_SCROLL_ATTEMPTS; i++) {
            if (isBottomVisible()) {
                return;
            }

            if (isIOS()) {
                scrollDownIOS();
            } else {
                scrollDown();
            }
        }
    }

    private boolean isBottomVisible() {
        if (selectedTab == SelectedTab.MOTOR) {
            return isMotorGlossaryDisplayed();
        }

        return isHealthFaqDisplayed();
    }

    private void scrollDownIOS() {
        scrollDown();
    }
}
