package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import framework.utils.PageSourceValueUtils;

import java.util.HashMap;
import java.util.Map;

public class MotorPolicyPage extends BasePage {

    private static final String DASHBOARD_MOTOR_POLICY_NUMBER_NODE_ID =
            "animated-carousel-card-expandable-0";

    public MotorPolicyPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS - LEGAL TERMS MODAL
    // ================================

   // private final By androidTermsModal = AppiumBy.accessibilityId("TODO_TERMS_MODAL");
    private final By androidModalTitle = AppiumBy.accessibilityId("Legal Terms Of Use");
    private final By androidModalBody = AppiumBy.id("legal-terms-content-preview-container");
    private final By androidAgreeButtonModal = AppiumBy.accessibilityId("I agree to the terms and conditions");
    private final By androidReadFullTermsCTA = AppiumBy.accessibilityId("Read full terms and conditions");
    private final By androidCloseButton = AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");

    // ================================
    // IOS LOCATORS - LEGAL TERMS MODAL
    // ================================

    private final By iosModalTitle = AppiumBy.accessibilityId("TERMS AND CONDITIONS AGREEMENT:");
    private final By iosModalBody = AppiumBy.accessibilityId("legal-terms-content-preview-container");
    private final By iosAgreeButtonModal = AppiumBy.accessibilityId("legal-terms-preview-agree-button");
    private final By iosReadFullTermsCTA = AppiumBy.accessibilityId("legal-terms-read-full-button");
    private final By iosCloseButton = AppiumBy.accessibilityId("legal-terms-manager-bottom-sheet-close-button");

    // ================================
    // ANDROID LOCATORS - FULL TERMS SCREEN
    // ================================

   // private final By androidFullTermsScreen = AppiumBy.id("legal-terms-content-section-content-0");
    private final By androidFullTermsBody = AppiumBy.accessibilityId("Legal terms and conditions content");
    private final By androidBackArrow = AppiumBy.accessibilityId("Go back to previous screen");
    private final By androidAgreeButtonFull = AppiumBy.accessibilityId("I agree to the terms and conditions");
    private final By androidFullTermsTitle = AppiumBy.accessibilityId("Legal Terms Of Use");
   // private final By androidFullTermsBody = AppiumBy.accessibilityId("TODO_FULL_TERMS_BODY");

    // ================================
    // IOS LOCATORS - FULL TERMS SCREEN
    // ================================

    private final By iosBackArrow = AppiumBy.accessibilityId("legal-terms-of-use-header-left-button");
    private final By iosAgreeButtonFull = AppiumBy.accessibilityId("legal-terms-of-use-agree-button");
    private final By iosFullTermsTitle = AppiumBy.accessibilityId("legal-terms-of-use-scroll-view");
    private final By iosFullTermsBody = AppiumBy.accessibilityId("legal-terms-content-section-content-0");

    // ================================
    // ANDROID LOCATORS - LOADER & WEBVIEW
    // ================================

    private final By androidLoaderScreen = AppiumBy.accessibilityId("TODO_LOADER");
    private final By androidHyperlinkWebView = AppiumBy.accessibilityId("TODO_WEBVIEW");
    private final By androidTermsDocumentLink = AppiumBy.xpath("//*[contains(@text,'T&C') or contains(@text,'Terms')]");

    // ================================
    // IOS LOCATORS - LOADER & WEBVIEW
    // ================================

    private final By iosLoaderScreen = AppiumBy.accessibilityId("TODO_LOADER");
    private final By iosHyperlinkWebView = AppiumBy.accessibilityId("TODO_WEBVIEW");
    private final By iosTermsDocumentLink = AppiumBy.iOSNsPredicateString("name CONTAINS 'T&C' OR name CONTAINS 'Terms'");

    // ================================
    // ANDROID LOCATORS - LINK MOTOR POLICY SCREEN
    // ================================
                                            
