package framework.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.AppiumBy;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import framework.base.BasePage;

public class HomePage extends BasePage {

        public HomePage(AppiumDriver driver) {
                super(driver);
        }

        // ================================
        // ANDROID LOCATORS
        // ================================

        private By androidScreenTitle = AppiumBy
                        .xpath("//android.view.ViewGroup[@content-desc=\"Header center content\"]");

        private By androidMotorQuoteButton = AppiumBy.xpath("//android.widget.TextView[@text=\"GET A MOTOR QUOTE\"]");

        private By androidSukoonCustomerButton = AppiumBy
                        .xpath("//android.widget.Button[@content-desc=\"I am a Sukoon customer\"]");

        private By androidSukoonCustomerButtontext = AppiumBy.xpath(
                        "//android.widget.TextView[@resource-id='customer-type-selection-buttons-sukoon-customer-text']");

        private By androidNotCustomerButton = AppiumBy
                        .xpath("//android.widget.Button[@content-desc=\"I am not yet a customer\"]");

        private By androidNotCustomerButtontext = AppiumBy.xpath(
                        "//android.widget.TextView[@resource-id=\"customer-type-selection-buttons-non-sukoon-customer-text\"]");

        private By androidQuickLink1 = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Roadside Assistance\"]");

        private By androidQuickLink2 = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Medical Emergency\"]");

        private By androidQuickLink3 = AppiumBy
                        .xpath("//android.widget.TextView[@resource-id=\"quick-footer-link-2-text\"]");

        private By androidQuickLink4 = AppiumBy
                        .xpath("//android.widget.TextView[@resource-id=\"quick-footer-link-3-text\"]");

        // ================================
        // IOS LOCATORS
        // ================================

        private By iosScreenTitle = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"Header center content\"]");

        private By iosMotorQuoteButton = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name='GET A MOTOR QUOTE'])[2]");

        private By iosSukoonCustomerButton = AppiumBy.iOSNsPredicateString(
                        "type == 'XCUIElementTypeStaticText' AND label == 'I AM A SUKOON CUSTOMER'");

        private By iosNotCustomerButton = AppiumBy.iOSNsPredicateString(
                        "type == 'XCUIElementTypeStaticText' AND label == 'I AM NOT YET A CUSTOMER'");

        private By iosQuickLink1 = AppiumBy
                        .xpath("//XCUIElementTypeButton[@name=\"quick-footer-card-roadside-assistance\"]");

        private By iosQuickLink2 = AppiumBy
                        .xpath("//XCUIElementTypeButton[@name=\"quick-footer-card-medical-emergency\"]");

        private By iosQuickLink3 = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"quick-footer-card-find-support\"]");

        private By iosQuickLink4 = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"quick-footer-card-find-branch\"]");

        // ================================
        // VALIDATIONS
        // ================================

        public boolean isScreenTitleDisplayed() {
                return isDisplayed(androidScreenTitle, iosScreenTitle);
        }

        public boolean isMotorQuoteButtonDisplayed() {
                return isDisplayed(androidMotorQuoteButton, iosMotorQuoteButton);
        }

        public String getMotorQuoteButtonText() {
                return getText(androidMotorQuoteButton, iosMotorQuoteButton);
        }

        public boolean isSukoonCustomerButtonDisplayed() {
                return isDisplayed(androidSukoonCustomerButton, iosSukoonCustomerButton);
        }

        public String getSukoonCustomerButtonText() {
                return getText(androidSukoonCustomerButtontext, iosSukoonCustomerButton);
        }

        public boolean isNotCustomerButtonDisplayed() {
                return isDisplayed(androidNotCustomerButton, iosNotCustomerButton);
        }

        public String getNotCustomerButtonText() {
                return getText(androidNotCustomerButtontext, iosNotCustomerButton);
        }

        public boolean areQuickLinksDisplayed() {
                return isDisplayed(androidQuickLink1, iosQuickLink1) &&
                                isDisplayed(androidQuickLink2, iosQuickLink2) &&
                                isDisplayed(androidQuickLink3, iosQuickLink3) &&
                                isDisplayed(androidQuickLink4, iosQuickLink4);
        }

        public List<String> getQuickLinksText() {

                List<String> quickLinks = new ArrayList<>();

                String platform = System.getProperty("platform");

                if (platform.equalsIgnoreCase("android")) {

                        quickLinks.add(find(androidQuickLink1, iosQuickLink1)
                                        .getAttribute("content-desc").replaceAll("\\s+", " ").trim());

                        quickLinks.add(find(androidQuickLink2, iosQuickLink2)
                                        .getAttribute("content-desc").replaceAll("\\s+", " ").trim());

                        quickLinks.add(getText(androidQuickLink3, iosQuickLink3).replaceAll("\\s+", " ").trim());

                        quickLinks.add(getText(androidQuickLink4, iosQuickLink4).replaceAll("\\s+", " ").trim());

                } else {

                        quickLinks.add(find(androidQuickLink1, iosQuickLink1)
                                        .getAttribute("label").replaceAll("\\s+", " ").trim());

                        quickLinks.add(find(androidQuickLink2, iosQuickLink2)
                                        .getAttribute("label").replaceAll("\\s+", " ").trim());

                        quickLinks.add(find(androidQuickLink3, iosQuickLink3)
                                        .getAttribute("label").replaceAll("\\s+", " ").trim());

                        quickLinks.add(find(androidQuickLink4, iosQuickLink4)
                                        .getAttribute("label").replaceAll("\\s+", " ").trim());
                }

                return quickLinks;
        }

       
        public int getQuickLinksCount() {
                int count = 0;
                if (isDisplayed(androidQuickLink1, iosQuickLink1))
                        count++;
                if (isDisplayed(androidQuickLink2, iosQuickLink2))
                        count++;
                if (isDisplayed(androidQuickLink3, iosQuickLink3))
                        count++;
                if (isDisplayed(androidQuickLink4, iosQuickLink4))
                        count++;
                return count;
        }

        // ================================
        // ACTIONS
        // ================================

        public void clickMotorQuote() {
                click(androidMotorQuoteButton, iosMotorQuoteButton);
        }

        public void clickSukoonCustomer() {
                click(androidSukoonCustomerButton, iosSukoonCustomerButton);
        }

        public void clickNotCustomer() {
                click(androidNotCustomerButton, iosNotCustomerButton);
        }

        public String getScreenTitle() {
                return getText(androidScreenTitle, iosScreenTitle);
        }
}