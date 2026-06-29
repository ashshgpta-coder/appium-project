package framework.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.AppiumBy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.By;
import com.fasterxml.jackson.databind.JsonNode;
import framework.base.BasePage;

public class HomePage extends BasePage {

        public HomePage(AppiumDriver driver) {
                super(driver);
        }

        // ================================
        // ANDROID LOCATORS
        // ================================

        private By androidLandingScreenFirstCarousalTitle = AppiumBy.accessibilityId("MANAGE YOUR POLICIES INSTANTLY");

        private By androidGetStartedButton = AppiumBy.accessibilityId("Get Started");

        private By androidSukoonLogo = AppiumBy.xpath("//com.horcrux.svg.SvgView");

        private By androidSukoonLogoWelcomeScreen = AppiumBy.accessibilityId("Header center content");

        private By androidScreenTitle = AppiumBy
                        .xpath("//android.widget.TextView[@resource-id=\"ProductCatalogScreen-main-title\"]");

        private By androidMotorQuoteButton = AppiumBy.accessibilityId("Get a Motor Quote");

        private By androidMotorQuoteButtonText = AppiumBy.xpath("//android.widget.TextView[@text='GET A MOTOR QUOTE']");

        private By androidSukoonCustomerButton = AppiumBy.accessibilityId("I am a Sukoon customer");

        private By androidSukoonCustomerButtontext = AppiumBy
                        .xpath("//android.widget.TextView[@text='I AM A SUKOON CUSTOMER']");

        private By androidNotCustomerButton = AppiumBy.accessibilityId("I am not yet a customer");

        private By androidNotCustomerButtontext = AppiumBy
                        .xpath("//android.widget.TextView[@text='I AM NOT YET A CUSTOMER']");

        // private By androidQuickLink1 = AppiumBy.accessibilityId("Roadside\nAssistance");
        // private By androidQuickLink2 = AppiumBy.accessibilityId("Medical\nEmergency");
        // private By androidQuickLink3 = AppiumBy.accessibilityId("Find\nsupport");
        // private By androidQuickLink4 = AppiumBy.accessibilityId("Find a\nbranch");

