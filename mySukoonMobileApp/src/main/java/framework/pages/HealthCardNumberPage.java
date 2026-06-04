package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HealthCardNumberPage extends BasePage {

    public HealthCardNumberPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS - LEGAL TERMS MODAL
    // ================================

    private final By androidTermsModal = AppiumBy.accessibilityId("TODO_TERMS_MODAL");
    private final By androidModalTitle = AppiumBy.accessibilityId("TODO_MODAL_TITLE");
    private final By androidModalBody = AppiumBy.accessibilityId("TODO_MODAL_BODY");
    private final By androidAgreeButtonModal = AppiumBy.androidUIAutomator("new UiSelector().text(\"I AGREE\")");
    private final By androidReadFullTermsCTA = AppiumBy
            .androidUIAutomator("new UiSelector().text(\"READ FULL TERMS & CONDITIONS\")");
    private final By androidCloseButton = AppiumBy
            .androidUIAutomator("new UiSelector().className(\"com.horcrux.svg.SvgView\").instance(0)");

    // ================================
    // IOS LOCATORS - LEGAL TERMS MODAL
    // ================================

    private final By iosTermsModal = AppiumBy.accessibilityId("TODO_TERMS_MODAL");
    private final By iosModalTitle = AppiumBy.accessibilityId("TERMS AND CONDITIONS AGREEMENT:");
    private final By iosModalBody = AppiumBy.accessibilityId("TODO_MODAL_BODY");
    private final By iosAgreeButtonModal = AppiumBy.accessibilityId("legal-terms-preview-agree-button");
    private final By iosReadFullTermsCTA = AppiumBy.accessibilityId("legal-terms-read-full-button");
    private final By iosCloseButton = AppiumBy.accessibilityId("legal-terms-manager-bottom-sheet-close-button");

    // ================================
    // ANDROID LOCATORS - FULL TERMS SCREEN
    // ================================

    private final By androidFullTermsScreen = AppiumBy.accessibilityId("legal-terms-of-use-header-title");
    private final By androidBackArrow = AppiumBy.accessibilityId("Go back to previous screen");
    private final By androidAgreeButtonFull = AppiumBy.accessibilityId("androidAgreeButtonFull");
    private final By androidFullTermsTitle = AppiumBy.id("legal-terms-content-title-text");
    private final By androidFullTermsBody = AppiumBy.id("legal-terms-content-section-content-14");

    // ================================
    // IOS LOCATORS - FULL TERMS SCREEN
    // ================================

    private final By iosFullTermsScreen = AppiumBy.accessibilityId("legal-terms-of-use-header-title");
    private final By iosBackArrow = AppiumBy.accessibilityId("legal-terms-of-use-header-left-button");
    private final By iosAgreeButtonFull = AppiumBy.accessibilityId("legal-terms-of-use-agree-button");
    private final By iosFullTermsTitle = AppiumBy.accessibilityId("TODO_FULL_TERMS_TITLE");
    private final By iosFullTermsBody = AppiumBy.accessibilityId("legal-terms-of-use-scroll-view");

    // ================================
    // ANDROID LOCATORS - LOADER & WEBVIEW
    // ================================

    private final By androidLoaderScreen = AppiumBy.accessibilityId("TODO_LOADER");
    private final By androidHyperlinkWebView = AppiumBy.accessibilityId("TODO_WEBVIEW");

    // ================================
    // IOS LOCATORS - LOADER & WEBVIEW
    // ================================

    private final By iosLoaderScreen = AppiumBy.accessibilityId("TODO_LOADER");
    private final By iosHyperlinkWebView = AppiumBy.accessibilityId("TODO_WEBVIEW");

    // ================================
    // ANDROID LOCATORS - LINK YOUR POLICY SCREEN
    // ================================

    private final By androidLinkPolicyScreen = AppiumBy.accessibilityId("TODO_LINK_POLICY_SCREEN");
    private final By androidLinkPolicyTitle = AppiumBy.accessibilityId("TODO_LINK_POLICY_TITLE");
    private final By androidLinkPolicySubtitle = AppiumBy.accessibilityId("TODO_LINK_POLICY_SUBTITLE");
    private final By androidEmiratesIdOption = AppiumBy.accessibilityId("TODO_EMIRATES_ID_OPTION");
    private final By androidHealthCardNumberOption = AppiumBy.accessibilityId("TODO_HEALTH_CARD_NUMBER_OPTION");

    // ================================
    // IOS LOCATORS - LINK YOUR POLICY SCREEN
    // ================================

    private final By iosLinkPolicyScreen = AppiumBy.accessibilityId("link-your-policy-header");
    private final By iosLinkPolicyTitle = AppiumBy.accessibilityId("TODO_LINK_POLICY_TITLE");
    private final By iosLinkPolicySubtitle = AppiumBy.accessibilityId("TODO_LINK_POLICY_SUBTITLE");
    private final By iosEmiratesIdOption = AppiumBy.accessibilityId("TODO_EMIRATES_ID_OPTION");
    private final By iosHealthCardNumberOption = AppiumBy.accessibilityId("health-card-option");

    // ================================
    // ANDROID LOCATORS - HEALTH CARD NUMBER SCREEN
    // ================================

    private final By androidHealthCardNumberScreen = AppiumBy.accessibilityId("TODO_HEALTH_CARD_NUMBER_SCREEN");
    private final By androidHealthCardNumberField = AppiumBy.accessibilityId("TODO_HEALTH_CARD_NUMBER_FIELD");
    private final By androidDateOfBirthField = AppiumBy.accessibilityId("TODO_DATE_OF_BIRTH_FIELD");
    private final By androidNextButton = AppiumBy.accessibilityId("TODO_NEXT_BUTTON");
    private final By androidVerifyLinkButton = AppiumBy.accessibilityId("TODO_VERIFY_LINK_BUTTON");

    // ================================
    // IOS LOCATORS - HEALTH CARD NUMBER SCREEN
    // ================================

    private final By iosHealthCardNumberScreen = AppiumBy
            .accessibilityId("HealthCardLinkingScreen-step-1-card-wrapper");
    private final By iosHealthCardNumberField = AppiumBy.accessibilityId("HealthCardLinkingScreen-step-1-input");
    private final By iosDateOfBirthField = AppiumBy.accessibilityId("HealthCardLinkingScreen-step-2-input");
    private final By iosNextButton = AppiumBy.accessibilityId("HealthCardLinkingScreen-step-1-cta");
    private final By iosVerifyLinkButton = AppiumBy.accessibilityId("HealthCardLinkingScreen-step-2-cta");

    // ================================
    // ANDROID LOCATORS - DASHBOARD
    // ================================

    private final By androidDashboardHomeTab = AppiumBy.accessibilityId("Home");
    private final By androidAddHealthPolicyButton = AppiumBy.accessibilityId("TODO_ADD_HEALTH_POLICY_BUTTON");
    private final By androidWelcomeTitle = AppiumBy.accessibilityId("Welcome back");

    // ================================
    // IOS LOCATORS - DASHBOARD
    // ================================

    private final By iosDashboardHomeTab = AppiumBy.accessibilityId("Home, tab, 1 of 5");
    private final By iosAddHealthPolicyButton = AppiumBy.accessibilityId("options-health-insurance");
    private final By iosWelcomeTitle = AppiumBy.accessibilityId("Welcome back");
    private final By androidPolicyLinked = AppiumBy.accessibilityId("Policy Linked Successfully");
    private final By iosPolicyLinked = AppiumBy.accessibilityId("Policy Linked Successfully");

    // ================================
    // LINK YOUR POLICY SCREEN - VALIDATIONS
    // ================================

    public boolean isLinkPolicyScreenDisplayed() {
        return isDisplayed(androidLinkPolicyScreen, iosLinkPolicyScreen);
    }

    public boolean isLinkPolicyTitleDisplayed() {
        return isDisplayed(androidLinkPolicyTitle, iosLinkPolicyTitle);
    }

    public String getLinkPolicyTitle() {
        return getText(androidLinkPolicyTitle, iosLinkPolicyTitle);
    }

    public boolean isLinkPolicySubtitleDisplayed() {
        return isDisplayed(androidLinkPolicySubtitle, iosLinkPolicySubtitle);
    }

    public String getLinkPolicySubtitle() {
        return getText(androidLinkPolicySubtitle, iosLinkPolicySubtitle);
    }

    public boolean isEmiratesIdOptionDisplayed() {
        return isDisplayed(androidEmiratesIdOption, iosEmiratesIdOption);
    }

    public boolean isHealthCardNumberOptionDisplayed() {
        return isDisplayed(androidHealthCardNumberOption, iosHealthCardNumberOption);
    }

    // ================================
    // LINK YOUR POLICY SCREEN - ACTIONS
    // ================================

    public void clickEmiratesIdOption() {
        click(androidEmiratesIdOption, iosEmiratesIdOption);
    }

    public void clickHealthCardNumberOption() {
        click(androidHealthCardNumberOption, iosHealthCardNumberOption);
    }

    // ================================
    // LEGAL TERMS MODAL - VALIDATIONS
    // ================================

    public boolean isTermsModalDisplayed() {
        return isDisplayed(androidAgreeButtonModal, iosAgreeButtonModal);
    }

    public boolean isModalTitleDisplayed() {
        return isDisplayed(androidModalTitle, iosModalTitle);
    }

    public String getModalTitle() {
        return getText(androidModalTitle, iosModalTitle);
    }

    public boolean isModalBodyDisplayed() {
        return isDisplayed(androidModalBody, iosModalBody);
    }

    public String getModalBodyText() {
        return getText(androidModalBody, iosModalBody);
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

    // ================================
    // FULL TERMS SCREEN - VALIDATIONS
    // ================================

    public boolean isFullTermsScreenDisplayed() {
        return isDisplayed(androidFullTermsScreen, iosFullTermsScreen);
    }

    public boolean isFullTermsPageTitleDisplayed() {
        return isDisplayed(androidFullTermsTitle, iosFullTermsTitle);
    }

    public String getFullTermsTitle() {
        return getText(androidFullTermsTitle, iosFullTermsTitle);
    }

    public boolean isFullTermsBodyDisplayed() {
        return isDisplayed(androidFullTermsBody, iosFullTermsBody);
    }

    public String getFullTermsBodyText() {
        return getText(androidFullTermsBody, iosFullTermsBody);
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
    // HEALTH CARD NUMBER SCREEN - VALIDATIONS
    // ================================

    public boolean isHealthCardNumberScreenDisplayed() {
        return isDisplayed(androidHealthCardNumberScreen, iosHealthCardNumberScreen);
    }

    public boolean isHealthCardNumberFieldDisplayed() {
        return isDisplayed(androidHealthCardNumberField, iosHealthCardNumberField);
    }

    public boolean isDateOfBirthFieldDisplayed() {
        return isDisplayed(androidDateOfBirthField, iosDateOfBirthField);
    }

    public boolean isNextButtonDisplayed() {
        return isDisplayed(androidNextButton, iosNextButton);
    }

    public boolean isVerifyLinkButtonDisplayed() {
        return isDisplayed(androidVerifyLinkButton, iosVerifyLinkButton);
    }

    // ================================
    // HEALTH CARD NUMBER SCREEN - ACTIONS
    // ================================

    public void enterHealthCardNumber(String healthCardNumber) {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            // closeIOSKeyboard();
            WebElement healthCardField = driver.findElement(iosHealthCardNumberField);
            // healthCardField.clear();
            staticWait(5);
            healthCardField.sendKeys(healthCardNumber);
            System.out.println("Entered Health Card Number: " + healthCardField.getAttribute("value"));
        } else {
            WebElement healthCardField = waitUtils.waitForVisibility(androidHealthCardNumberField);
            healthCardField.click();
            healthCardField.clear();
            healthCardField.sendKeys(healthCardNumber);
        }
    }

    public void enterDateOfBirth(String dateOfBirth) {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            // closeIOSKeyboard();
            WebElement dobField = driver.findElement(iosDateOfBirthField);
            staticWait(5);
            dobField.sendKeys(dateOfBirth);
            System.out.println("Entered Date of Birth: " + dobField.getAttribute("value"));
        } else {
            WebElement dobField = waitUtils.waitForVisibility(androidDateOfBirthField);
            dobField.click();
            dobField.clear();
            dobField.sendKeys(dateOfBirth);
        }
    }

    public void clickNextButton() {
        click(androidNextButton, iosNextButton);
    }

    public void clickVerifyLinkButton() {
        click(androidVerifyLinkButton, iosVerifyLinkButton);
    }

    // ================================
    // DASHBOARD - VALIDATIONS
    // ================================

    public boolean isDashboardDisplayed() {
        return isDisplayed(androidDashboardHomeTab, iosDashboardHomeTab);
    }

    public boolean isAddHealthPolicyButtonDisplayed() {
        return isDisplayed(androidAddHealthPolicyButton, iosAddHealthPolicyButton);
    }

    public boolean isWelcomeButtonDisplayed() {
        return isDisplayed(androidWelcomeTitle, iosWelcomeTitle);
    }

    // ================================
    // DASHBOARD - ACTIONS
    // ================================

    public void clickAddHealthPolicyButton() {
        click(androidAddHealthPolicyButton, iosAddHealthPolicyButton);
    }

    // ================================
    // WAIT HELPERS
    // ================================

    public void waitForTermsModalToLoad() {
        isDisplayed(androidAgreeButtonModal, iosAgreeButtonModal);
    }

    public void waitForFullTermsScreenToLoad() {
        isDisplayed(androidFullTermsScreen, iosFullTermsScreen);
    }

    public void waitForLinkPolicyScreenToLoad() {
        isDisplayed(androidLinkPolicyScreen, iosLinkPolicyScreen);
    }

    public void waitForDashboardToLoad() {
        staticWait(3);
    }

    // ================================
    // SCROLL HELPERS
    // ================================

    public void scrollToText(String text) {
        try {
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().textContains(\""
                                    + text + "\"))"));
            Thread.sleep(5000);
        } catch (Exception e) {
            System.out.println("Unable to scroll to text: " + text);
        }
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
    // IOS SPECIFIC ACTIONS
    // ================================

    public void closeIOSKeyboard() {
        try {
            driver.findElement(AppiumBy.accessibilityId("Return")).click();
        } catch (Exception e) {
            System.out.println("Return button not found");
        }
    }

    public boolean isPolicyLinked() {
        return isDisplayed(androidPolicyLinked, iosPolicyLinked);
    }
}