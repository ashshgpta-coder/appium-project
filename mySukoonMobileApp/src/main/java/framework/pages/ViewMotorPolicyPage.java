package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ViewMotorPolicyPage extends BasePage {

    public ViewMotorPolicyPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // HEADER
    // ================================
    private final By androidTitle = AppiumBy.accessibilityId("View Motor Policy");
    private final By iosTitle = AppiumBy.accessibilityId("View Motor Policy");

    private final By androidBackButton = AppiumBy.accessibilityId("back");
    private final By iosBackButton = AppiumBy.accessibilityId("back");

    // ================================
    // POLICY CARD
    // ================================
    private final By androidPolicyCard = AppiumBy.id("motor-policy-card");
    private final By iosPolicyCard = AppiumBy.id("motor-policy-card");

    private final By androidVehicleName = AppiumBy.id("vehicle-name");
    private final By iosVehicleName = AppiumBy.id("vehicle-name");

    private final By androidPolicyNumber = AppiumBy.id("policy-number");
    private final By iosPolicyNumber = AppiumBy.id("policy-number");

    // ================================
    // CLAIMS SECTION
    // ================================
    private final By androidClaimRow = AppiumBy.id("claim-row");
    private final By iosClaimRow = AppiumBy.id("claim-row");

    private final By androidNoClaimsText = AppiumBy.accessibilityId("YOU HAVE NO CLAIMS YET");
    private final By iosNoClaimsText = AppiumBy.accessibilityId("YOU HAVE NO CLAIMS YET");

    private final By androidStartClaimCTA = AppiumBy.accessibilityId("Start a new claim");
    private final By iosStartClaimCTA = AppiumBy.accessibilityId("Start a new claim");

    private final By androidSeeMore = AppiumBy.accessibilityId("See more");
    private final By iosSeeMore = AppiumBy.accessibilityId("See more");

    // ================================
    // QUICK LINKS
    // ================================
    private final By androidRoadsideTile = AppiumBy.accessibilityId("Call Roadside Assistance");
    private final By iosRoadsideTile = AppiumBy.accessibilityId("Call Roadside Assistance");

    private final By androidOrangeCardTile = AppiumBy.accessibilityId("Get Orange Card");
    private final By iosOrangeCardTile = AppiumBy.accessibilityId("Get Orange Card");

    private final By androidDownloadGuide = AppiumBy.accessibilityId("Download Claims Guide");
    private final By iosDownloadGuide = AppiumBy.accessibilityId("Download Claims Guide");

    private final By androidFindBranch = AppiumBy.accessibilityId("Find the nearest Sukoon Branch");
    private final By iosFindBranch = AppiumBy.accessibilityId("Find the nearest Sukoon Branch");

    // ================================
    // BANNER
    // ================================
    private final By androidQuoteBanner = AppiumBy.accessibilityId("Get a Motor Quote");
    private final By iosQuoteBanner = AppiumBy.accessibilityId("Get a Motor Quote");

    // ================================
    // METHODS
    // ================================

    public boolean isScreenLoaded() {
        return isDisplayed(androidTitle, iosTitle);
    }

    public boolean isPolicyCardDisplayed() {
        return isDisplayed(androidPolicyCard, iosPolicyCard);
    }

    public boolean isVehicleNameDisplayed() {
        return isDisplayed(androidVehicleName, iosVehicleName);
    }

    public boolean isPolicyNumberDisplayed() {
        return isDisplayed(androidPolicyNumber, iosPolicyNumber);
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
}