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
}