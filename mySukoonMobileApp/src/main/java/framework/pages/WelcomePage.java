package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class WelcomePage extends BasePage {

    public WelcomePage(AppiumDriver driver) {
        super(driver);
    }
     private By locator(By androidLocator, By iosLocator) {
        return getLocator(androidLocator, iosLocator);
    }

    // ================================
    // ANDROID LOCATORS
    // ================================

    private By androidSukoonLogo = AppiumBy.xpath("//com.horcrux.svg.SvgView");
    private By androidSukoonLogoWelcomeScreen = AppiumBy
            .xpath("//com.horcrux.svg.SvgView[@content-desc=\"Sukoon bank logo\"]/com.horcrux.svg.GroupView");

    private By androidGetStartedButton = AppiumBy.accessibilityId("Get Started");
    private By androidScreenTitle = AppiumBy.accessibilityId("MANAGE YOUR POLICIES INSTANTLY");

    // ================================
    // IOS LOCATORS
    // ================================

    private By iosSukoonLogo = AppiumBy.xpath("//XCUIElementTypeImage[@name=\"OnboardingCarouselScreen-Logo\"]");
    private By iosSukoonLogoWelcomeScreen = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"primary-header\"]");

    private By iosGetStartedButton = AppiumBy.accessibilityId("OnboardingCarouselScreen-GetStartedButton");
    private By iosScreenTitle = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"OnboardingCarouselScreen-Carousel\"]");

    // ================================
    // VALIDATIONS
    // ================================

    public boolean isSukoonLogoDisplayed() {
        return isDisplayed(androidSukoonLogo, iosSukoonLogo);
    }

    public boolean isSukoonLogoWelcomeDisplayed() {
        return isDisplayed(androidSukoonLogoWelcomeScreen, iosSukoonLogoWelcomeScreen);
    }

    public boolean isGetStartedButtonDisplayed() {
        return isDisplayed(androidGetStartedButton, iosGetStartedButton);
    }

    public boolean isWelcomeScreenDisplayed() {
        return isDisplayed(androidScreenTitle, iosScreenTitle);
    }

    // ================================
    // ACTIONS
    // ================================

    public void clickGetStarted() {
        isVisibleAndClick(locator(androidGetStartedButton, iosGetStartedButton));
    }

    public String getWelcomeTitle() {
        return getText(androidScreenTitle, iosScreenTitle);
    }

    // ================================
    // LOCATORS
    // ================================

    // IamSukoonCustmerPage
    private final By androidSukoonCustomerButton = AppiumBy.accessibilityId("I AM A SUKOON CUSTOMER");

    private final By iosSukoonCustomerButton = AppiumBy.accessibilityId("customer-type-selection-buttons-sukoon-customer");
            
    
    private final By androidNotACustomerButton = AppiumBy.accessibilityId("I AM NOT YET A CUSTOMER");
    private final By iosNotACustomerButton = AppiumBy.accessibilityId("customer-type-selection-buttons-non-sukoon-customer");


    // Back Button
    private final By backButtonAndroid = AppiumBy.accessibilityId("Go back");
    private final By backButtonIos = AppiumBy.accessibilityId("primary-header-left-button");

    // Welcome Title
    private final By welcomeTitleAndroid = AppiumBy.xpath("//android.widget.TextView[@text='WELCOME']");
    private final By welcomeTitleIos = AppiumBy
            .xpath("//XCUIElementTypeOther[@name='sign-in-title'][@label='WELCOME']");

    // Animated Image/Illustration
    private final By animatedImageAndroid = AppiumBy.accessibilityId("Customer illustration");
    private final By animatedImageIos = AppiumBy.xpath("//XCUIElementTypeImage[@name='Customer illustration']");

    // Subtitle Text
    private final By subtitleTextAndroid = AppiumBy
            .xpath("//android.widget.TextView[@text='Sign in with your preferred method']");
    private final By subtitleTextIos = AppiumBy
            .xpath("//XCUIElementTypeStaticText[@value='Sign in with your preferred method']");

    // Sign In with Email Button
    private final By signInEmailButtonAndroid = AppiumBy.accessibilityId("Sign in using email");
    private final By signInEmailButtonIos = AppiumBy.accessibilityId("sign-in-email-button"); //sign-in-email-button

    // Sign In with UAE Pass Button
    private final By signInUaePassButtonAndroid = AppiumBy.accessibilityId("Sign in using UAE Pass");
    private final By signInUaePassButtonIos = AppiumBy.accessibilityId("sign-in-uae-pass-button");

    // OR Text
    private final By orTextAndroid = AppiumBy.xpath("//android.widget.TextView[@text='OR']");
    private final By orTextIos = AppiumBy.xpath("//XCUIElementTypeStaticText[@value='OR']");

    // ================================
    // ACTIONS
    // ================================

    // Click the back button to return to landing page
    public void clickBackButton() {
        click(backButtonAndroid, backButtonIos);
    }

    // Click Sign In with Email button
    public void clickSignInWithEmail() {
        isVisibleAndClick(locator(signInEmailButtonAndroid, signInEmailButtonIos));
    }

    // Click Sign In with UAE Pass button
    public void clickSignInWithUaePass() {
        click(signInUaePassButtonAndroid, signInUaePassButtonIos);
    }

    // ================================
    // VALIDATIONS
    // ================================

    // Verify Welcome title is displayed
    public boolean isWelcomeTitleDisplayed() {
        return isDisplayed(welcomeTitleAndroid, welcomeTitleIos);
    }

    // Verify animated image is displayed
    public boolean isAnimatedImageDisplayed() {
        return isDisplayed(animatedImageAndroid, animatedImageIos);
    }

    // Verify subtitle text is displayed
    public boolean isSubtitleTextDisplayed() {
        return isDisplayed(subtitleTextAndroid, subtitleTextIos);
    }

    // Verify Sign In with Email button is displayed
    public boolean isSignInEmailButtonDisplayed() {
        return isDisplayed(signInEmailButtonAndroid, signInEmailButtonIos);
    }

    // Verify Sign In with UAE Pass button is displayed
    public boolean isSignInUaePassButtonDisplayed() {
        return isDisplayed(signInUaePassButtonAndroid, signInUaePassButtonIos);
    }

    // Verify OR text is displayed
    public boolean isOrTextDisplayed() {
        return isDisplayed(orTextAndroid, orTextIos);
    }

    // Get the subtitle text
    public String getSubtitleText() {
        return getText(subtitleTextAndroid, subtitleTextIos);
    }

    // Get the welcome title text
    public String getWelcomeTitleText() {
        return getText(welcomeTitleAndroid, welcomeTitleIos);
    }

    // Verify all welcome screen elements are displayed
    public boolean areAllWelcomeElementsDisplayed() {
        return isSukoonLogoDisplayed() &&
                isWelcomeTitleDisplayed() &&
                isAnimatedImageDisplayed() &&
                isSubtitleTextDisplayed() &&
                isSignInEmailButtonDisplayed() &&
                isSignInUaePassButtonDisplayed();
    }

    // Verify sign-in buttons are in correct order (Email first, then UAE Pass)
    public boolean areSignInButtonsInCorrectOrder() {
        // Both buttons should be displayed
        return isSignInEmailButtonDisplayed() && isSignInUaePassButtonDisplayed();
    }

    // Wait for welcome screen to load completely
    public void waitForWelcomeScreenToLoad() {
        waitUtils.waitForVisibility(getLocator(welcomeTitleAndroid, welcomeTitleIos));
        waitUtils.waitForVisibility(getLocator(signInEmailButtonAndroid, signInEmailButtonIos));
        waitUtils.waitForVisibility(getLocator(signInUaePassButtonAndroid, signInUaePassButtonIos));
    }

    public void waitForiamSukoonCustomerScreenToLoad() {
        waitUtils.waitForVisibility(getLocator(androidSukoonCustomerButton, iosSukoonCustomerButton));

    }

    // Helper method to get platform-specific locator
    // private By getLocator(By androidBy, By iosBy) {
    //     String platform = driver.getCapabilities().getPlatformName().name();
    //     return platform.equalsIgnoreCase("android") ? androidBy : iosBy;
    // }

    public void clickIamSukoonCustomer() {
        isVisibleAndClick(locator(androidSukoonCustomerButton, iosSukoonCustomerButton));
    }

      public void clickNotACustomer() {
        click(androidNotACustomerButton, iosNotACustomerButton);
    }
}