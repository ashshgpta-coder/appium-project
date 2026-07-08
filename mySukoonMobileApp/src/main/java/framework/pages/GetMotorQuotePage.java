package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class GetMotorQuotePage extends BasePage {

    public GetMotorQuotePage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // HEADER
    // ================================
    private final By androidHeader = AppiumBy.accessibilityId("Get a Motor Quote");
    private final By androidTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"motor-quote-intro-header-title\")");
    // private final By androidBackButton1 = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"motor-quote-intro-back-button\")"); //motor-quote-intro-back-button // new UiSelector().resourceId("motor-quote-intro-back-button")
    // private final By androidBackButtonBanner1 = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"motor-quote-intro-back-button\")"); // primary-header-left-button
    private final By androidBackButton = AppiumBy.id("motor-quote-intro-back-button"); // primary-header-left-button
    private final By androidBackButtonBanner = AppiumBy.id("primary-header-left-button"); // primary-header-left-button


    private final By iosHeader = AppiumBy.accessibilityId("Get a Motor Quote");
    private final By iosTitle = AppiumBy.accessibilityId("motor-quote-intro-header-title");
    private final By iosBackButton = AppiumBy.accessibilityId("motor-quote-intro-back-button"); // motor-quote-intro-back-button
    private final By iosBackButtonBanner = AppiumBy.accessibilityId("primary-header-left-button");


    // ================================
    // INTRO CONTENT
    // ================================
    private final By androidMainTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"motor-quote-intro-main-title\")");
    private final By androidSubtitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"motor-quote-intro-subtitle\")");
    private final By androidOwnershipHeading = AppiumBy.androidUIAutomator("new UiSelector().text(\"I'm Buying Insurance For a Car\")");
    private final By androidAlreadyOwnOption = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"motor-quote-intro-ownership-already-own\")");
    private final By androidGoingToBuyOption = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"motor-quote-intro-ownership-going-to-buy\")");
    private final By androidEmailField = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"motor-quote-intro-email-input\")");
    private final By androidCountryCodeButton = AppiumBy.accessibilityId("Select country code +971");
    private final By androidMobileNumberField = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(1)");
    private final By androidUaePassButton = AppiumBy.accessibilityId("CONTINUE WITH UAE PASS");
    private final By androidHowToUseUaePass = AppiumBy.accessibilityId("How to use UAE Pass");
    private final By androidManualEntryButton = AppiumBy.accessibilityId("ENTER YOUR DETAILS MANUALLY");
    private final By androidBanner = AppiumBy.accessibilityId("banner");

    private final By iosMainTitle = AppiumBy.accessibilityId("motor-quote-intro-main-title");
    private final By iosSubtitle = AppiumBy.accessibilityId("motor-quote-intro-subtitle");
    private final By iosOwnershipHeading = AppiumBy.accessibilityId("I'm Buying Insurance For a Car");
    private final By iosAlreadyOwnOption = AppiumBy.accessibilityId("motor-quote-intro-ownership-already-own");
    private final By iosGoingToBuyOption = AppiumBy.accessibilityId("motor-quote-intro-ownership-going-to-buy");
    private final By iosEmailField = AppiumBy.accessibilityId("motor-quote-intro-email-input");
    private final By iosCountryCodeButton = AppiumBy.accessibilityId("Select country code +971");
    private final By iosMobileNumberField = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[2]");
    private final By iosUaePassButton = AppiumBy.accessibilityId("motor-quote-intro-uae-pass-button");
    private final By iosHowToUseUaePass = AppiumBy.accessibilityId("motor-quote-intro-uae-pass-how-to-link");
    private final By iosManualEntryButton = AppiumBy.accessibilityId("motor-quote-intro-manual-button");
    private final By iosBanner = AppiumBy.accessibilityId("banner");

    // ================================
    // VALIDATIONS
    // ================================

    public boolean isHeaderDisplayed() {
        return isDisplayed(androidHeader, iosHeader);
    }

    public boolean isTitleDisplayed() {
        return isDisplayed(androidTitle, iosTitle);
    }

    public boolean isMainTitleDisplayed() {
        return isDisplayed(androidMainTitle, iosMainTitle);
    }

    public boolean isSubtitleDisplayed() {
        return isDisplayed(androidSubtitle, iosSubtitle);
    }

    public boolean isOwnershipHeadingDisplayed() {
        return isDisplayed(androidOwnershipHeading, iosOwnershipHeading);
    }

    public boolean isAlreadyOwnOptionDisplayed() {
        return isDisplayed(androidAlreadyOwnOption, iosAlreadyOwnOption);
    }

    public boolean isGoingToBuyOptionDisplayed() {
        return isDisplayed(androidGoingToBuyOption, iosGoingToBuyOption);
    }

    public boolean isEmailFieldDisplayed() {
        return isDisplayed(androidEmailField, iosEmailField);
    }

    public boolean isCountryCodeButtonDisplayed() {
        return isDisplayed(androidCountryCodeButton, iosCountryCodeButton);
    }

    public boolean isMobileNumberFieldDisplayed() {
        return isDisplayed(androidMobileNumberField, iosMobileNumberField);
    }

    public boolean isUaePassButtonDisplayed() {
        return isDisplayed(androidUaePassButton, iosUaePassButton);
    }

    public boolean isHowToUseUaePassDisplayed() {
        return isDisplayed(androidHowToUseUaePass, iosHowToUseUaePass);
    }

    public boolean isManualEntryButtonDisplayed() {
        return isDisplayed(androidManualEntryButton, iosManualEntryButton);
    }

    public boolean isBannerDisplayed() {
        return isDisplayed(androidBanner, iosBanner);
    }

    public boolean isScreenLoaded() {
        return isHeaderDisplayed()
                && isTitleDisplayed()
                && isMainTitleDisplayed()
                && isEmailFieldDisplayed()
                && isMobileNumberFieldDisplayed()
                && isUaePassButtonDisplayed()
                && isManualEntryButtonDisplayed();
    }

    public boolean isAlreadyOwnOptionSelected() {
        String attribute = isAndroid()
                ? getAttribute(androidAlreadyOwnOption, iosAlreadyOwnOption, "checked")
                : getAttribute(androidAlreadyOwnOption, iosAlreadyOwnOption, "value");

        return isTruthySelection(attribute);
    }

    public boolean isGoingToBuyOptionSelected() {
        String attribute = isAndroid()
                ? getAttribute(androidGoingToBuyOption, iosGoingToBuyOption, "checked")
                : getAttribute(androidGoingToBuyOption, iosGoingToBuyOption, "value");

        return isTruthySelection(attribute);
    }

    // ================================
    // ACTIONS
    // ================================

    public void clickBackButton() {
        click(androidBackButton, iosBackButton);
    }
      public void clickBackButtonBanner() {
        click(androidBackButtonBanner, iosBackButtonBanner);
    }


    public void clickAlreadyOwnOption() {
        click(androidAlreadyOwnOption, iosAlreadyOwnOption);
    }

    public void clickGoingToBuyOption() {
        click(androidGoingToBuyOption, iosGoingToBuyOption);
    }

    public void enterEmailAddress(String emailAddress) {
        type(androidEmailField, iosEmailField, emailAddress);
    }

    public void enterMobileNumber(String mobileNumber) {
        type(androidMobileNumberField, iosMobileNumberField, mobileNumber);
    }

    public void clickUaePassButton() {
        click(androidUaePassButton, iosUaePassButton);
    }

    public void clickHowToUseUaePass() {
        click(androidHowToUseUaePass, iosHowToUseUaePass);
    }

    public void clickManualEntryButton() {
        click(androidManualEntryButton, iosManualEntryButton);
    }

    // public void clickHelpFab() {
    //     click(androidHelpFab, iosHelpFab);
    // }

    private boolean isTruthySelection(String attribute) {
        if (attribute == null) {
            return false;
        }

        String normalized = attribute.trim().toLowerCase();
        return normalized.equals("true")
                || normalized.equals("1")
                || normalized.equals("selected")
                || normalized.contains("checked");
    }
}
