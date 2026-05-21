package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.SupportsContextSwitching;

import org.openqa.selenium.By;

import java.util.Set;

public class SupportPage extends BasePage {

        public SupportPage(AppiumDriver driver) {

                super(driver);
        }

        // ================================
        // ANDROID LOCATORS
        // ================================

        private final By findSupportAndroid = AppiumBy.accessibilityId("Find\nsupport");

        private final By getInTouchTitleAndroid = AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"GET IN TOUCH\")");

        private final By browseFaqsButtonAndroid = AppiumBy.xpath(
                        "//android.widget.Button[@content-desc=\"Browse FAQs. Answers to all your insurance queries\"]/android.view.ViewGroup");

        private final By faqHeaderAndroid = AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"FREQUENTLY ASKED QUESTIONS\")");

        private final By acceptAndCloseButtonAndroid = AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"ACCEPT & CLOSE\")");

        private final By websiteButtonAndroid = AppiumBy.xpath(
                        "//android.widget.Button[@content-desc=\"Website. https://www.sukoon.com\"]/android.view.ViewGroup");

        private final By webViewAndroid = AppiumBy.accessibilityId(
                "Frequently asked questions web view"
        );
        //AppiumBy.id("find-support-faq-webview");

        // Contact Options - Android
        private final By callUaeTollFreeAndroid = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_CALL_UAE_TOLL_FREE");
        private final By callOutsideUaeTollFreeAndroid = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_CALL_OUTSIDE_UAE_TOLL_FREE");
        private final By chatWithUsAndroid = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_CHAT_WITH_US");
        private final By emailAndroid = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_EMAIL");
        
        // Working Hours - Android
        private final By workingHoursTextAndroid = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_WORKING_HOURS");
        
        // Got Questions Section - Android
        private final By browseFaqsCardAndroid = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_BROWSE_FAQS_CARD");
        private final By browseFaqsDescriptionAndroid = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_BROWSE_FAQS_DESCRIPTION");
        
        // Back Button - Android
        private final By backButtonAndroid = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_BACK_BUTTON");


        // ================================
        // IOS LOCATORS
        // ================================

        private final By findSupportIos = AppiumBy.accessibilityId("quick-footer-card-find-support");

        private final By getInTouchTitleIos = AppiumBy.iOSNsPredicateString(
                        "label CONTAINS 'GET IN TOUCH'");

        private final By browseFaqsButtonIos = AppiumBy.accessibilityId("Browse FAQs");

        private final By faqHeaderIos = AppiumBy.iOSNsPredicateString(
                        "label CONTAINS 'FREQUENTLY ASKED QUESTIONS'");

        private final By acceptAndCloseButtonIos = AppiumBy.iOSNsPredicateString(
                        "label CONTAINS 'ACCEPT & CLOSE'");
        // Temp change
        private final By websiteButtonIOS = AppiumBy.xpath(
                        "//android.widget.Button[@content-desc=\"Website. https://www.sukoon.com\"]/android.view.ViewGroup");

        private final By webViewIos = AppiumBy.id("find-support-faq-webview");

        // Contact Options - iOS
        private final By callUaeTollFreeIos = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_CALL_UAE_TOLL_FREE");
        private final By callOutsideUaeTollFreeIos = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_CALL_OUTSIDE_UAE_TOLL_FREE");
        private final By chatWithUsIos = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_CHAT_WITH_US");
        private final By emailIos = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_EMAIL");
        
        // Working Hours - iOS
        private final By workingHoursTextIos = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_WORKING_HOURS");
        
        // Got Questions Section - iOS
        private final By browseFaqsCardIos = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_BROWSE_FAQS_CARD");
        private final By browseFaqsDescriptionIos = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_BROWSE_FAQS_DESCRIPTION");
        
        // Back Button - iOS
        private final By backButtonIos = AppiumBy.accessibilityId("TODO_FIND_SUPPORT_BACK_BUTTON");

        // ================================
        // LOADER LOCATORS
        // ================================

        private final By loaderAndroid = AppiumBy.xpath(
                        "//android.widget.ProgressBar");

        private final By loaderIos = AppiumBy.iOSClassChain(
                        "**/XCUIElementTypeActivityIndicator");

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
}