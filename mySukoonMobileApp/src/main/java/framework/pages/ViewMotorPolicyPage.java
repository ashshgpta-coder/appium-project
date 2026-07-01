package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class ViewMotorPolicyPage extends BasePage {

    private static final int MAX_SCROLL_ATTEMPTS = 8;

    public ViewMotorPolicyPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // HEADER
    // ================================
    private final By androidHeader = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"primary-header\")");
    private final By androidTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"primary-header-title\")");
    private final By androidBackButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"primary-header-left-button\")");
    private final By androidProfileButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"primary-header-right-button\")");

    private final By iosTitle = AppiumBy.accessibilityId("primary-header-title");
    private final By iosHeader = AppiumBy.accessibilityId("primary-header");
    private final By iosBackButton = AppiumBy.accessibilityId("primary-header-left-button");
    private final By iosProfileButton = AppiumBy.accessibilityId("primary-header-right-button");

    // ================================
    // POLICY CARD
    // ================================
    private final By androidPolicyCarousel = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"policy-card-carousel-template-cards-carousel-container\")");
    private final By androidPolicyCard = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-0\")");
    private final By androidPolicyCardHeaderTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-header-0-title\")");
    private final By androidPolicyCardHeaderAdditionalInfo = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-header-0-additional-info\")");
    private final By androidPolicyDetails = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0\")");
    private final By androidPolicyPlanLabel = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row1-item1-label\")");
    private final By androidPolicyPlanValue = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row1-item1-value\")");
    private final By androidRepairTypeLabel = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row1-item2-label\")");
    private final By androidRepairTypeValue = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row1-item2-value\")");
    private final By androidPolicyStartDateLabel = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row2-item1-label\")");
    private final By androidPolicyStartDateValue = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row2-item1-value\")");
    private final By androidPolicyEndDateLabel = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row2-item2-label\")");
    private final By androidPolicyEndDateValue = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row2-item2-value\")");
    private final By androidPolicyExcessLabel = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row3-item1-label\")");
    private final By androidPolicyExcessValue = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row3-item1-value\")");
    private final By androidRentCarBenefitLabel = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row3-item2-label\")");
    private final By androidRentCarBenefitValue = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row3-item2-value\")");
    private final By androidPolicyExpandable = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-expandable-0\")");
    private final By androidMoreDetailsButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-expandable-0-toggle-button\")");

    private final By iosPolicyCard = AppiumBy.accessibilityId("animated-carousel-card-0");
    private final By iosPolicyCardHeaderTitle = AppiumBy.accessibilityId("animated-carousel-card-header-0-title");
    private final By iosPolicyCardHeaderAdditionalInfo = AppiumBy.accessibilityId("animated-carousel-card-header-0-additional-info");
    private final By iosPolicyDetails = AppiumBy.accessibilityId("animated-carousel-card-details-0");
    private final By iosPolicyPlanLabel = AppiumBy.accessibilityId("animated-carousel-card-details-0-row1-item1-label");
    private final By iosPolicyPlanValue = AppiumBy.accessibilityId("animated-carousel-card-details-0-row1-item1-value");
    private final By iosRepairTypeLabel = AppiumBy.accessibilityId("animated-carousel-card-details-0-row1-item2-label");
    private final By iosRepairTypeValue = AppiumBy.accessibilityId("animated-carousel-card-details-0-row1-item2-value");
    private final By iosPolicyStartDateLabel = AppiumBy.accessibilityId("animated-carousel-card-details-0-row2-item1-label");
    private final By iosPolicyStartDateValue = AppiumBy.accessibilityId("animated-carousel-card-details-0-row2-item1-value");
    private final By iosPolicyEndDateLabel = AppiumBy.accessibilityId("animated-carousel-card-details-0-row2-item2-label");
    private final By iosPolicyEndDateValue = AppiumBy.accessibilityId("animated-carousel-card-details-0-row2-item2-value");
    private final By iosPolicyExcessLabel = AppiumBy.accessibilityId("animated-carousel-card-details-0-row3-item1-label");
    private final By iosPolicyExcessValue = AppiumBy.accessibilityId("animated-carousel-card-details-0-row3-item1-value");
    private final By iosRentCarBenefitLabel = AppiumBy.accessibilityId("animated-carousel-card-details-0-row3-item2-label");
    private final By iosRentCarBenefitValue = AppiumBy.accessibilityId("animated-carousel-card-details-0-row3-item2-value");
    private final By iosPolicyExpandable = AppiumBy.accessibilityId("animated-carousel-card-expandable-0");
    private final By iosMoreDetailsButton = AppiumBy.accessibilityId("animated-carousel-card-expandable-0-toggle-button");

    // ================================
    // CLAIMS SECTION
    // ================================
    private final By androidClaimsHeader = AppiumBy.androidUIAutomator("new UiSelector().text(\"MY CLAIMS\")");
    private final By androidClaimRow = AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\"claim-card-.*\")");
    private final By androidStartClaimCTA = AppiumBy.accessibilityId("Start a new claim");
    private final By androidSeeMore = AppiumBy.accessibilityId("See more");

    private final By iosClaimsHeader = AppiumBy.accessibilityId("MY CLAIMS");
    private final By iosClaimRow = AppiumBy.accessibilityId("claim-card-0");
    private final By iosStartClaimCTA = AppiumBy.accessibilityId("Start a new claim");
    private final By iosSeeMore = AppiumBy.accessibilityId("See more");

    private final By androidNoClaimsText = AppiumBy.accessibilityId("YOU HAVE NO CLAIMS YET");
    private final By iosNoClaimsText = AppiumBy.accessibilityId("YOU HAVE NO CLAIMS YET");

    // ================================
    // QUICK LINKS
    // ================================
    private final By androidRoadsideTile = AppiumBy.accessibilityId("Call Roadside Assistance");
    private final By iosRoadsideTile = AppiumBy.accessibilityId("motor-policy-detail-roadside-icon");

    private final By androidOrangeCardTile = AppiumBy.androidUIAutomator("new UiSelector().descriptionContains(\"Get Orange Card\")");  // new UiSelector().description("Get Orange Card (for Oman & Qatar)") // id - motor-policy-detail-orangeCard-icon
    private final By iosOrangeCardTile = AppiumBy.accessibilityId("motor-policy-detail-orangeCard-icon");

    private final By androidDownloadGuide = AppiumBy.accessibilityId("Download Claims Guide");
    private final By iosDownloadGuide = AppiumBy.accessibilityId("motor-policy-detail-claimsGuid-icon");

    private final By androidFindBranch = AppiumBy.accessibilityId("Find the Nearest Sukoon Branch");
    private final By iosFindBranch = AppiumBy.accessibilityId("motor-policy-detail-findNearestBranch-icon");

    // ================================
    // BANNER
    // ================================
    private final By androidQuoteBanner = AppiumBy.accessibilityId("Get a Motor Quote");
    private final By iosQuoteBanner = AppiumBy.accessibilityId("Get a Motor Quote");

    // ================================
    // METHODS
    // ================================

    public boolean isScreenLoaded() {
        return isDisplayed(androidTitle, iosTitle) && isDisplayed(androidHeader, iosHeader);
    }

    public boolean isPolicyCardDisplayed() {
        return isDisplayed(androidPolicyCarousel, iosPolicyCard) && isDisplayed(androidPolicyCard, iosPolicyCard);
    }

    public boolean isVehicleNameDisplayed() {
        return isDisplayed(androidPolicyCardHeaderTitle, iosPolicyCardHeaderTitle);
    }

    public boolean isPolicyDetailsDisplayed() {
        return isDisplayed(androidPolicyDetails, iosPolicyDetails);
    }

    public boolean isPolicyPlanDisplayed() {
        return isDisplayed(androidPolicyPlanLabel, iosPolicyPlanLabel)
                && isDisplayed(androidPolicyPlanValue, iosPolicyPlanValue);
    }

    public boolean isRepairTypeDisplayed() {
        return isDisplayed(androidRepairTypeLabel, iosRepairTypeLabel)
                && isDisplayed(androidRepairTypeValue, iosRepairTypeValue);
    }

    public boolean isPolicyStartDateDisplayed() {
        return isDisplayed(androidPolicyStartDateLabel, iosPolicyStartDateLabel)
                && isDisplayed(androidPolicyStartDateValue, iosPolicyStartDateValue);
    }

    public boolean isPolicyEndDateDisplayed() {
        return isDisplayed(androidPolicyEndDateLabel, iosPolicyEndDateLabel)
                && isDisplayed(androidPolicyEndDateValue, iosPolicyEndDateValue);
    }

    public boolean isPolicyExcessDisplayed() {
        return isDisplayed(androidPolicyExcessLabel, iosPolicyExcessLabel)
                && isDisplayed(androidPolicyExcessValue, iosPolicyExcessValue);
    }

    public boolean isRentCarBenefitDisplayed() {
        return isDisplayed(androidRentCarBenefitLabel, iosRentCarBenefitLabel)
                && isDisplayed(androidRentCarBenefitValue, iosRentCarBenefitValue);
    }

    public boolean isPolicyExpandableDisplayed() {
        return isDisplayed(androidPolicyExpandable, iosPolicyExpandable);
    }

    public boolean isPolicyNumberDisplayed() {
        return isDisplayed(androidPolicyCardHeaderAdditionalInfo, iosPolicyCardHeaderAdditionalInfo);
    }

    public boolean isMoreDetailsButtonDisplayed() {
        return isDisplayed(androidMoreDetailsButton, iosMoreDetailsButton);
    }

    public boolean isClaimsSectionDisplayed() {
        return isDisplayed(androidClaimsHeader, iosClaimsHeader);
    }

    public boolean isQuickLinksSectionDisplayed() {
        return pageSourceContains("QUICK LINKS");
    }

    public boolean isRoadsideAssistanceQuickLinkDisplayed() {
        return isDisplayed(androidRoadsideTile, iosRoadsideTile);
    }

    public boolean isOrangeCardQuickLinkDisplayed() {
        return isDisplayed(androidOrangeCardTile, iosOrangeCardTile);
    }

    public boolean isDownloadClaimsGuideQuickLinkDisplayed() {
        return isDisplayed(androidDownloadGuide, iosDownloadGuide);
    }

    public boolean isFindBranchQuickLinkDisplayed() {
        return isDisplayed(androidFindBranch, iosFindBranch);
    }

    public void swipeCarousel() {
        scrollLeft(); // use BasePage swipe helper
    }

    public boolean isClaimDisplayed() {
        return isElementPresent(androidClaimRow, iosClaimRow);
    }

    public boolean isNoClaimsDisplayed() {
        return isDisplayed(androidNoClaimsText, iosNoClaimsText);
    }

    public void clickStartNewClaim() {
        click(androidStartClaimCTA, iosStartClaimCTA);
    }

    public void clickSeeMore() {
        click(androidSeeMore, iosSeeMore);
    }

    public void clickRoadsideAssistance() {
        click(androidRoadsideTile, iosRoadsideTile);
    }

    public void clickOrangeCard() {
        click(androidOrangeCardTile, iosOrangeCardTile);
    }

    public void clickDownloadGuide() {
        click(androidDownloadGuide, iosDownloadGuide);
    }

    public void clickFindBranch() {
        click(androidFindBranch, iosFindBranch);
    }

    public void clickQuoteBanner() {
        click(androidQuoteBanner, iosQuoteBanner);
    }

    public void clickBack() {
        click(androidBackButton, iosBackButton);
    }

    public void clickViewProfile() {
        click(androidProfileButton, iosProfileButton);
    }

    public void clickMoreDetails() {
        click(androidMoreDetailsButton, iosMoreDetailsButton);
    }

    public void scrollDown() {
        super.scrollDown();
    }

    public void scrollDownToClaimsAndQuickLinksSection() {
        for (int i = 0; i < MAX_SCROLL_ATTEMPTS; i++) {
            if (isRoadsideAssistanceQuickLinkDisplayed()
                    && isOrangeCardQuickLinkDisplayed()
                    && isDownloadClaimsGuideQuickLinkDisplayed()
                    && isFindBranchQuickLinkDisplayed()) {
                return;
            }

            if (isIOS()) {
                scrollDownIOSSlightly();
            } else {
                scrollDown();
            }

            staticWait(1);
        }

        throw new NoSuchElementException("Quick links section was not visible after scrolling");
    }

    private void scrollDownIOSSlightly() {
        int startX = driver.manage().window().getSize().width / 2;
        int startY = (int) (driver.manage().window().getSize().height * 0.82);
        int endY = (int) (driver.manage().window().getSize().height * 0.18);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(new Pause(finger, Duration.ofMillis(80)));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }
}
