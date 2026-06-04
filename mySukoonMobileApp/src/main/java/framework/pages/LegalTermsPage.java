package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LegalTermsPage extends BasePage {

    public LegalTermsPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS - LEGAL TERMS MODAL
    // ================================

    private final By androidTermsModal = AppiumBy.accessibilityId("TODO_TERMS_MODAL");
    private final By androidModalTitle = AppiumBy.accessibilityId("TODO_MODAL_TITLE");
    private final By androidModalBody = AppiumBy.accessibilityId("TODO_MODAL_BODY");
    private final By androidAgreeButtonModal = AppiumBy.accessibilityId("TODO_AGREE_MODAL");
    private final By androidReadFullTermsCTA = AppiumBy
            .androidUIAutomator("new UiSelector().text(\"READ FULL TERMS & CONDITIONS\")");
    private final By androidCloseButton = AppiumBy
            .androidUIAutomator("new UiSelector().className(\"com.horcrux.svg.SvgView\").instance(0)");

    // ================================
    // IOS LOCATORS - LEGAL TERMS MODAL
    // ================================

    private final By iosTermsModal = AppiumBy.accessibilityId("TODO_TERMS_MODAL");
    private final By iosModalTitle = AppiumBy.accessibilityId("TODO_MODAL_TITLE");
    private final By iosModalBody = AppiumBy.accessibilityId("TODO_MODAL_BODY");
    private final By iosAgreeButtonModal = AppiumBy.accessibilityId("TODO_AGREE_MODAL");
    private final By iosReadFullTermsCTA = AppiumBy.accessibilityId("TODO_READ_FULL_TERMS");
    private final By iosCloseButton = AppiumBy.accessibilityId("TODO_CLOSE_MODAL");

    // ================================
    // ANDROID LOCATORS - FULL TERMS SCREEN
    // ================================

    private final By androidFullTermsScreen = AppiumBy.accessibilityId("TODO_FULL_TERMS_SCREEN");
    private final By androidBackArrow = AppiumBy.accessibilityId("TODO_BACK_ARROW");
    private final By androidAgreeButtonFull = AppiumBy.accessibilityId("TODO_AGREE_FULL");
    private final By androidFullTermsTitle = AppiumBy.accessibilityId("TODO_FULL_TERMS_TITLE");
    private final By androidFullTermsBody = AppiumBy.accessibilityId("TODO_FULL_TERMS_BODY");

    // ================================
    // IOS LOCATORS - FULL TERMS SCREEN
    // ================================

    private final By iosFullTermsScreen = AppiumBy.accessibilityId("TODO_FULL_TERMS_SCREEN");
    private final By iosBackArrow = AppiumBy.accessibilityId("TODO_BACK_ARROW");
    private final By iosAgreeButtonFull = AppiumBy.accessibilityId("TODO_AGREE_FULL");
    private final By iosFullTermsTitle = AppiumBy.accessibilityId("TODO_FULL_TERMS_TITLE");
    private final By iosFullTermsBody = AppiumBy.accessibilityId("TODO_FULL_TERMS_BODY");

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
    // ANDROID LOCATORS - LINK MOTOR POLICY SCREEN
    // ================================

    private final By androidLinkPolicyScreen = AppiumBy.accessibilityId("TODO_LINK_POLICY_SCREEN");
    private final By androidLinkPolicyTitle = AppiumBy.accessibilityId("TODO_LINK_POLICY_TITLE");
    private final By androidTrafficCardField = AppiumBy.accessibilityId("TODO_TRAFFIC_CARD_FIELD");
    private final By androidChassisNumberField = AppiumBy.accessibilityId("TODO_CHASSIS_NUMBER_FIELD");
    private final By androidNextButton = AppiumBy.accessibilityId("TODO_NEXT_BUTTON");

    // ================================
    // IOS LOCATORS - LINK MOTOR POLICY SCREEN
    // ================================

    private final By iosLinkPolicyScreen = AppiumBy.accessibilityId("TODO_LINK_POLICY_SCREEN");
    private final By iosLinkPolicyTitle = AppiumBy.accessibilityId("TODO_LINK_POLICY_TITLE");
    private final By iosTrafficCardField = AppiumBy.accessibilityId("TODO_TRAFFIC_CARD_FIELD");
    private final By iosChassisNumberField = AppiumBy.accessibilityId("TODO_CHASSIS_NUMBER_FIELD");
    private final By iosNextButton = AppiumBy.accessibilityId("TODO_NEXT_BUTTON");

    // ================================
    // ANDROID LOCATORS - DASHBOARD
    // ================================

    private final By androidDashboardHomeTab = AppiumBy.accessibilityId("Home");
    private final By androidAddMotorPolicyButton = AppiumBy.accessibilityId("TODO_ADD_MOTOR_POLICY");

    // ================================
    // IOS LOCATORS - DASHBOARD
    // ================================

    private final By iosDashboardHomeTab = AppiumBy.accessibilityId("Home, tab, 1 of 5");
    private final By iosAddMotorPolicyButton = AppiumBy.accessibilityId("options-motor-policy");
    private final By androidAgree = AppiumBy.androidUIAutomator("new UiSelector().text(\"I AGREE\")");
    private final By iosAgree = AppiumBy.accessibilityId("legal-terms-preview-agree-button");
    private final By androidPolicyTitle = AppiumBy.id("link-motor-policy-traffic-file-number-screen-header-title");
    private final By iosPolicyTitle = AppiumBy
            .accessibilityId("link-motor-policy-traffic-file-number-screen-card-wrapper");
    private final By iosWelcomeTitle = AppiumBy.accessibilityId("Welcome back");
    private final By androidWelcomeTitle = AppiumBy.accessibilityId("Welcome back");
    private final By iosMotorPolicyBackArrow = AppiumBy
            .accessibilityId("link-motor-policy-traffic-file-number-screen-back-icon");
    private final By androidMotorPolicyBackArrow = AppiumBy
            .accessibilityId("link-motor-policy-traffic-file-number-screen-back-icon");
    private final By iosFulltc = AppiumBy.accessibilityId("legal-terms-of-use-header-title");
    private final By androidFulltc = AppiumBy.accessibilityId("legal-terms-of-use-header-title");
    private final By iosTCField = AppiumBy.accessibilityId("link-motor-policy-traffic-file-number-screen-input");
    private final By androidTCField = AppiumBy.accessibilityId("link-motor-policy-traffic-file-number-screen-input");
    private final By iosChasisField = AppiumBy.accessibilityId("link-motor-policy-chassis-number-screen-input");
    private final By androidChasisField = AppiumBy.accessibilityId("link-motor-policy-chassis-number-screen-input");
    private final By iosChasisLinkButton = AppiumBy.accessibilityId("link-motor-policy-chassis-number-screen-cta");
    private final By androidChasisLinkButton = AppiumBy.accessibilityId("link-motor-policy-chassis-number-screen-cta");
    private final By iosTapTitle = AppiumBy.accessibilityId("link-motor-policy-chassis-number-screen-subtitle");
    private final By androidPolicyLinked = AppiumBy.accessibilityId("Policy Linked Successfully");
    private final By iosPolicyLinked = AppiumBy.accessibilityId("Policy Linked Successfully");

    // private final By androidIAgreeButton;
    // private final By iosIAgreeButton;

    // ================================
    // LEGAL TERMS MODAL - VALIDATIONS
    // ================================

    public boolean isTermsModalDisplayed() {
        return isDisplayed(androidAgree, iosAgree);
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

    public boolean isFullTermsTitleDisplayed() {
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
    // LINK MOTOR POLICY SCREEN - VALIDATIONS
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

    public boolean isTrafficCardFieldDisplayed() {
        return isDisplayed(androidTrafficCardField, iosTrafficCardField);
    }

    public boolean isChassisNumberFieldDisplayed() {
        return isDisplayed(androidChassisNumberField, iosChassisNumberField);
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

    public void enterChassisNumber(String chassisNumber) {
        type(androidChassisNumberField, iosChassisNumberField, chassisNumber);
    }

    public void clickNextButton() {
        click(androidNextButton, iosNextButton);
    }

    // ================================
    // DASHBOARD - VALIDATIONS
    // ================================

    public boolean isDashboardDisplayed() {
        return isDisplayed(androidDashboardHomeTab, iosDashboardHomeTab);
    }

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

    public boolean isAddMotorPolicyButtonDisplayed() {
        return isDisplayed(androidAddMotorPolicyButton, iosAddMotorPolicyButton);
    }

    // ================================
    // DASHBOARD - ACTIONS
    // ================================

    public void clickAddMotorPolicyButton() {
        click(androidAddMotorPolicyButton, iosAddMotorPolicyButton);
    }

    // ================================
    // WAIT HELPERS
    // ================================

    public void waitForTermsModalToLoad() {
        isDisplayed(androidAgree, iosAgree);
    }

    public void waitForFullTermsScreenToLoad() {
        isDisplayed(androidFulltc, iosFulltc);
    }

    public boolean isLinkPolicyScreenLoaded() {
        return isDisplayed(androidPolicyTitle, iosPolicyTitle);

    }

    public void waitForDashboardToLoad() {
        staticWait(3);
    }

    public boolean isWelcomeButtonDisplayed() {
        // TODO Auto-generated method stub
        return isDisplayed(androidWelcomeTitle, iosWelcomeTitle);
    }

    public void clickBackPolicyScreen() {
        // TODO Auto-generated method stub
        click(androidMotorPolicyBackArrow, iosMotorPolicyBackArrow);

    }

    public boolean isMotorMulkiyaDisplayed() {
        // TODO Auto-generated method stub
        return isDisplayed(androidBackArrow, iosBackArrow);
    }

    // Scroll helper

    public void scrollToBottomIOS() {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("direction", "up");
            params.put("velocity", 1200); // optional, controls speed
            // You can also target a specific scrollable element:
            // params.put("element", ((RemoteWebElement)
            // driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeScrollView"))).getId());

            driver.executeScript("mobile: swipe", params);
        } catch (Exception e) {
            System.out.println("Unable to scroll to bottom on iOS");
        }
    }

    public void clickFullTcAgree() {

        click(androidAgreeButtonFull, iosAgreeButtonFull);
        // TODO Auto-generated method stub
    }

    public void enterMotorTC(String number) {

        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {

            WebElement tcField = waitUtils.waitForVisibility(iosTCField);

            // tap(iosTCField);

            // staticWait(2);

            tcField.clear();
            staticWait(1);
            tcField.sendKeys(number);

            System.out.println("Entered Email : "
                    + tcField.getAttribute("value"));

        } else {

            WebElement tcField = waitUtils.waitForVisibility(androidTCField);

            tcField.click();
            tcField.clear();
            tcField.sendKeys(number);
        }
    }

    public void enterChasis(String chasis) {

        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            // closeKeyboardIfVisible();
            closeIOSKeyboard();

            WebElement cField = driver.findElement(iosChasisField);

            staticWait(1);
            cField.sendKeys(chasis);

            System.out.println("Entered chasis : "
                    + cField.getAttribute("value"));

        } else {

            WebElement cField = waitUtils.waitForVisibility(androidChasisField);

            cField.click();
            cField.clear();
            cField.sendKeys(chasis);
        }
    }

    // IOS specific temporary action, bug defect riased
    public void closeIOSKeyboard() {
        try {
            driver.findElement(AppiumBy.accessibilityId("Return")).click();
            // logger.info("Keyboard closed using Return button");
        } catch (Exception e) {
            // logger.info("Return button not found");
        }
    }

    public void clicknextButtonLinkPolicy() {
        click(androidNextButton, iosNextButton);
    }

    public void clicknextButtonLinkPolicyChasis() {
        click(androidChasisLinkButton, iosChasisLinkButton);
    }

    public boolean isPolicyLinked() {
        return isDisplayed(androidPolicyLinked, iosPolicyLinked);
    }

}
