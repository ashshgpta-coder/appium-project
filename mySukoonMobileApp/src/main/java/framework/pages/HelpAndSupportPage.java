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

    private By locator(By androidLocator, By iosLocator) {
        return getLocator(androidLocator, iosLocator);
    }

    // ================================
    // SHARED LOCATORS
    // ================================
  

    private final By androidHealthTab = AppiumBy.accessibilityId("support-tab-health");
    private final By iosHealthTab = AppiumBy.accessibilityId("support-tab-health");

    private final By androidMotorTab = AppiumBy.accessibilityId("support-tab-motor");
    private final By iosMotorTab = AppiumBy.accessibilityId("support-tab-motor");

    private final By androidNotificationsButton = AppiumBy.accessibilityId("support-tab-notifications");
    private final By iosNotificationsButton = AppiumBy.accessibilityId("support-tab-notifications");

    // ================================
    // HEALTH TAB LOCATORS
    // ================================
    private final By androidHealthPreAuthorization = AppiumBy.accessibilityId("Pre-Authorization");
    private final By iosHealthPreAuthorization = AppiumBy.accessibilityId("support-category-0");
    private final By iosHealthPreAuthorizationBottomSheet = AppiumBy.accessibilityId("Pre-Authorization");

    private final By androidHealthClaimReimbursement = AppiumBy.accessibilityId("Claim Reimbursement Inquiries");
    private final By iosHealthClaimReimbursement = AppiumBy.accessibilityId("support-category-1");
    private final By iosHealthClaimReimbursementBottomSheet = AppiumBy.accessibilityId("Claim Reimbursement Inquiries");

    private final By androidHealthComplaint = AppiumBy.accessibilityId("Complaint");
    private final By iosHealthComplaint = AppiumBy.accessibilityId("support-category-2");
    private final By iosHealthComplaintBottomSheet = AppiumBy.accessibilityId("Complaint");

    private final By androidHealthGlobalEmergency = AppiumBy.accessibilityId("Global Emergency Services");
    private final By iosHealthGlobalEmergency = AppiumBy.accessibilityId("support-category-3");
    private final By iosHealthGlobalEmergencyBottomSheet = AppiumBy.accessibilityId("Global Emergency Services");

    private final By androidHealthInternationalDirectBilling = AppiumBy.accessibilityId("International Direct Billing");
    private final By iosHealthInternationalDirectBilling = AppiumBy.accessibilityId("support-category-4");
    private final By iosHealthInternationalDirectBillingBottomSheet = AppiumBy.accessibilityId("International Direct Billing");

    private final By androidHealthEmployeeAssistant = AppiumBy.accessibilityId("Employee Assistant Program (EAP)");
    private final By iosHealthEmployeeAssistant = AppiumBy.accessibilityId("support-category-5");
    private final By iosHealthEmployeeAssistantBottomSheet = AppiumBy.accessibilityId("Employee Assistant Program (EAP)");

    private final By androidHealthTelehealth = AppiumBy.accessibilityId("Telehealth Consultation");
    private final By iosHealthTelehealth = AppiumBy.accessibilityId("support-category-6");
    private final By iosHealthTelehealthBottomSheet = AppiumBy.accessibilityId("Telehealth Consultation");

    private final By androidHealthWebsite = AppiumBy.accessibilityId("Website");
    private final By iosHealthWebsite = AppiumBy.accessibilityId("support-row-website");
    private final By iosHealthWebsiteBottomSheet = AppiumBy.accessibilityId("Corporate Website");


    private final By androidHealthGlossary = AppiumBy.accessibilityId("Glossary");
    private final By iosHealthGlossary = AppiumBy.accessibilityId("support-row-glossary");
    private final By iosHealthGlossaryBottomSheet = AppiumBy.accessibilityId("FAQS");

    private final By androidHealthFaq = AppiumBy.accessibilityId("FAQ");
    private final By iosHealthFaq = AppiumBy.accessibilityId("support-row-faq");
    private final By iosHealthFaqBottomosheet = AppiumBy.accessibilityId("FAQS");

    // ================================
    // MOTOR TAB LOCATORS
    // ================================
    private final By androidMotorClaimIntimation = AppiumBy.accessibilityId("Claim Intimation & General Inquiries");
    private final By iosMotorClaimIntimation = AppiumBy.accessibilityId("support-category-0");
    private final By iosMotorClaimIntimationBottomosheet = AppiumBy.accessibilityId("Claim Intimation & General Inquiries");

    private final By androidMotorRoadsideAssistance = AppiumBy.accessibilityId("Roadside Assistance (24/7)");
    private final By iosMotorRoadsideAssistance = AppiumBy.accessibilityId("support-category-1");
    private final By iosMotorRoadsideAssistanceBottomosheet = AppiumBy.accessibilityId("Roadside Assistance (24/7)");

    private final By androidMotorComplaint = AppiumBy.accessibilityId("Complaint");
    private final By iosMotorComplaint = AppiumBy.accessibilityId("support-category-2");
    private final By iosMotorComplaintBottomosheet = AppiumBy.accessibilityId("Complaint");

    private final By androidMotorPolicyCancellation = AppiumBy.accessibilityId("Policy Cancellation");
    private final By iosMotorPolicyCancellation = AppiumBy.accessibilityId("support-category-3");
    private final By iosMotorPolicyCancellationBottomosheet = AppiumBy.accessibilityId("Policy Cancellation");

    private final By androidMotorNoClaimLetter = AppiumBy.accessibilityId("No Claim Letter");
    private final By iosMotorNoClaimLetter = AppiumBy.accessibilityId("support-category-4");
    private final By iosMotorNoClaimLetterBottomosheet = AppiumBy.accessibilityId("No Claim Letter");

    private final By androidMotorGarageDetails = AppiumBy.accessibilityId("Garage Details");
    private final By iosMotorGarageDetails = AppiumBy.accessibilityId("support-category-5");
    private final By iosMotorGarageDetailsBottomosheet = AppiumBy.accessibilityId("Garage Details");

    private final By androidMotorWebsite = AppiumBy.accessibilityId("Website");
    private final By iosMotorWebsite = AppiumBy.accessibilityId("support-row-website");
    private final By iosMotorWebsiteBottomosheet = AppiumBy.accessibilityId("Corporate Website");

    private final By androidMotorGlossary = AppiumBy.accessibilityId("Glossary");
    private final By iosMotorGlossary = AppiumBy.accessibilityId("support-row-glossary");
    private final By iosMotorGlossaryBottomosheet = AppiumBy.accessibilityId("Glossary");

    // ================================
    // CONTACT BOTTOM SHEET
    // ================================
    private final By androidSupportContactBottomSheetTitle = AppiumBy.id("support-contact-bottom-sheet-title");
    //private final By iosSupportContactBottomSheetTitle = AppiumBy.accessibilityId("support-contact-bottom-sheet-title");

    private final By androidSupportContactBottomSheetCloseButton = AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");
    private final By iosSupportContactBottomSheetCloseButton = AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");

    // ================================
    // SCREEN VALIDATIONS
    // ================================
   

   

    // public boolean isHealthPreAuthorizationDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthPreAuthorizationBottomSheet));
    // }

    // public boolean isHealthClaimReimbursementDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthClaimReimbursementBottomSheet));
    // }

    // public boolean isHealthComplaintDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthComplaintBottomSheet));
    // }

    // public boolean isHealthGlobalEmergencyDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthGlobalEmergencyBottomSheet));
    // }

    // public boolean isHealthInternationalDirectBillingDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthInternationalDirectBillingBottomSheet));
    // }

    // public boolean isHealthEmployeeAssistantDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthEmployeeAssistantBottomSheet));
    // }

    // public boolean isHealthTelehealthDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthTelehealthBottomSheet));
    // }

    // public boolean isHealthWebsiteDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthWebsiteBottomSheet));
    // }

    // public boolean isHealthGlossaryDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthGlossaryBottomSheet));
    // }

    // public boolean isHealthFaqDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthFaqBottomosheet));
    // }

    // public boolean isMotorClaimIntimationDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorClaimIntimationBottomosheet));
    // }

    // public boolean isMotorRoadsideAssistanceDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorRoadsideAssistanceBottomosheet));
    // }

    // public boolean isMotorComplaintDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorComplaintBottomosheet));
    // }

    // public boolean isMotorPolicyCancellationDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorPolicyCancellationBottomosheet));
    // }

    // public boolean isMotorNoClaimLetterDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorNoClaimLetterBottomosheet));
    // }

    // public boolean isMotorGarageDetailsDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorGarageDetailsBottomosheet));
    // }

    // public boolean isMotorWebsiteDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorWebsiteBottomosheet));
    // }

    // public boolean isMotorGlossaryDisplayed() {
    //     return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorGlossaryBottomosheet));
    // }

    

    public boolean isPreAuthorizationVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthPreAuthorizationBottomSheet));
    }

    public boolean isClaimReimbursementVisible() {
         return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthClaimReimbursementBottomSheet));
    }

    public boolean isComplaintVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthComplaintBottomSheet));
    }

    public boolean isGlobalEmergencyVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthGlobalEmergencyBottomSheet));
    }

    public boolean isInternationalDirectBillingVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthInternationalDirectBillingBottomSheet));
    }

    public boolean isEmployeeAssistantVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthEmployeeAssistantBottomSheet));
    }

    public boolean isTelehealthVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthTelehealthBottomSheet));
    }

    public boolean isCorporateWebsiteVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthWebsiteBottomSheet));
    }

    public boolean isFaqVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosHealthFaqBottomosheet));
    }

    public boolean isClaimIntimationVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorClaimIntimationBottomosheet));
    }

    public boolean isRoadsideAssistanceVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorRoadsideAssistanceBottomosheet));
    }

    public boolean isPolicyCancellationVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorPolicyCancellationBottomosheet));
    }

    public boolean isNoClaimLetterVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorNoClaimLetterBottomosheet));
    }

    public boolean isGarageDetailsVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorGarageDetailsBottomosheet));
    }

    public boolean isGlossaryVisible() {
        return isVisible(locator(androidSupportContactBottomSheetTitle, iosMotorGlossaryBottomosheet));
    }

    public boolean isSupportContactBottomSheetCloseButtonDisplayed() {
        return isVisible(locator(androidSupportContactBottomSheetCloseButton, iosSupportContactBottomSheetCloseButton));
    }

    // ================================
    // TAB ACTIONS
    // ================================
    public void clickHealthTab() {
        isVisibleAndClick(locator(androidHealthTab, iosHealthTab));
        selectedTab = SelectedTab.HEALTH;
    }

    public void clickMotorTab() {
        isVisibleAndClick(locator(androidMotorTab, iosMotorTab));
        selectedTab = SelectedTab.MOTOR;
    }

    // ================================
    // GENERAL ACTIONS
    // ================================
   

    public void clickNotificationsButton() {
        isVisibleAndClick(locator(androidNotificationsButton, iosNotificationsButton));
    }

    // ================================
    // HEALTH ACTIONS
    // ================================
    public void clickHealthPreAuthorization() {
        isVisibleAndClick(locator(androidHealthPreAuthorization, iosHealthPreAuthorization));
    }

    public void clickHealthClaimReimbursement() {
        isVisibleAndClick(locator(androidHealthClaimReimbursement, iosHealthClaimReimbursement));
    }

    public void clickHealthComplaint() {
        isVisibleAndClick(locator(androidHealthComplaint, iosHealthComplaint));
    }

    public void clickHealthGlobalEmergency() {
        isVisibleAndClick(locator(androidHealthGlobalEmergency, iosHealthGlobalEmergency));
    }

    public void clickHealthInternationalDirectBilling() {
        isVisibleAndClick(locator(androidHealthInternationalDirectBilling, iosHealthInternationalDirectBilling));
    }

    public void clickHealthEmployeeAssistant() {
        isVisibleAndClick(locator(androidHealthEmployeeAssistant, iosHealthEmployeeAssistant));
    }

    public void clickHealthTelehealth() {
        isVisibleAndClick(locator(androidHealthTelehealth, iosHealthTelehealth));
    }

    public void clickHealthWebsite() {
        isVisibleAndClick(locator(androidHealthWebsite, iosHealthWebsite));
    }

    public void clickHealthGlossary() {
        isVisibleAndClick(locator(androidHealthGlossary, iosHealthGlossary));
    }

    public void clickHealthFaq() {
        isVisibleAndClick(locator(androidHealthFaq, iosHealthFaq));
    }

    // ================================
    // MOTOR ACTIONS
    // ================================
    public void clickMotorClaimIntimation() {
        isVisibleAndClick(locator(androidMotorClaimIntimation, iosMotorClaimIntimation));
    }

    public void clickMotorRoadsideAssistance() {
        isVisibleAndClick(locator(androidMotorRoadsideAssistance, iosMotorRoadsideAssistance));
    }

    public void clickMotorComplaint() {
        isVisibleAndClick(locator(androidMotorComplaint, iosMotorComplaint));
    }

    public void clickMotorPolicyCancellation() {
        isVisibleAndClick(locator(androidMotorPolicyCancellation, iosMotorPolicyCancellation));
    }

    public void clickMotorNoClaimLetter() {
        isVisibleAndClick(locator(androidMotorNoClaimLetter, iosMotorNoClaimLetter));
    }

    public void clickMotorGarageDetails() {
        isVisibleAndClick(locator(androidMotorGarageDetails, iosMotorGarageDetails));
    }

    public void clickMotorWebsite() {
        isVisibleAndClick(locator(androidMotorWebsite, iosMotorWebsite));
    }

    public void clickMotorGlossary() {
        isVisibleAndClick(locator(androidMotorGlossary, iosMotorGlossary));
    }

    public void clickSupportContactBottomSheetCloseButton() {
        isVisibleAndClick(locator(androidSupportContactBottomSheetCloseButton, iosSupportContactBottomSheetCloseButton));
    }

    public void closeBottomSheet() {
        clickSupportContactBottomSheetCloseButton();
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
            return isVisible(locator(androidMotorGlossary, iosMotorGlossary));
        }

        return isVisible(locator(androidHealthFaq, iosHealthFaq));
    }

    private void scrollDownIOS() {
        scrollDown();
    }
}
