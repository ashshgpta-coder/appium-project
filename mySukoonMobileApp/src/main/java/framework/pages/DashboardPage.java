package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class DashboardPage extends BasePage {

    private static final int MAX_SCROLL_ATTEMPTS = 6;

    public DashboardPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS
    // ================================
    
    private final By androidDashboardHomeTab = AppiumBy.accessibilityId("Home");
    private final By androidhealthPolicyBanner = AppiumBy.androidUIAutomator("new UiSelector().text(\"Link Health Policy\")");
    private final By androidmotorPolicyBanner = AppiumBy.androidUIAutomator("new UiSelector().text(\"Link Motor Policy\")");
    private final By androidgoSaverPolicyBanner = AppiumBy.androidUIAutomator("new UiSelector().text(\"Link Go Saver Plan\")");
    private final By androidLegalTermsOfUse = AppiumBy.accessibilityId("Legal Terms Of Use");
    private final By androidallPolicy_TC_BackButton = AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");
    private final By androidpromotionalBanner = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(1)");
    private final By androidexploreProductViewAllButton = AppiumBy.accessibilityId("View all");
    private final By androidExploreProductGoBackButton = AppiumBy.accessibilityId("Go back");
    private final By androidmotorcomprehensiveCard = AppiumBy.androidUIAutomator("new UiSelector().text(\"Motor Comprehensive\").instance(0)");
    private final By androidtraveleasyCard = AppiumBy.androidUIAutomator("new UiSelector().text(\"Tavel Easy\")");
    private final By androidhomeumbrellaCard = AppiumBy.androidUIAutomator("new UiSelector().text(\"Home Umbrella\")");
    private final By androidroadSideAssistanceCard = AppiumBy.accessibilityId("Call Roadside Assistance");
    private final By androidroadsideAssistancetitle = AppiumBy.accessibilityId("Roadside Assistance");
    private final By androidRoadSideAssistanceBackButton = AppiumBy.androidUIAutomator("new UiSelector().className(\"com.horcrux.svg.SvgView\").instance(14)");
    private final By androidUaeButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"roadside-assistance-bottom-sheet-uae-button\")");
    private final By androidOutsideUaeButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"roadside-assistance-bottom-sheet-outside-uae-button\")");
    private final By androidhealthOnboardingVideoCard = AppiumBy.accessibilityId("Health Onboarding Video");
    //private final By androidgetMotorQuoteButton = AppiumBy.androidUIAutomator("new UiSelector().text(\"Get a Motor Quote\")");
    private final By androidgetMotorQuoteButton = AppiumBy.accessibilityId("Get a Motor Quote");
    private final By androidLetGetStartedHeading = AppiumBy.androidUIAutomator("new UiSelector().text(\"LET'S GET STARTED\")");
    private final By androidGetMotorQuoteBackButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"motor-quote-intro-back-button\")");
    private final By androidLinkedHealthPolicy = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"health-policies-accordion-tile-0\")");
    private final By androidLinkedPolicy_TC_BackButton = AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");
    private final By androidLinkedMotorPolicy = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"motor-policies-accordion-tile-0\")");
    private final By androidLinkedGoSaverPolicy = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"go-saver-policy-item\")");
    private final By androidGetMotorQuoteTab = AppiumBy.accessibilityId("Get a Motor Quote");
    private final By androidSupportTab = AppiumBy.accessibilityId("Support");
    private final By androidLogoutButton = AppiumBy.accessibilityId("LOGOUT");
    private final By iosLogoutButton = AppiumBy.accessibilityId("logout-button");

    // ================================
    // IOS LOCATORS
    // ================================
    private final By iosDashboardHomeTab = AppiumBy.accessibilityId("Welcome");
    private final By ioshealthPolicyBanner = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"options-health-insurance\"`]/XCUIElementTypeOther");
    private final By iosmotorPolicyBanner = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"options-motor-policy\"`]/XCUIElementTypeOther");
    private final By iosgoSaverPolicyBanner = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"options-go-saver\"`]/XCUIElementTypeOther");
    private final By iosLegalTermsOfUse = AppiumBy.accessibilityId("Legal Terms Of Use");
    private final By iosallPolicy_TC_BackButton = AppiumBy.accessibilityId("legal-terms-manager-bottom-sheet-close-button");
    private final By iospromotionalBanner = AppiumBy.accessibilityId("promo-carousel-item-0");
    private final By iosexploreProductViewAllButton = AppiumBy.accessibilityId("explore-products-action");
    private final By iosExploreProductGoBackButton = AppiumBy.accessibilityId("primary-header-left-button");
    private final By iosmotorcomprehensiveCard = AppiumBy.accessibilityId("explore-products-item-0");
    private final By iostraveleasyCard = AppiumBy.accessibilityId("explore-products-item-1");
    private final By ioshomeumbrellaCard = AppiumBy.accessibilityId("explore-products-item-2");
    private final By iosroadSideAssistanceCard = AppiumBy.accessibilityId("Call Roadside Assistance");
    private final By iosroadsideAssistancetitle = AppiumBy.accessibilityId("Roadside Assistance");
    private final By iosRoadSideAssistanceBackButton = AppiumBy.accessibilityId("roadside-assistance-bottom-sheet-close-button");
    private final By iosUaeButton = AppiumBy.accessibilityId("roadside-assistance-bottom-sheet-uae-button");
    private final By iosOutsideUaeButton = AppiumBy.accessibilityId("roadside-assistance-bottom-sheet-outside-uae-button");
    private final By ioshealthOnboardingVideoCard = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"quick-link-card\" and @label=\"Health Onboarding Video\"]");
    private final By iosgetMotorQuoteButton = AppiumBy.accessibilityId("get-motor-quote-card");
    private final By iosLetGetStartedHeading = AppiumBy.accessibilityId("LET'S GET STARTED");
    private final By iosGetMotorQuoteBackButton = AppiumBy.accessibilityId("motor-quote-intro-back-button");
    private final By iosLinkedHealthPolicy = AppiumBy.accessibilityId("health-policies-accordion-tile-0");
    private final By iosLinkedPolicy_TC_BackButton = AppiumBy.accessibilityId("legal-terms-manager-bottom-sheet-close-button");
    private final By iosLinkedMotorPolicy = AppiumBy.accessibilityId("motor-policies-accordion-tile-0");
    private final By iosLinkedGoSaverPolicy = AppiumBy.accessibilityId("go-saver-policy-item");
    private final By iosGetMotorQuoteTab = AppiumBy.accessibilityId("get-motor-quote-card");
    private final By iosSupportTab = AppiumBy.accessibilityId("Support");


    public void waitForDashboardToLoad() {
        waitForVisibility(androidgetMotorQuoteButton, iosgetMotorQuoteButton);
    }

     public boolean isDashboardDisplayed() {
        return isDisplayed(androidDashboardHomeTab, iosDashboardHomeTab);
    }

    public boolean isLegalTermsOfUseDisplayed() {
        return isDisplayed(androidLegalTermsOfUse, iosLegalTermsOfUse);
    }

    public boolean isMotorComprehensiveCardDisplayed() {
        return isDisplayed(androidmotorcomprehensiveCard, iosmotorcomprehensiveCard);
    }

    public boolean isTravelEasyCardDsiplayed() {
        return isDisplayed(androidtraveleasyCard, iostraveleasyCard);
    }

    public boolean isandroidHomeUmbrellaCardDisplayed() {
        return isDisplayed(androidhomeumbrellaCard, ioshomeumbrellaCard);
    }

    public boolean isRoadSideAssistanceTitleDisplayed() {
        return isDisplayed(androidroadsideAssistancetitle, iosroadsideAssistancetitle);
    }

    public boolean isUaeButtonDisplayed() {
        return isDisplayed(androidUaeButton, iosUaeButton);
    }

    public boolean isOutsideUaeButtonDisplayed() {
        return isDisplayed(androidOutsideUaeButton, iosOutsideUaeButton);
    }

    public boolean isGetMotorQuoteTitleDisplayed() {
        return isDisplayed(androidLetGetStartedHeading, iosLetGetStartedHeading);
    }

    public boolean isHealthPolicyLinked() {
        return isDisplayed(androidLinkedHealthPolicy, iosLinkedHealthPolicy);
    }

    public boolean isMotorPolicyLinked() {
        return isDisplayed(androidLinkedMotorPolicy, iosLinkedMotorPolicy);
    }

    public boolean isGoSaverPolicyLinked() {
        return isDisplayed(androidLinkedGoSaverPolicy, iosLinkedGoSaverPolicy);
    }

       public boolean isLogoutButtonDisplayed() {
        return isDisplayed(androidLogoutButton, iosLogoutButton);
    }

     public void clickLogoutButton() {
        click(androidLogoutButton, iosLogoutButton);
    }

    public void clickhealthPolicyBanner() {
        click(androidhealthPolicyBanner, ioshealthPolicyBanner);
    }

    public void clickmotorPolicyBanner() {
        click(androidmotorPolicyBanner, iosmotorPolicyBanner);
    }

    public void clickGoSaverPolicyBanner() {
        click(androidgoSaverPolicyBanner, iosgoSaverPolicyBanner);
    }

    public void clickBackButton() {
        click(androidallPolicy_TC_BackButton, iosallPolicy_TC_BackButton);
    }

       public boolean isMotorLinkedDashboardDisplayed() {
        return isDisplayed(androidLinkedMotorPolicy, iosLinkedMotorPolicy);
    }

    public void clickMotorLinkedDashboard() {
        click(androidLinkedMotorPolicy, iosLinkedMotorPolicy);
    }

    public void swipePromotionalBanner() {
        WebElement banner;
        String platform = driver.getCapabilities().getPlatformName().name();

        banner = platform.equalsIgnoreCase("ios")
                ? driver.findElement(iospromotionalBanner)
                : driver.findElement(androidpromotionalBanner);

        Rectangle rect = banner.getRect();
        int startX = (int) (rect.getX() + rect.getWidth() * 0.8);
        int endX = (int) (rect.getX() + rect.getWidth() * 0.2);
        int centerY = rect.getY() + rect.getHeight() / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, centerY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), endX, centerY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }

    public void ViewAllButton() {
        click(androidexploreProductViewAllButton, iosexploreProductViewAllButton);
    }

    public void GoBackFromExploreProduct() {
        click(androidExploreProductGoBackButton, iosExploreProductGoBackButton);
    }

    public void RoadSideAssistanceCard() {
        click(androidroadSideAssistanceCard, iosroadSideAssistanceCard);
    }

    public void RoadSideAssistanceBackButton() {
        click(androidRoadSideAssistanceBackButton, iosRoadSideAssistanceBackButton);
    }

    public void HealthOnboardingVideoCard() {
        click(androidhealthOnboardingVideoCard, ioshealthOnboardingVideoCard);
    }

    public void GetMotorQuoteButton() {
        click(androidgetMotorQuoteButton, iosgetMotorQuoteButton);
    }

    public void GetMotorQuoteBackButton() {
        click(androidGetMotorQuoteBackButton, iosGetMotorQuoteBackButton);
    }

    public void clickSupportTab() {
        click(androidSupportTab, iosSupportTab);
    }

    public boolean isMotorQuoteButtonDisplayed() {
        return isDisplayed(androidgetMotorQuoteButton, iosgetMotorQuoteButton);
    }

    public void scrollToBottom() {
        staticWait(2);
        scrollDown();
    }

    public void linkedPolicyBackButton() {
        click(androidLinkedPolicy_TC_BackButton, iosLinkedPolicy_TC_BackButton);
    }

    public void linkedHealthPolicyButton() {
        click(androidLinkedHealthPolicy, iosLinkedHealthPolicy);
    }

    public void linkedMotorPolicyButton() {
        click(androidLinkedMotorPolicy, iosLinkedMotorPolicy);
    }

    public void linkedGoSaverPolicyButton() {
        click(androidLinkedGoSaverPolicy, iosLinkedGoSaverPolicy);
    }

    public void KeyboardBack() {
        try {
            driver.navigate().back();
            staticWait(2);
        } catch (Exception ignored) {
        }
    }

    public void scrollToGetMotorQuote() {
        String platform = driver.getCapabilities().getPlatformName().name();
        By locator = platform.equalsIgnoreCase("android") ? androidGetMotorQuoteTab : iosGetMotorQuoteTab;

        for (int i = 0; i < 10; i++) {
            try {
                if (driver.findElement(locator).isDisplayed()) {
                    return;
                }
            } catch (Exception ignored) {
            }
            scrollDown();
            staticWait(1);
        }

        throw new NoSuchElementException("Get Motor Quote card not found after scrolling");
    }

    public void scrollToRoadSideAssistance() {
        String platform = driver.getCapabilities().getPlatformName().name();
        By locator = platform.equalsIgnoreCase("android") ? androidroadSideAssistanceCard : iosroadSideAssistanceCard;

        for (int i = 0; i < 10; i++) {
            try {
                if (driver.findElement(locator).isDisplayed()) {
                    return;
                }
            } catch (Exception ignored) {
            }
            scrollDown();
            staticWait(1);
        }

        throw new NoSuchElementException("RoadSide Assistance card not found after scrolling");
    }

    public void returnToSukoonApp() {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            Map<String, Object> params = new HashMap<>();
            params.put("bundleId", "ae.tameen.myoic.stg");
            driver.executeScript("mobile: activateApp", params);
        } else {
            driver.navigate().back();
        }
    }

    public void clickLocationDeclineButton() {
        // No-op placeholder for compatibility with older dashboard flows.
    }

    public void scrollToFooterOfDashboard() {
        for (int i = 0; i < MAX_SCROLL_ATTEMPTS; i++) {
            if (isLogoutButtonDisplayed()) {
                return;
            }

            if (isIOS()) {
                scrollDownIOS();
            } else {
                scrollDown();
            }
        }
    }
    private void scrollDownIOS() {
        scrollDown();
    }

}