        private By androidQuickLink1 = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"quick-footer-card-roadside-assistance\")");
        private By androidQuickLink2 = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"quick-footer-card-medical-emergency\")");
        private By androidQuickLink3 = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"quick-footer-card-find-support\")");
        private By androidQuickLink4 = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"quick-footer-card-find-branch\")");

        private final By backButtonAndroid = AppiumBy.accessibilityId("Go back");

        private final By welcomeTitleAndroid = AppiumBy.xpath("//android.widget.TextView[@text='WELCOME']");

        private final By signInEmailButtonAndroid = AppiumBy.accessibilityId("Sign in using email");

        private final By signInUaePassButtonAndroid = AppiumBy.accessibilityId("Sign in using UAE Pass");

        private final By animatedImageAndroid = AppiumBy.xpath("//com.horcrux.svg.SvgView");

        // ================================
        // IOS LOCATORS
        // ================================

        private By iosScreenTitle = AppiumBy.accessibilityId("START YOUR JOURNEY WITH SUKOON");

        private By iosMotorQuoteButton = AppiumBy.accessibilityId("get-motor-quote-card");
        private By iosMotorQuoteButtonText = AppiumBy.name("GET A MOTOR QUOTE");

        private By iosSukoonCustomerButton = AppiumBy.accessibilityId("customer-type-selection-buttons-sukoon-customer");
        private By iosSukoonCustomerButtonText = AppiumBy.accessibilityId("I AM A SUKOON CUSTOMER");

        private By iosNotCustomerButton = AppiumBy.accessibilityId("customer-type-selection-buttons-non-sukoon-customer");
        private By iosNotCustomerButtonText = AppiumBy.accessibilityId("I AM NOT YET A CUSTOMER");

        private By iosQuickLink1 = AppiumBy.accessibilityId("quick-footer-card-roadside-assistance");
        private By iosQuickLink2 = AppiumBy.accessibilityId("quick-footer-card-medical-emergency");
        private By iosQuickLink3 = AppiumBy.accessibilityId("quick-footer-card-find-support");
        private By iosQuickLink4 = AppiumBy.accessibilityId("quick-footer-card-find-branch");

        private final By backButtonIos = AppiumBy.accessibilityId("primary-header-left-button");

        private By welcomeTitleIos = AppiumBy.iOSNsPredicateString("label == 'WELCOME'");

        private By signInEmailButtonIos = AppiumBy.accessibilityId("sign-in-email-button");
        private By signInUaePassButtonIos = AppiumBy.accessibilityId("sign-in-uae-pass-button");

        private final By animatedImageIos = AppiumBy.xpath("//XCUIElementTypeImage[@name='Customer illustration']");

        private By iosSukoonLogoWelcomeScreen = AppiumBy.accessibilityId("primary-header");

        private By iosGetStartedButton = AppiumBy.accessibilityId("OnboardingCarouselScreen-GetStartedButton");

        private By iosSukoonLogo = AppiumBy.accessibilityId("OnboardingCarouselScreen-Logo");

        private By iosLandingScreenFirstCarousalTitle = AppiumBy.accessibilityId("OnboardingCarouselScreen-Carousel");

        // ================================
        // VALIDATIONS
        // ================================

        // public boolean isScreenTitleDisplayed_NotaCustomer() {
        // return isDisplayed(androidScreenTitle, iosScreenTitle);
        // }

        public boolean isMotorQuoteButtonDisplayed() {
                return isDisplayed(androidMotorQuoteButton, iosMotorQuoteButton);
        }

        public String getMotorQuoteButtonText() {

                String platform = System.getProperty("platform");

                if (platform.equalsIgnoreCase("android")) {

                        return getText(androidMotorQuoteButtonText,iosMotorQuoteButtonText);

                } else {

                        return find(androidMotorQuoteButton,iosMotorQuoteButton).getAttribute("label").toUpperCase().trim();
                }
        }

        public boolean isSukoonCustomerButtonDisplayed() {
                return isDisplayed(androidSukoonCustomerButton, iosSukoonCustomerButton);
        }

        public String getSukoonCustomerButtonText() {
                return getText(androidSukoonCustomerButtontext, iosSukoonCustomerButtonText);
        }

        public boolean isNotCustomerButtonDisplayed() {
                return isDisplayed(androidNotCustomerButton, iosNotCustomerButton);
        }

        public String getNotCustomerButtonText() {
                return getText(androidNotCustomerButtontext, iosNotCustomerButtonText);
        }

        public boolean isLandingScreenDisplayed() {
                return isDisplayed(androidLandingScreenFirstCarousalTitle, iosLandingScreenFirstCarousalTitle);
        }

        public boolean isSukoonLogoDisplayed() {
                return isDisplayed(androidSukoonLogo, iosSukoonLogo);
        }

        public boolean isGetStartedButtonDisplayed() {
                return isDisplayed(androidGetStartedButton, iosGetStartedButton);
        }

        public boolean isSukoonLogoWelcomeDisplayed() {

                try {

                        String platform = driver.getCapabilities().getPlatformName().toString();

                        By locator;

                        if (platform.equalsIgnoreCase("android")) {

                                locator = androidSukoonLogoWelcomeScreen;

                        } else {

                                locator = iosSukoonLogoWelcomeScreen;
                        }

                        waitUtils.waitForVisibility(locator);

                        return driver.findElement(locator).isDisplayed();

                } catch (Exception e) {

                        System.out.println("Logo not displayed: " + e.getMessage());

                        return false;
                }
        }

        // Verify animated image is displayed
        public boolean isAnimatedImageDisplayed() {
                return isDisplayed(animatedImageAndroid, animatedImageIos);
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

                        quickLinks.add(find(androidQuickLink1, iosQuickLink1).getAttribute("content-desc").replaceAll("\\s+", " ").trim());
                        quickLinks.add(find(androidQuickLink2, iosQuickLink2).getAttribute("content-desc").replaceAll("\\s+", " ").trim());
                        quickLinks.add(find(androidQuickLink3, iosQuickLink3).getAttribute("content-desc").replaceAll("\\s+", " ").trim());
                        quickLinks.add(find(androidQuickLink4, iosQuickLink4).getAttribute("content-desc").replaceAll("\\s+", " ").trim());

                } else {

                        quickLinks.add(find(androidQuickLink1, iosQuickLink1).getAttribute("label").replaceAll("\\s+", " ").trim());
                        quickLinks.add(find(androidQuickLink2, iosQuickLink2).getAttribute("label").replaceAll("\\s+", " ").trim());
                        quickLinks.add(find(androidQuickLink3, iosQuickLink3).getAttribute("label").replaceAll("\\s+", " ").trim());
                        quickLinks.add(find(androidQuickLink4, iosQuickLink4).getAttribute("label").replaceAll("\\s+", " ").trim());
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

        public boolean isCarouselDisplayed() {

                try {
                        return isDisplayed(androidLandingScreenFirstCarousalTitle, iosLandingScreenFirstCarousalTitle);

                } catch (Exception e) {

                        return false;
                }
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

        public void clickGetStarted() {
                click(androidGetStartedButton, iosGetStartedButton);
        }

        public void waitForExploreProductScreenToLoad() {
                waitUtils.waitForVisibility(getLocator(androidScreenTitle, iosScreenTitle));
        }

        // Wait for welcome screen to load completely
        public void waitForWelcomeScreenToLoad() {
                waitUtils.waitForVisibility(getLocator(welcomeTitleAndroid, welcomeTitleIos));
                waitUtils.waitForVisibility(getLocator(signInEmailButtonAndroid, signInEmailButtonIos));
                waitUtils.waitForVisibility(getLocator(signInUaePassButtonAndroid, signInUaePassButtonIos));
        }

        // Helper method to get platform-specific locator
        // private By getLocator(By androidBy, By iosBy) {
        //         String platform = driver.getCapabilities().getPlatformName().name();
        //         return platform.equalsIgnoreCase("android") ? androidBy : iosBy;
        // }

        // Click the back button to return to landing page
        public void clickBackButton() {
                click(backButtonAndroid, backButtonIos);
        }

        public void waitForiamSukoonCustomerScreenToLoad() {
                waitUtils.waitForVisibility(getLocator(androidSukoonCustomerButton, iosSukoonCustomerButton));

        }

        public String getLandingScreenTitle() {
                return getText(androidScreenTitle, iosScreenTitle);
        }
        

        public List<String> getExpectedQuickLinks(JsonNode testData) {

                return Arrays.asList(
                                testData.get("home").get("quickLinks").get("link1").asText(),
                                testData.get("home").get("quickLinks").get("link2").asText(),
                                testData.get("home").get("quickLinks").get("link3").asText(),
                                testData.get("home").get("quickLinks").get("link4").asText());
        }

}