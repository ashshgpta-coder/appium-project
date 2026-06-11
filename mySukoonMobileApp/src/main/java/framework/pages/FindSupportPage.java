package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.SupportsContextSwitching;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.sql.DriverManager;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class FindSupportPage extends BasePage {

        public FindSupportPage(AppiumDriver driver) {

                super(driver);
        }

        // ================================
        // ANDROID LOCATORS
        // ================================

        private final By findSupportAndroid = AppiumBy.accessibilityId("Find\nsupport");

        private final By getInTouchTitleAndroid = AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"GET IN TOUCH\")");

        public final By browseFaqsButtonAndroid = AppiumBy.xpath(
                        "//android.widget.Button[@content-desc=\"Browse FAQs. Answers to all your insurance queries\"]/android.view.ViewGroup");

        private final By faqHeaderAndroid = AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"FREQUENTLY ASKED QUESTIONS\")");

        private final By acceptAndCloseButtonAndroid = AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"ACCEPT & CLOSE\")");

        private final By websiteButtonAndroid = AppiumBy.xpath(
                        "//android.widget.Button[@content-desc=\"Website. https://www.sukoon.com\"]/android.view.ViewGroup");

        private final By webViewAndroid = AppiumBy.xpath("//android.widget.Button[@text='Our Entities']");

        // AppiumBy.id("find-support-faq-webview");

        // Contact Options - Android
        private final By callUaeTollFreeAndroid = AppiumBy.xpath(
                        "//android.widget.Button[@content-desc=\"Call UAE Toll Free. 800 SUKOON (785666)\"]/android.view.ViewGroup");
        private final By callOutsideUaeTollFreeAndroid = AppiumBy.xpath(
                        "//android.widget.Button[@content-desc=\"Call Outside UAE Toll Free. +971 4 230 2599\"]/android.view.ViewGroup");
        private final By chatWithUsAndroid = AppiumBy.xpath(
                        "//android.widget.Button[@content-desc=\"Chat With Us. Mon - Fri 8:30am - 8pm\"]/android.view.ViewGroup");
        private final By emailAndroid = AppiumBy.xpath(
                        "//android.widget.Button[@content-desc=\"Email. service@sukoon.com\"]/android.view.ViewGroup");

        // Working Hours - Android
        private final By workingHoursTextAndroid = AppiumBy.xpath(
                        "//android.widget.TextView[@text=\"Our working hours are 8:00 AM to 8:00 PM Monday to Friday and 8:00 AM to 5:00 PM on Saturday. We are closed on Sunday.\"]");

        // Got Questions Section - Android
        private final By browseFaqsCardAndroid = AppiumBy.xpath(
                        "//android.widget.Button[@content-desc=\"Browse FAQs. Answers to all your insurance queries\"]/android.view.ViewGroup");

        // Back Button - Android
        private final By backButtonAndroid = AppiumBy.accessibilityId("Go back");

        // ================================
        // IOS LOCATORS
        // ================================

         private  final By buyOnlineIos=AppiumBy.accessibilityId("BUY ONLINE");

        private final By findSupportIos = AppiumBy.accessibilityId("quick-footer-card-find-support");

        private final By getInTouchTitleIos = AppiumBy.id("get-in-touch-title");

        private final By browseFaqsButtonIos = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"find-support-faq\"]");

        private final By faqHeaderIos = AppiumBy.iOSNsPredicateString(
                        "label CONTAINS 'FREQUENTLY ASKED QUESTIONS'");

        private final By acceptAndCloseButtonIos = AppiumBy.iOSNsPredicateString(
                        "label CONTAINS 'ACCEPT & CLOSE'");
        // Temp change
        private final By websiteButtonIOS = AppiumBy.id("find-support-website");

        private final By webViewIos = AppiumBy.accessibilityId("Burger Menu");

        // Contact Options - iOS
        private final By callUaeTollFreeIos = AppiumBy.id("find-support-phone-0");
        private final By callOutsideUaeTollFreeIos = AppiumBy.accessibilityId("find-support-phone-1");
        private final By chatWithUsIos = AppiumBy.id("find-support-chat");
        private final By emailIos = AppiumBy.id("find-support-email");
        // Working Hours - iOS
        private final By workingHoursTextIos = AppiumBy.id("get-in-touch-description");

        // Got Questions Section - iOS
        private final By browseFaqsCardIos = AppiumBy.id("find-support-faq");
        private final By browseFaqsDescriptionIos = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"find-support-faq\"]");

        // Back Button - iOS
        private final By backButtonIos = AppiumBy.id("primary-header-left-button");

        // ================================
        // LOADER LOCATORS
        // ================================

        private final By loaderAndroid = AppiumBy.xpath(
                        "//android.widget.ProgressBar");

        private final By loaderIos = AppiumBy.iOSClassChain(
                        "**/XCUIElementTypeActivityIndicator");

        private final By browseFaqsDescriptionAndroid = AppiumBy
                        .xpath("//android.widget.TextView[@text=\"Answers to all your insurance queries\"]");

        private final By websiteWebViewAndroid = AppiumBy.xpath(
                        "(//android.widget.TextView[@text=\"THROUGH EVERY DOOR, BREATH AND JOURNEY \"])[2]");
         private final By buyOnlineAndroid=AppiumBy.xpath("//android.widget.Button[@text='BUY ONLINE']");

         private final By callButtonAndroid=AppiumBy.accessibilityId("Call 80078 5666");

         private final By callButtonIOS=AppiumBy.accessibilityId("Call 80078 5666");

         private final By callOutSideButtonAndroid=AppiumBy.accessibilityId("Call +971 4 230 2599");

         private final By callOutSideButtonIOS=AppiumBy.accessibilityId("Call +971 4 230 2599");

         private final By callUAEalertAndroid=AppiumBy.className("XCUIElementTypeAlert");

         private final By callUAEalertIOS=AppiumBy.className("XCUIElementTypeAlert");

         private final By callUAEButtonAndroid=AppiumBy.accessibilityId("Phone");

         private final By callUAEButtonIOS=AppiumBy.accessibilityId("Call 80078 5666");

         private final By callOutsideUAEalertAndroid=AppiumBy.className("XCUIElementTypeAlert");

         private final By callOutsideUAEalertIOS=AppiumBy.className("XCUIElementTypeAlert");

         private final By callOutSideUAEButtonAndroid=AppiumBy.accessibilityId("Call +971 4 230 2599");

         private final By callOutsideUAEButtonIOS=AppiumBy.accessibilityId("Call +971 4 230 2599");

        

        // ================================
        // VALIDATIONS
        // ================================

        public boolean isGetInTouchScreenDisplayed() {

                return isDisplayed(
                                getInTouchTitleAndroid,
                                getInTouchTitleIos);
        }

        public boolean isFaqPageDisplayed() {

                return isDisplayed(
                                faqHeaderAndroid,
                                faqHeaderIos);
        }

        public boolean isAcceptAndClosePopupDisplayed() {

                return isDisplayed(
                                acceptAndCloseButtonAndroid,
                                acceptAndCloseButtonIos);
        }

        public boolean isLoaderDisplayed() {

                return isDisplayed(
                                loaderAndroid,
                                loaderIos);
        }

        // ================================
        // ACTIONS
        // ================================

        public void clickFindSupport() {

                click(
                                findSupportAndroid,
                                findSupportIos);
        }

        public void clickBrowseFaqs() {

                click(
                                browseFaqsButtonAndroid,
                                browseFaqsButtonIos);
        }

        public void clickAcceptAndClose() {

                try {

                        click(
                                        acceptAndCloseButtonAndroid,
                                        acceptAndCloseButtonIos);

                } catch (Exception e) {

                        System.out.println(
                                        "ACCEPT & CLOSE popup not displayed");
                }
        }

        // ================================
        // WEBVIEW METHODS
        // ================================

        public String switchToWebView() {

                Set<String> contexts = ((SupportsContextSwitching) driver)
                                .getContextHandles();

                StringBuilder logBuilder = new StringBuilder();

                logBuilder.append(
                                "Available Contexts Before Switch : ").append(contexts);

                for (String context : contexts) {

                        if (context.contains("WEBVIEW")) {

                                ((SupportsContextSwitching) driver)
                                                .context(context);

                                logBuilder.append(
                                                " | Switched To Context : ").append(context);

                                break;
                        }
                }

                logBuilder.append(
                                " | Current Active Context : ").append(
                                                ((SupportsContextSwitching) driver)
                                                                .getContext());

                return logBuilder.toString();
        }

        public void switchToNativeApp() {

                ((SupportsContextSwitching) driver)
                                .context("NATIVE_APP");
        }

        public void navigateBack() {

                driver.navigate().back();
        }

        public void clickOnWebsite() {
                click(
                                websiteButtonAndroid,
                                websiteButtonIOS);

        }

        public boolean webViewScreenDisplayed() {

                return isDisplayed(
                                webViewAndroid,
                                webViewIos);
        }

        // ================================
        // NEW VALIDATIONS FOR FIND SUPPORT SCREEN
        // ================================

        public boolean isWorkingHoursDisplayed() {

                return isDisplayed(
                                workingHoursTextAndroid,
                                workingHoursTextIos);
        }

        public String getWorkingHoursText() {

                return getText(
                                workingHoursTextAndroid,
                                workingHoursTextIos);
        }

        public boolean isCallUaeTollFreeDisplayed() {

                return isDisplayed(
                                callUaeTollFreeAndroid,
                                callUaeTollFreeIos);
        }

        public boolean isCallOutsideUaeTollFreeDisplayed() {

                return isDisplayed(
                                callOutsideUaeTollFreeAndroid,
                                callOutsideUaeTollFreeIos);
        }

        public boolean isChatWithUsDisplayed() {

                return isDisplayed(
                                chatWithUsAndroid,
                                chatWithUsIos);
        }

        public boolean isEmailDisplayed() {

                return isDisplayed(
                                emailAndroid,
                                emailIos);
        }

        public boolean isWebsiteDisplayed() {

                return isDisplayed(
                                websiteButtonAndroid,
                                websiteButtonIOS);
        }

        public boolean isBrowseFaqsCardDisplayed() {

                return isDisplayed(
                                browseFaqsCardAndroid,
                                browseFaqsCardIos);
        }

        public boolean isBrowseFaqsDescriptionDisplayed() {

                return isDisplayed(
                                browseFaqsDescriptionAndroid,
                                browseFaqsDescriptionIos);
        }

        // ================================
        // NEW ACTIONS FOR CONTACT OPTIONS
        // ================================

        public void clickCallUaeTollFree() {

                click(
                                callUaeTollFreeAndroid,
                                callUaeTollFreeIos);
        }

        public void clickCallOutsideUaeTollFree() {

                click(
                                callOutsideUaeTollFreeAndroid,
                                callOutsideUaeTollFreeIos);
        }

        public void clickChatWithUs() {

                click(
                                chatWithUsAndroid,
                                chatWithUsIos);
        }

        public void clickEmail() {

                click(
                                emailAndroid,
                                emailIos);
        }

        public void clickBackButton() {

                click(
                                backButtonAndroid,
                                backButtonIos);
        }

        // ================================
        // VALIDATION HELPERS
        // ================================

        /**
         * Validates that all contact options are displayed on Find Support screen
         * 
         * @return true if all contact options are visible
         */
        public boolean areAllContactOptionsDisplayed() {

                return isCallUaeTollFreeDisplayed() &&
                                isCallOutsideUaeTollFreeDisplayed() &&
                                isChatWithUsDisplayed() &&
                                isEmailDisplayed() &&
                                isWebsiteDisplayed();
        }

        /**
         * Validates that loader is displayed and then disappears
         * 
         * @param timeoutSeconds maximum time to wait for loader to disappear
         * @return true if loader was displayed and then disappeared
         */
        public boolean validateLoaderBehavior(int timeoutSeconds) {

                boolean loaderDisplayed = isLoaderDisplayed();

                if (loaderDisplayed) {
                        return waitForInvisibility(
                                        loaderAndroid,
                                        loaderIos);
                }

                return true; // If loader not displayed, content loaded immediately
        }

        public void scrollToElement(AppiumDriver driver, WebElement element) {
                Map<String, Object> params = new HashMap<>();
                params.put("direction", "down");
                params.put("percent", 0.8);
                // params.put("elementId", ((RemoteWebElement) element).getId());

                driver.executeScript("mobile: scrollGesture", params);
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

        public boolean isCallUaeTollFreeClicked() {

                click(
                                callUaeTollFreeAndroid,
                                callUaeTollFreeIos);
                return true;

        }

        public boolean isCallOutsideUaeTollFreeClicked() {
                
                click(
                                callOutsideUaeTollFreeAndroid,
                                callOutsideUaeTollFreeIos);
                return true;

        }

        public boolean isWebsiteWebViewScreenDisplayed() {

                return isDisplayed(
                                websiteWebViewAndroid,
                                webViewIos);
        }

        public boolean isBuyOnlineDisplayed() {

                return isDisplayed(
                                buyOnlineAndroid,
                                buyOnlineIos);
        }

        public void scrollUpToText(String text) {
                try {
                        driver.findElement(
                                        AppiumBy.androidUIAutomator(
                                                        "new UiScrollable(new UiSelector().scrollable(true))"
                                                                        + ".setAsVerticalList()"
                                                                        + ".scrollBackward()" // scroll up
                                                                        + ".scrollIntoView(new UiSelector().textContains(\""
                                                                        + text + "\"))"));
                        Thread.sleep(2000);
                } catch (Exception e) {
                        System.out.println("Unable to scroll up to text: " + text);
                }
        }

        public void clickOnCall() {

                click(callButtonAndroid, callButtonIOS);
                }

        public void clickOnCallOutSideUAE() {
                // TODO Auto-generated method stub
                click(callOutSideButtonAndroid, callOutSideButtonIOS);
                }

        public boolean isAlertDisplayed() {
           return isDisplayed(callUAEalertAndroid, callUAEalertIOS);
        }

        public boolean isCallButtonDisplayed() {
               return  isDisplayed(callUAEButtonAndroid, callUAEButtonIOS);
            // TODO Auto-generated method stub
           
        }

        public boolean alertofCallOutSideUAEIsDisplayed() {
                // TODO Auto-generated method stub
                return isDisplayed(callOutsideUAEalertAndroid, callOutsideUAEalertIOS);
        }

        public boolean callOutsideUAEButtonisDisplayed() {
                 return  isDisplayed(callOutSideUAEButtonAndroid, callOutsideUAEButtonIOS);
            // TODO Auto-generated method stub
        }
        public void scrollToTextUniversal(String text) {

        String platform = driver.getCapabilities().getPlatformName().name();
    try {
        
        if (platform.equalsIgnoreCase("Android")) {
            // Android: UiScrollable
            driver.findElement(
                AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))"
                    + ".scrollIntoView(new UiSelector().textContains(\"" + text + "\"))")
            );
        } else if (platform.equalsIgnoreCase("iOS")) {
            // iOS: mobile scroll with predicate
            Map<String, Object> args = new HashMap<>();
            args.put("direction", "down");
            args.put("predicateString", "label CONTAINS '" + text + "'");
            driver.executeScript("mobile: scroll", args);
        }
    } catch (Exception e) {
        System.out.println("Unable to scroll to text: " + text);
    }
}
        }

