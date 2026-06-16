package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.HashMap;
import java.util.Map;

public class HealthCardNumberPage extends BasePage {

    public HealthCardNumberPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // LEGAL TERMS MODAL
    // ================================

    private final By androidModalTitle = AppiumBy.accessibilityId("TODO_MODAL_TITLE");
    private final By androidModalBody = AppiumBy.accessibilityId("TODO_MODAL_BODY");
    private final By androidAgreeButtonModal = AppiumBy.androidUIAutomator("new UiSelector().text(\"I AGREE\")");
    private final By androidReadFullTermsCTA = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"READ FULL TERMS & CONDITIONS\")");
    private final By androidCloseButton = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"com.horcrux.svg.SvgView\").instance(0)");

    private final By iosModalTitle = AppiumBy.accessibilityId("TERMS AND CONDITIONS AGREEMENT:");
    private final By iosModalBody = AppiumBy.accessibilityId("TODO_MODAL_BODY");
    private final By iosAgreeButtonModal = AppiumBy.accessibilityId("legal-terms-preview-agree-button");
    private final By iosReadFullTermsCTA = AppiumBy.accessibilityId("legal-terms-read-full-button");
    private final By iosCloseButton = AppiumBy.accessibilityId("legal-terms-manager-bottom-sheet-close-button");

    // ================================
    // FULL TERMS SCREEN
    // ================================

    private final By androidBackArrow = AppiumBy.accessibilityId("Go back to previous screen");
    private final By androidAgreeButtonFull = AppiumBy.accessibilityId("androidAgreeButtonFull");
    private final By androidFullTermsBody = AppiumBy.id("legal-terms-content-section-content-14");

    private final By iosBackArrow = AppiumBy.accessibilityId("legal-terms-of-use-header-left-button");
    private final By iosAgreeButtonFull = AppiumBy.accessibilityId("legal-terms-of-use-agree-button");
    private final By iosFullTermsBody = AppiumBy.accessibilityId("legal-terms-of-use-scroll-view");

    // ================================
    // LINK YOUR POLICY SCREEN
    // ================================

    private final By androidHealthCardNumberOption = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"health-card-option\")"); // //Health Card Number. Use your insurance health card number. // new UiSelector().text("Health Card Number")
    private final By androidHealthCardNumberOption2 = AppiumBy.androidUIAutomator("new UiSelector().text(\"Health Card Number\")"); // //Health Card Number. Use your insurance health card number. // new UiSelector().text("Health Card Number")
    private final By iosHealthCardNumberOption = AppiumBy.accessibilityId("health-card-option");

    // ================================
    // HEALTH CARD NUMBER SCREEN
    // ================================

    
    private final By androidHealthCardNumberField = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"HealthCardLinkingScreen-step-1-input\")"); // HealthCardLinkingScreen-step-1-input 
    private final By androidDateOfBirthField = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"HealthCardLinkingScreen-step-2-input\")"); // new UiSelector().resourceId("HealthCardLinkingScreen-step-2-input"). // id - HealthCardLinkingScreen-step-2-input
    private final By androidNextButton = AppiumBy.accessibilityId("NEXT"); //new UiSelector().resourceId("HealthCardLinkingScreen-step-1-cta")
    private final By androidVerifyLinkButton = AppiumBy.accessibilityId("Verify & Link Policy"); //new UiSelector().resourceId("HealthCardLinkingScreen-step-2-cta")

   
    private final By iosHealthCardNumberField = AppiumBy.accessibilityId("HealthCardLinkingScreen-step-1-input");
    private final By iosDateOfBirthField = AppiumBy.accessibilityId("HealthCardLinkingScreen-step-2-input");
    private final By iosNextButton = AppiumBy.accessibilityId("HealthCardLinkingScreen-step-1-cta");
    private final By iosVerifyLinkButton = AppiumBy.accessibilityId("HealthCardLinkingScreen-step-2-cta");

    // ================================
    // DASHBOARD
    // ================================

    private final By androidDashboardHomeTab = AppiumBy.accessibilityId("Home");
    private final By androidAddHealthPolicyButton = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"options-health-insurance\")");
    private final By iosDashboardHomeTab = AppiumBy.accessibilityId("Welcome back");
    private final By iosAddHealthPolicyButton = AppiumBy.accessibilityId("options-health-insurance");

    // ================================
    // VERIFYING / SUCCESS
    // ================================

    private final By androidPolicyLinked = AppiumBy.accessibilityId("Policy Linked Successfully");
    private final By iosPolicyLinked = AppiumBy.accessibilityId("Policy Linked Successfully");
    private final By androidViewPolicyButton = AppiumBy.accessibilityId("View Policy Details");
    private final By iosViewPolicyButton = AppiumBy.accessibilityId("View Policy Details");
    private final By androidBackToHomePolicyLinkedButton = AppiumBy.accessibilityId("Back to Home");
    private final By iosBackToHomePolicyLinkedButton = AppiumBy.accessibilityId("Back to Home");

    // ================================
    // LEGAL TERMS MODAL - VALIDATIONS
    // ================================

    public boolean isTermsModalDisplayed() {
        return isDisplayed(androidAgreeButtonModal, iosAgreeButtonModal);
    }

    public boolean isModalTitleDisplayed() {
        return isDisplayed(androidModalTitle, iosModalTitle);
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

    // ================================
    // FULL TERMS SCREEN - VALIDATIONS
    // ================================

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

    // ================================
    // LINK YOUR POLICY SCREEN - VALIDATIONS
    // ================================

    // ================================
    // LINK YOUR POLICY SCREEN - ACTIONS
    // ================================

    public void clickHealthCardNumberOption() {
        click(androidHealthCardNumberOption, iosHealthCardNumberOption);
    }
    public void clickHealthCardNumberOption2() {
        click(androidHealthCardNumberOption2, iosHealthCardNumberOption);
    }

    // ================================
    // HEALTH CARD NUMBER SCREEN - VALIDATIONS
    // ================================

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
            WebElement healthCardField = driver.findElement(iosHealthCardNumberField);
            staticWait(5);
            healthCardField.sendKeys(healthCardNumber);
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

    // ================================
    // DASHBOARD - ACTIONS
    // ================================

    public void clickAddHealthPolicyButton() {
        click(androidAddHealthPolicyButton, iosAddHealthPolicyButton);
    }

    // ================================
    // VERIFYING / SUCCESS
    // ================================

    public boolean isPolicyLinkedScreenDisplayed() {
        return isDisplayed(androidPolicyLinked, iosPolicyLinked);
    }

    public boolean isViewPolicyButtonDisplayed() {
        return isDisplayed(androidViewPolicyButton, iosViewPolicyButton);
    }

    public boolean isBackToHomePolicyLinkedButtonDisplayed() {
        return isDisplayed(androidBackToHomePolicyLinkedButton, iosBackToHomePolicyLinkedButton);
    }

    public void clickViewPolicyButton() {
        click(androidViewPolicyButton, iosViewPolicyButton);
    }

    public void clickBackToHomePolicyLinkedButton() {
        click(androidBackToHomePolicyLinkedButton, iosBackToHomePolicyLinkedButton);
    }

    public boolean isPolicyLinked() {
        return isDisplayed(androidPolicyLinked, iosPolicyLinked);
    }

    // ================================
    // WAIT HELPERS
    // ================================

    public void waitForTermsModalToLoad() {
        isDisplayed(androidAgreeButtonModal, iosAgreeButtonModal);
    }

    public void waitForFullTermsScreenToLoad() {
        isDisplayed(androidFullTermsBody, iosFullTermsBody);
    }

    public boolean isHealthcardNumberOptionDisplayed() {
        return isDisplayed(androidHealthCardNumberOption, iosHealthCardNumberOption);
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
            try {
                driver.executeScript("mobile: dismissKeyboard", new HashMap<String, Object>());
            } catch (Exception dismissFailure) {
                driver.findElement(AppiumBy.accessibilityId("Return")).click();
            }
        } catch (Exception e) {
            System.out.println("Return button not found");
        }
    }
}