   // private final By androidLicensePreview = AppiumBy.accessibilityId("UAE Vehicle License preview");
    private final By androidLinkPolicyTitle = AppiumBy.accessibilityId("Link Motor Policy");                                                               
    private final By androidTrafficCardField = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"link-motor-policy-traffic-file-number-screen-input\")");
    private final By androidChassisNumberField = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"link-motor-policy-chassis-number-screen-input\")");                                                                  
    private final By androidNextButton = AppiumBy.accessibilityId("NEXT");
    private final By androidBackButton = AppiumBy.accessibilityId("Back");
    private final By androidChassisScreen = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"link-motor-policy-chassis-number-screen-step-card\")");    
    private final By androidVerifyandLinkButton = AppiumBy.accessibilityId("Verify & Link Policy");


    // ================================
    // IOS LOCATORS - LINK MOTOR POLICY SCREEN
    // ================================

    private final By iosLinkPolicyTitle = AppiumBy.accessibilityId("Link Motor Policy");                                                               
    private final By iosTrafficCardField = AppiumBy.id("link-motor-policy-traffic-file-number-screen-input");
    private final By iosChassisNumberField = AppiumBy.id("link-motor-policy-chassis-number-screen-input");                                                                  
    private final By iosNextButton = AppiumBy.accessibilityId("link-motor-policy-traffic-file-number-screen-cta");
    private final By iosBackButton = AppiumBy.accessibilityId("link-motor-policy-traffic-file-number-screen-back-button");
    private final By iosChassisScreen = AppiumBy.id("link-motor-policy-chassis-number-screen-input");    
    private final By iosVerifyandLinkButton = AppiumBy.accessibilityId("link-motor-policy-chassis-number-screen-cta");

    // ================================
    // ANDROID LOCATORS - MOTOR POLICY LINKED SCREEN
    // ================================

    private final By androidPolicyLinkedScreen = AppiumBy.accessibilityId("POLICY LINKED SUCCESSFULLY");  //new UiSelector().resourceId("policy-linked-success-screen-title") 
    private final By androidPolicyLinkedText = AppiumBy.accessibilityId("View your coverage, track renewals, and file claims anytime from the app"); //new UiSelector().resourceId("policy-linked-success-screen-description")                                                      
    private final By androidViewpolicyButton = AppiumBy.accessibilityId("View Policy Details"); //new UiSelector().resourceId("policy-linked-success-screen-view-policy-details")
    private final By androidBacktoHomePolicyLinkedButton = AppiumBy.accessibilityId("Back to Home"); //new UiSelector().resourceId("policy-linked-success-screen-back-to-home")

    //---------- MOTOR POLICY NOT LINKED SCREEN--------//

    
    private final By androidPolicyNotLinkedScreen = AppiumBy.accessibilityId("POLICY NOT LINKED");    //new UiSelector().resourceId("policy-not-linked-error-screen-feedback-title")                                                            
    private final By androidTryAgain = AppiumBy.accessibilityId("TRY Again"); //TRY Again // new UiSelector().resourceId("policy-not-linked-error-screen-try-again")
    private final By androidBacktoHomePolicyNotLinkedButton = AppiumBy.accessibilityId("Back to home");   //new UiSelector().resourceId("policy-not-linked-error-screen-back-to-home")
    private final By androidErrorScreen = AppiumBy.id("policy-not-linked-error-screen-feedback-description");   //new UiSelector().resourceId("policy-not-linked-error-screen-feedback-description"). // We’re sorry! You have no active policies. Please contact your insurance advisor.                                                                
   

    // ================================
    // IOS LOCATORS - MOTOR POLICY LINKED SCREEN
    // ================================

    private final By iosPolicyLinkedScreen = AppiumBy.accessibilityId("POLICY LINKED SUCCESSFULLY");  
    private final By iosPolicyLinkedText = AppiumBy.accessibilityId("View your coverage, track renewals, and file claims anytime from the app");                                                      
    private final By iosViewpolicyButton = AppiumBy.accessibilityId("policy-linked-success-screen-view-policy-details");
    private final By iosBacktoHomePolicyLinkedButton = AppiumBy.accessibilityId("policy-linked-success-screen-back-to-home");

    //---------- MOTOR POLICY NOT LINKED SCREEN--------//
     
    private final By iosPolicyNotLinkedScreen = AppiumBy.accessibilityId("POLICY NOT LINKED");                                                               
    private final By iosTryAgain = AppiumBy.accessibilityId("TRY Again");
    private final By iosBacktoHomePolicyNotLinkedButton = AppiumBy.accessibilityId("Back to home");
    private final By iosErrorScreen = AppiumBy.id("policy-not-linked-error-screen-feedback-description");                                                                  
   


    // ================================
    // ANDROID LOCATORS - DASHBOARD
    // ================================

    private final By androidDashboardHomeTab = AppiumBy.accessibilityId("Home");
    private final By androidAddMotorPolicyButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"options-motor-policy\")");

    private final By androidHealthDashboard = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"health-policies-accordion-tile-0-chevron\")"); //uiau-  new UiSelector().resourceId("health-policies-accordion-tile-0-chevron") //.   new UiSelector().resourceId("health-policies-accordion-tile-0-policy-end") //.  new UiSelector().resourceId("health-policies-accordion-tile-0-details") //. new UiSelector().resourceId("health-policies-accordion-tile-0-content") //.  new UiSelector().resourceId("health-policies-accordion-tile-0")
    private final By androidMotorDashboard = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"motor-policies-accordion-tile-0-chevron\")");                
    private final By androidHealthCardNumberFetch = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row1-item1-value\")"); //id - animated-carousel-card-details-0-row1-item1-value
    private final By androidEmiratesIDFetch = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row2-item1-value\")"); //id- animated-carousel-card-details-0-row2-item1-value

    private final By androidMotorPolicyNumberFetch = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"animated-carousel-card-details-0-row1-item1-value\")");
                                                                    

    // ================================
    // IOS LOCATORS - DASHBOARD
    // ================================

    private final By iosDashboardHomeTab = AppiumBy.accessibilityId("Welcome back");
    private final By iosAddMotorPolicyButton = AppiumBy.accessibilityId("options-motor-policy");
    private final By iosHealthDashboard = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Health insurance\"`][2]"); //xpath - (//XCUIElementTypeStaticText[@name="Health insurance"])[2]
    private final By iosHealthCardNumberFetch = AppiumBy.accessibilityId("animated-carousel-card-details-0-row1-item1-value"); //class-chain -   **/XCUIElementTypeStaticText[`name == "animated-carousel-card-details-0-row1-item1-value"`]
    private final By iosEmiratesIDFetch = AppiumBy.accessibilityId("animated-carousel-card-details-0-row2-item1-value"); //iclass-chain -   **/XCUIElementTypeStaticText[`name == "animated-carousel-card-details-0-row2-item1-value"`]

    private final By iosMotorDashboard = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Motor insurance\"`][2]");// xpath - (//XCUIElementTypeStaticText[@name="Motor insurance"])[2]
    private final By iosMotorPolicyNumberFetch = AppiumBy.accessibilityId("animated-carousel-card-details-0-row1-item1-value");


    // ================================
    // LEGAL TERMS MODAL - VALIDATIONS
    // ================================


    public boolean isModalTitleDisplayed() {
        return isDisplayed(androidModalTitle, iosModalTitle);
    }

    public String getModalTitle() {
        return getText(androidModalTitle, iosModalTitle);
    }

    public boolean isModalBodyDisplayed() {
        return isDisplayed(androidModalBody, iosModalBody);
    }


    public boolean isAgreeButtonModalDisplayed() {
        return isDisplayed(androidAgreeButtonModal, iosAgreeButtonModal);
    }

    public boolean isReadFullTermsCTADisplayed() {
        return isDisplayed(androidReadFullTermsCTA, iosReadFullTermsCTA);
    }

    public boolean isCloseButtonDisplayed() {
        return isDisplayed(androidCloseButton, iosCloseButton);
    }

    // ================================
    // LEGAL TERMS MODAL - ACTIONS
    // ================================

    public void clickAgreeButtonModal() {
        click(androidAgreeButtonModal, iosAgreeButtonModal);
    }

    public void clickReadFullTermsCTA() {
        click(androidReadFullTermsCTA, iosReadFullTermsCTA);
    }

    public void clickCloseButton() {
        click(androidCloseButton, iosCloseButton);
    }

    public boolean isTermsModalDisplayed() {
        return isModalTitleDisplayed()
                && isModalBodyDisplayed()
                && isAgreeButtonModalDisplayed()
                && isCloseButtonDisplayed();
    }

    // ================================
    // FULL TERMS SCREEN - VALIDATIONS
    // ================================

    public boolean isFullTermsTitleDisplayed() {
        return isDisplayed(androidFullTermsTitle, iosFullTermsTitle);
    }

    public String getFullTermsTitle() {
        return getText(androidFullTermsTitle, iosFullTermsTitle);
    }

    public boolean isFullTermsBodyDisplayed() {
        return isDisplayed(androidFullTermsBody, iosFullTermsBody);
    }

    public boolean isBackArrowDisplayed() {
        return isDisplayed(androidBackArrow, iosBackArrow);
    }

    public boolean isAgreeButtonFullDisplayed() {
        return isDisplayed(androidAgreeButtonFull, iosAgreeButtonFull);
    }

    // ================================
    // FULL TERMS SCREEN - ACTIONS
    // ================================

    public void clickBackArrow() {
        click(androidBackArrow, iosBackArrow);
    }

    public void clickAgreeButtonFull() {
        click(androidAgreeButtonFull, iosAgreeButtonFull);
    }

    public void clickTermsDocumentLink() {
        scrollToText("Terms");
        click(androidTermsDocumentLink, iosTermsDocumentLink);
    }

    // ================================
    // LOADER - VALIDATIONS
    // ================================

    public boolean isLoaderDisplayed() {
        return isDisplayed(androidLoaderScreen, iosLoaderScreen);
    }

    public boolean waitForLoaderToDisappear() {
        return waitForInvisibility(androidLoaderScreen, iosLoaderScreen);
    }

    // ================================
    // WEBVIEW - VALIDATIONS
    // ================================

    public boolean isWebViewDisplayed() {
        return isDisplayed(androidHyperlinkWebView, iosHyperlinkWebView);
    }

    // ================================
    // LINK MOTOR POLICY SCREEN - VALIDATIONS
    // ================================


    public boolean isLinkPolicyTitleDisplayed() {
        return isDisplayed(androidLinkPolicyTitle, iosLinkPolicyTitle);
    }

    public String getLinkPolicyTitle() {
        return getText(androidLinkPolicyTitle, iosLinkPolicyTitle);
    }

    public boolean isTrafficCardFieldDisplayed() {
        return isDisplayed(androidTrafficCardField, iosTrafficCardField);
    }

    public boolean isChassisScreenDisplayed() {
        return isDisplayed(androidChassisScreen, iosChassisScreen);
    }


    public boolean isNextButtonDisplayed() {
        return isDisplayed(androidNextButton, iosNextButton);
    }

    // ================================
    // LINK MOTOR POLICY SCREEN - ACTIONS
    // ================================

    public void enterTrafficCardNumber(String trafficCard) {
        type(androidTrafficCardField, iosTrafficCardField, trafficCard);
    }

     public void enterChasisNumber(String trafficCard) {
        type(androidChassisNumberField, iosChassisNumberField, trafficCard);
    }

        public void clickChassisfield() {
        click(androidChassisNumberField, iosChassisNumberField);
    }
            public void clickLinkPolicy() {
        click(androidLinkPolicyTitle, iosLinkPolicyTitle);
    }

    public void clickNextButton() {
        click(androidNextButton, iosNextButton);
    }

    public void clickBackButton() {
        click(androidBackButton, iosBackButton);
    }

     public void clickVerifyandLinkButton() {
        click(androidVerifyandLinkButton, iosVerifyandLinkButton);
    }

    // Backward-compatible aliases used by merged test flows.
    public boolean isLinkPolicyScreenLoaded() {
        return isLinkPolicyTitleDisplayed();
    }

    public void clickBackPolicyScreen() {
        clickBackButton();
    }

    public boolean isWelcomeButtonDisplayed() {
        return isAddMotorPolicyButtonDisplayed();
    }

    public void clickFullTcAgree() {
        clickAgreeButtonFull();
    }

    public void enterMotorTC(String trafficCard) {
        enterTrafficCardNumber(trafficCard);
    }

    public void clicknextButtonLinkPolicy() {
        clickNextButton();
    }

    public void enterChasis(String chasisNumber) {
        enterChasisNumber(chasisNumber);
    }

    public void clicknextButtonLinkPolicyChasis() {
        clickVerifyandLinkButton();
    }

    public boolean isPolicyLinked() {
        return isPolicyLinkedScreenDisplayed();
    }

    public void scrollToText(String text) {
        super.scrollToText(text);
    }

    public void scrollToBottomIOS() {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("direction", "up");
            params.put("velocity", 1200);
            driver.executeScript("mobile: swipe", params);
        } catch (Exception e) {
            System.out.println("Unable to scroll to bottom on iOS");
        }
    }

    // ================================
    // DASHBOARD - VALIDATIONS
    // ================================

     public boolean isHealthDashboardDisplayed() {
        return isDisplayed(androidHealthDashboard, iosHealthDashboard);
    }

    public boolean isHealthCardNumberFetchDisplayed() {
        return isDisplayed(androidHealthCardNumberFetch, iosHealthCardNumberFetch);
    }

    public boolean isEmiratesIDFetchDisplayed() {
        return isDisplayed(androidEmiratesIDFetch, iosEmiratesIDFetch);
    }

    public boolean isMotorDashboardDisplayed() {
        return isDisplayed(androidMotorDashboard, iosMotorDashboard);
    }

    public boolean isMotorPolicyNumberFetchDisplayed() {
        return isDisplayed(androidMotorPolicyNumberFetch, iosMotorPolicyNumberFetch);
    }

    public String getDashboardMotorPolicyNumberFromPageSource() {
        String motorPolicyNumber = extractDashboardMotorPolicyNumberFromPageSource();

        if (isBlank(motorPolicyNumber)) {
            clickMotorPolicyNumberFetch();
            staticWait(1);
            motorPolicyNumber = extractDashboardMotorPolicyNumberFromPageSource();
        }

        return motorPolicyNumber;
    }

    public void printDashboardMotorPolicyNumber() {
        System.out.println("Motor policy value: " + getDashboardMotorPolicyNumberFromPageSource());
    }

    public boolean isDashboardMotorPolicyNumberMatching(String expectedMotorPolicyNumber) {
        return PageSourceValueUtils.normalizeDigits(getDashboardMotorPolicyNumberFromPageSource())
                .equals(PageSourceValueUtils.normalizeDigits(expectedMotorPolicyNumber));
    }

    private String extractDashboardMotorPolicyNumberFromPageSource() {
        String pageSource = driver.getPageSource();

        String motorPolicyNumber = extractDigitsAfterLabel(pageSource, "Policy Number:");
        if (isBlank(motorPolicyNumber)) {
            motorPolicyNumber = extractDigitsAfterLabel(pageSource, "Policy Number");
        }
        if (isBlank(motorPolicyNumber)) {
            motorPolicyNumber = PageSourceValueUtils.extractNodeValue(
                    pageSource, DASHBOARD_MOTOR_POLICY_NUMBER_NODE_ID);
        }

        return motorPolicyNumber;
    }

    private String extractDigitsAfterLabel(String pageSource, String label) {
        if (isBlank(pageSource) || isBlank(label)) {
            return "";
        }

        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile(
                label + "\\s*:?\\s*([0-9][0-9-]*)").matcher(pageSource);
        if (matcher.find()) {
            return matcher.group(1).trim();
        }

        return "";
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public boolean isDashboardDisplayed() {
        return isDisplayed(androidDashboardHomeTab, iosDashboardHomeTab);
    }

    public boolean isAddMotorPolicyButtonDisplayed() {
        return isDisplayed(androidAddMotorPolicyButton, iosAddMotorPolicyButton);
    }

    // ================================
    // DASHBOARD - ACTIONS
    // ================================

     // ================================
    // DASHBOARD - ACTIONS
    // ================================

    public void clickHealthDashboard() {
        click(androidHealthDashboard, iosHealthDashboard);
    }

    public void clickHealthCardNumberFetch() {
        click(androidHealthCardNumberFetch, iosHealthCardNumberFetch);
    }

    public void clickEmiratesIDFetch() {
        click(androidEmiratesIDFetch, iosEmiratesIDFetch);
    }

    public void clickMotorDashboard() {
        click(androidMotorDashboard, iosMotorDashboard);
    }

    public void clickMotorPolicyNumberFetch() {
        click(androidMotorPolicyNumberFetch, iosMotorPolicyNumberFetch);
    }

    public void clickAddMotorPolicyButton() {
        click(androidAddMotorPolicyButton, iosAddMotorPolicyButton);
    }


    // ================================
    // LINKED POLICY - VALIDATIONS
    // ================================

    public boolean isPolicyNotLinkedDisplayed() {
        return isDisplayed(androidPolicyNotLinkedScreen, iosPolicyNotLinkedScreen);
    }

    public boolean isErrorScreenDisplayed() {
        return isDisplayed(androidErrorScreen, iosErrorScreen);
    }

    public boolean isBackToHomePolicyNotLinkedButtonDisplayed() {
        return isDisplayed(androidBacktoHomePolicyNotLinkedButton, iosBacktoHomePolicyNotLinkedButton);
    }

    public boolean isPolicyLinkedScreenDisplayed() {
        return isDisplayed(androidPolicyLinkedScreen, iosPolicyLinkedScreen);
    }

    public boolean isPolicyLinkedTextDisplayed() {
        return isDisplayed(androidPolicyLinkedText, iosPolicyLinkedText);
    }

    public boolean isViewPolicyButtonDisplayed() {
        return isDisplayed(androidViewpolicyButton, iosViewpolicyButton);
    }

    public boolean isBackToHomePolicyLinkedButtonDisplayed() {
        return isDisplayed(androidBacktoHomePolicyLinkedButton, iosBacktoHomePolicyLinkedButton);
    }

    // ================================
    // LINKED POLICY  - ACTIONS
    // ================================

    public void clickTryAgainButton() {
        click(androidTryAgain, iosTryAgain);
    }

    public void clickBackToHomePolicyNotLinkedButton() {
        click(androidBacktoHomePolicyNotLinkedButton, iosBacktoHomePolicyNotLinkedButton);
    }

    public void clickViewPolicyButton() {
        click(androidViewpolicyButton, iosViewpolicyButton);
    }

    public void clickBackToHomePolicyLinkedButton() {
        click(androidBacktoHomePolicyLinkedButton, iosBacktoHomePolicyLinkedButton);
    }

    // ================================
    // WAIT HELPERS
    // ================================

    public void waitForTermsModalToLoad() {
        staticWait(5);
    }

    public void waitForFullTermsScreenToLoad() {
        staticWait(2);
    }

    public void waitForLinkPolicyScreenToLoad() {
        staticWait(2);
    }

    public void waitForDashboardToLoad() {
        staticWait(3);
    }
}
