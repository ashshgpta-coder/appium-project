package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import java.time.Duration;
import java.util.Collections;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

public class GoSaverPolicyPage extends BasePage {

    public GoSaverPolicyPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // DASHBOARD
    // ================================

    private final By androidDashboardHomeTab = AppiumBy.accessibilityId("Home");
    private final By androidDashboardLinkedGoSaver = AppiumBy.androidUIAutomator("new UiSelector().description(\"OTHER POLICY, 1\")");

    private final By iosDashboardHomeTab = AppiumBy.accessibilityId("Welcome back");
    private final By iosDashboardLinkedGoSaver = AppiumBy.accessibilityId("OTHER POLICY, 1");
    private final By androidAddGoSaverPolicyButton = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"options-go-saver\")"); // acc- Link Go Saver Plan
    private final By iosAddGoSaverPolicyButton = AppiumBy.accessibilityId("options-go-saver");
                

    // ================================
    // LEGAL TERMS MODAL
    // ================================

    private final By androidModalTitle = AppiumBy.accessibilityId("Legal Terms Of Use");
    private final By androidModalBody = AppiumBy.id("legal-terms-content-preview-container");
    private final By androidAgreeButtonModal = AppiumBy.accessibilityId("I agree to the terms and conditions");
    private final By androidReadFullTermsCTA = AppiumBy.accessibilityId("Read full terms and conditions");
    private final By androidCloseButton = AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");

    private final By iosModalTitle = AppiumBy.accessibilityId("TERMS AND CONDITIONS AGREEMENT:");
    private final By iosModalBody = AppiumBy.accessibilityId("legal-terms-content-preview-container");
    private final By iosAgreeButtonModal = AppiumBy.accessibilityId("legal-terms-preview-agree-button");
    private final By iosReadFullTermsCTA = AppiumBy.accessibilityId("legal-terms-read-full-button");
    private final By iosCloseButton = AppiumBy.accessibilityId("legal-terms-manager-bottom-sheet-close-button");

    // ================================
    // FULL TERMS SCREEN
    // ================================

    private final By androidFullTermsBody = AppiumBy.accessibilityId("Legal terms and conditions content");
    private final By androidBackArrow = AppiumBy.accessibilityId("Go back to previous screen");
    private final By androidAgreeButtonFull = AppiumBy.accessibilityId("I agree to the terms and conditions");
    private final By androidFullTermsTitle = AppiumBy.accessibilityId("Legal Terms Of Use");

    private final By iosBackArrow = AppiumBy.accessibilityId("legal-terms-of-use-header-left-button");
    private final By iosAgreeButtonFull = AppiumBy.accessibilityId("legal-terms-of-use-agree-button");
    private final By iosFullTermsTitle = AppiumBy.accessibilityId("legal-terms-of-use-scroll-view");
    private final By iosFullTermsBody = AppiumBy.accessibilityId("legal-terms-content-section-content-0");

    // ================================
    // GO SAVER POLICY SCREEN
    // ================================

    private final By androidPlanNumberField = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"link-go-saver-form-plan-number\")"); //id- link-go-saver-form-plan-number
    private final By iosPlanNumberField = AppiumBy.accessibilityId("link-go-saver-form-plan-number");
    private final By androidDateOfBirthField = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"link-go-saver-form-dob\")"); //id - link-go-saver-form-dob.  // email- new UiSelector().resourceId("link-go-saver-form-email")
    private final By iosDateOfBirthField = AppiumBy.accessibilityId("link-go-saver-form-dob"); // email - link-go-saver-form-email
    private final By androidVerifyAndLinkButton = AppiumBy.accessibilityId("VERIFY & LINK POLICY"); //ui - new UiSelector().resourceId("go-saver-template-cta-button")
    private final By iosVerifyAndLinkButton = AppiumBy.accessibilityId("go-saver-template-cta-button"); //chain- **/XCUIElementTypeOther[`name == "go-saver-template-cta-button"`]
    private final By androidBackButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"go-saver-template-header-left-button\")");// id - go-saver-template-header-left-button
    private final By iosBackButton = AppiumBy.accessibilityId("go-saver-template-header-left-button"); // ios class - **/XCUIElementTypeButton[`name == "go-saver-template-header-left-button"`]

    // ================================
    // VERIFYING / SUCCESS / ERROR
    // ================================

    private final By androidPolicyLinkedScreen = AppiumBy.accessibilityId("PLAN LINKED SUCCESSFULLY");
    private final By iosPolicyLinkedScreen = AppiumBy.accessibilityId("PLAN LINKED SUCCESSFULLY");
    private final By androidViewPolicyButton = AppiumBy.accessibilityId("View Plan Details");
    private final By iosViewPolicyButton = AppiumBy.accessibilityId("policy-linked-success-screen-view-policy-details");
    private final By androidBackToHomePolicyLinkedButton = AppiumBy.accessibilityId("Back to Home");
    private final By iosBackToHomePolicyLinkedButton = AppiumBy.accessibilityId("policy-linked-success-screen-back-to-home");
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

    public boolean isDashboardLinkedDisplayed() {
        return isDisplayed(androidDashboardLinkedGoSaver, iosDashboardLinkedGoSaver);
    }

    

    public boolean isAddGoSaverPolicyButtonDisplayed() {
        return isDisplayed(androidAddGoSaverPolicyButton, iosAddGoSaverPolicyButton);
    }

    public void clickAddGoSaverPolicyButton() {
        click(androidAddGoSaverPolicyButton, iosAddGoSaverPolicyButton);
    }

    public void waitForDashboardToLoad() {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            waitUtils.waitForVisibility(iosDashboardHomeTab);
        } else {
            waitUtils.waitForVisibility(androidDashboardHomeTab);
        }
    }

    // ================================
    // LEGAL TERMS MODAL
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
    // FULL TERMS SCREEN
    // ================================

    public boolean isFullTermsTitleDisplayed() {
        return isDisplayed(androidFullTermsTitle, iosFullTermsTitle);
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

    public void clickBackArrow() {
        click(androidBackArrow, iosBackArrow);
    }

    public void clickAgreeButtonFull() {
        click(androidAgreeButtonFull, iosAgreeButtonFull);
    }

     public void clickPlanNumberField() {
        click(androidPlanNumberField, iosPlanNumberField);
    }

    // ================================
    // GO SAVER POLICY SCREEN
    // ================================

    public boolean isPlanNumberFieldDisplayed() {
        return isDisplayed(androidPlanNumberField, iosPlanNumberField);
    }

    public boolean isDateOfBirthFieldDisplayed() {
        return isDisplayed(androidDateOfBirthField, iosDateOfBirthField);
    }

    public boolean isVerifyAndLinkDisplayed() {
        return isDisplayed(androidVerifyAndLinkButton, iosVerifyAndLinkButton);
    }

    public void enterPlanNumber(String planNumber) {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            WebElement planField = driver.findElement(iosPlanNumberField);
            staticWait(5);
            planField.sendKeys(planNumber);
        } else {
            WebElement planField = waitUtils.waitForVisibility(androidPlanNumberField);
            planField.click();
            planField.clear();
            planField.sendKeys(planNumber);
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

    public void clickVerifyAndLinkButton() {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            debugVerifyAndLinkButtonState();
            scrollToVerifyAndLinkButton();
            staticWait(1);
            tap(driver.findElement(iosVerifyAndLinkButton));
            System.out.println("Go Saver CTA tap executed on iOS");
            return;
        }

        click(androidVerifyAndLinkButton, iosVerifyAndLinkButton);
    }

    public void clickBackButton() {
        click(androidBackButton, iosBackButton);
    }

    public void waitForGoSaverPolicyScreenToLoad() {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            waitUtils.waitForVisibility(iosPlanNumberField);
        } else {
            waitUtils.waitForVisibility(androidPlanNumberField);
        }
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

    public void clickBackToHomePolicyLinkedButton() {
        click(androidBackToHomePolicyLinkedButton, iosBackToHomePolicyLinkedButton);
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



    public void scrollToVerifyAndLinkButton() {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (!platform.equalsIgnoreCase("ios")) {
            return;
        }

        try {
            Map<String, Object> params = new HashMap<>();
            params.put("direction", "down");
            params.put("predicateString", "label CONTAINS 'VERIFY & LINK POLICY'");
            driver.executeScript("mobile: scroll", params);
        } catch (Exception firstScrollFailure) {
            System.out.println("Unable to scroll to Verify & Link button on iOS");
        }
    }

    public void debugVerifyAndLinkButtonState() {
        String platform = driver.getCapabilities().getPlatformName().name();

        try {
            WebElement element = platform.equalsIgnoreCase("ios")
                    ? driver.findElement(iosVerifyAndLinkButton)
                    : driver.findElement(androidVerifyAndLinkButton);

            System.out.println("Go Saver CTA debug - platform=" + platform);
            System.out.println("Go Saver CTA debug - displayed=" + element.isDisplayed());
            System.out.println("Go Saver CTA debug - enabled=" + element.isEnabled());
            System.out.println("Go Saver CTA debug - location=" + element.getLocation());
            System.out.println("Go Saver CTA debug - size=" + element.getSize());
            System.out.println("Go Saver CTA debug - text=" + element.getText());
        } catch (Exception e) {
            System.out.println("Go Saver CTA debug - unable to resolve element: " + e.getMessage());
        }
    }

    private void tap(WebElement element) {
        Point point = element.getLocation();
        Dimension size = element.getSize();

        int centerX = point.getX() + (size.getWidth() / 2);
        int centerY = point.getY() + (size.getHeight() / 2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(new Pause(finger, Duration.ofMillis(150)));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(tap));
    }
}
