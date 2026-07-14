package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ViewHealthPolicyPage extends BasePage {

    private final FindBranchPage findBranchPage;

    public ViewHealthPolicyPage(AppiumDriver driver) {
        super(driver);
        this.findBranchPage = new FindBranchPage(driver);
    }

    // ================================
    // ANDROID LOCATORS
    // ================================
    private final By androidReadFullTCButton = AppiumBy.accessibilityId("Read full terms and conditions");
    private final By androidTCAgreeButton = AppiumBy.accessibilityId("I agree to the terms and conditions");
    private final By androidHealthCardHeading = AppiumBy.androidUIAutomator("new UiSelector().text(\"HEALTH CARDS\")");
    private final By androidViewHealthPolicyScreenHeading = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"primary-header-title\")");
    private final By androidCardnumberTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row1-item1-label\")");
    private final By androidEmiratesIdTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row2-item1-label\")");
    private final By androidCardHolderTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"animated-carousel-card-details-0-row1-item2-label\")");
    private final By androidDownloadHealthCardButton = AppiumBy.accessibilityId("Download");
    private final By androidSelectCardHolderTitle = AppiumBy.accessibilityId("Select Cardholder");
    private final By androidShowCardBackButton = AppiumBy.accessibilityId("Show back of card");
    private final By androidCardZoomButton = AppiumBy.accessibilityId("Zoom card image");
    private final By androidCardShareButton = AppiumBy.accessibilityId("Share card");
    private final By androidCardDownloadButton = AppiumBy.accessibilityId("Download card");
    private final By androidCardDownloadOk = AppiumBy.id("android:id/button1");
    private final By androidCardCloseButton = AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");
    private final By androidStartNewClaimButton = AppiumBy.accessibilityId("Start a new claim");
    private final By androidMyClaimsTab = AppiumBy.accessibilityId("My Claims");
    private final By androidPharmacyClaimsTab = AppiumBy.accessibilityId("Pharmacy Requests");
    private final By androidManageHealthPolicyTab = AppiumBy.accessibilityId("MANAGE HEALTH POLICY");
    private final By androidManageHealthPolicyTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"manage-health-policy-hero-title\")");
    private final By androidManageHealthPolicyBackButton = AppiumBy.accessibilityId("Go back to the previous screen");
    private final By androidHospitalQuickLink = AppiumBy.accessibilityId("Hospitals, Clinics & Pharmacies");
    private final By androidHospitalQuickContinueButton = AppiumBy.accessibilityId("EXCLUDED MEDICAL FACILITIES");
    private final By androidLocationDeclineButton = AppiumBy.id("android:id/button2");
    private final By androidHospitalQuickBackButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"primary-header-left-button\")");
    private final By androidFindBranchQuickLinks = AppiumBy.accessibilityId("Find the Nearest Sukoon Branch");
    private final By androidDoctorAccessQuickLinks = AppiumBy.accessibilityId("24/7 Doctor Access. Download TruDoc.");
    private final By androidLocateABranchBackButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"primary-header-left-button\")");
    private final By androidGetMotorQuoteTab = AppiumBy.accessibilityId("Get a Motor Quote");

    // ================================
    // IOS LOCATORS
    // ================================
    private final By iosReadFullTCButton = AppiumBy.accessibilityId("legal-terms-read-full-button");
    private final By iosTCAgreeButton = AppiumBy.accessibilityId("legal-terms-preview-agree-button");
    private final By iosHealthCardHeading = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"HEALTH CARDS\"`][2]");
    private final By iosViewHealthPolicyScreenHeading = AppiumBy.accessibilityId("View Health Policy");
    private final By iosCardnumberTitle = AppiumBy.accessibilityId("animated-carousel-card-details-0-row1-item1-label");
    private final By iosEmiratesIdTitle = AppiumBy.accessibilityId("animated-carousel-card-details-0-row2-item1-label");
    private final By iosCardHolderTitle = AppiumBy.accessibilityId("animated-carousel-card-details-0-row1-item2-label");
    private final By iosDownloadHealthCardButton = AppiumBy.accessibilityId("Download");
    private final By iosSelectCardHolderTitle = AppiumBy.accessibilityId("Select Cardholder");
    private final By iosShowCardBackButton = AppiumBy.accessibilityId("card-with-action-panel-back-card");
    private final By iosCardZoomButton = AppiumBy.accessibilityId("card-with-action-panel-zoom");
    private final By iosCardShareButton = AppiumBy.accessibilityId("card-with-action-panel-share");
    private final By iosCardDownloadButton = AppiumBy.accessibilityId("card-with-action-panel-download");
    private final By iosCardCloseButton = AppiumBy.accessibilityId("bottom-sheet-modal-close-button");
    private final By iosStartNewClaimButton = AppiumBy.accessibilityId("Start a new claim");
    private final By iosMyClaimsTab = AppiumBy.accessibilityId("segmented-control-segment-0");
    private final By iosPharmacyClaimsTab = AppiumBy.accessibilityId("segmented-control-segment-1");
    private final By iosManageHealthPolicyTab = AppiumBy.accessibilityId("health-policy-detail-manage-health-policy");
    private final By iosManageHealthPolicyTitle = AppiumBy.accessibilityId("MANAGE HEALTH POLICY");
    private final By iosManageHealthPolicyBackButton = AppiumBy.accessibilityId("manage-health-policy-header-left-button");
    private final By iosHospitalQuickLink = AppiumBy.accessibilityId("health-policy-detail-hospitalsClinic-icon");// health-policy-detail-hospitalsClinic-icon
    private final By iosHospitalQuickContinueButton = AppiumBy.accessibilityId("network-locator-screen-network-disclaimer-network-disclaimer-continue-button");
    private final By iosLocationDeclineButton = AppiumBy.accessibilityId("Don't Allow");
    private final By iosHospitalQuickBackButton = AppiumBy.accessibilityId("primary-header-left-button");
    private final By iosFindBranchQuickLinks = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"quick-link-card\"`][2]");
    private final By iosDoctorAccessQuickLinks = AppiumBy.accessibilityId("health-policy-detail-truDocApp-icon");
    private final By iosLocateABranchBackButton = AppiumBy.accessibilityId("primary-header-left-button");
    private final By iosGetMotorQuoteTab = AppiumBy.accessibilityId("health-policy-detail-quote-card");
    private final By androidProfileButton = AppiumBy.accessibilityId("View profile");
    private final By iosProfileButton = AppiumBy.accessibilityId("primary-header-right-button");

    public boolean isHealthCardHeadingDisplayed() {
        return isDisplayed(androidHealthCardHeading, iosHealthCardHeading);
    }

    public boolean isViewHealthCardScreenHeadingDisplayed() {
        return isDisplayed(androidViewHealthPolicyScreenHeading, iosViewHealthPolicyScreenHeading);
    }

    public boolean isCardnumberTitleDsiplayed() {
        return isDisplayed(androidCardnumberTitle, iosCardnumberTitle);
    }

    public boolean isEmiratesIdTitleDisplayed() {
        return isDisplayed(androidEmiratesIdTitle, iosEmiratesIdTitle);
    }

    public boolean isCardHolderTitleDisplayed() {
        return isDisplayed(androidCardHolderTitle, iosCardHolderTitle);
    }

    public boolean isSelectCardHolderTitleDisplayed() {
        return isDisplayed(androidSelectCardHolderTitle, iosSelectCardHolderTitle);
    }

    public boolean isManageHealthPolicyTitleDisplayed() {
        return isDisplayed(androidManageHealthPolicyTitle, iosManageHealthPolicyTitle);
    }

    public boolean isViewProfileDisplayed() {
        return isDisplayed(androidProfileButton, iosProfileButton);
    }

    public void clickReadFullTCButton() {
        click(androidReadFullTCButton, iosReadFullTCButton);
    }

    public void clickTCAgreeButton() {
        click(androidTCAgreeButton, iosTCAgreeButton);
    }

    public void clickDownloadHealthCardButton() {
        click(androidDownloadHealthCardButton, iosDownloadHealthCardButton);
    }

    public void clickShowCardBackButton() {
        click(androidShowCardBackButton, iosShowCardBackButton);
    }

    public void clickCardZoomButton() {
        click(androidCardZoomButton, iosCardZoomButton);
    }

    public void clickCardShareButton() {
        click(androidCardShareButton, iosCardShareButton);
    }

    public void clickCardDownloadButton() {
        click(androidCardDownloadButton, iosCardDownloadButton);
    }

     public void clickCardDownloadOkButton() {
        click(androidCardDownloadOk, androidCardDownloadOk);
    }

    public void clickCardCloseButton() {
        click(androidCardCloseButton, iosCardCloseButton);
    }

    public void clickStartNewClaimButton() {
        click(androidStartNewClaimButton, iosStartNewClaimButton);
    }

    public void clickMyClaimsTab() {
        click(androidMyClaimsTab, iosMyClaimsTab);
    }

    public void clickPharmacyClaimsTab() {
        click(androidPharmacyClaimsTab, iosPharmacyClaimsTab);
    }

    public void clickManageHealthPolicyTab() {
        click(androidManageHealthPolicyTab, iosManageHealthPolicyTab);
    }

    public void clickManageHealthPolicyBackButton() {
        click(androidManageHealthPolicyBackButton, iosManageHealthPolicyBackButton);
    }

    public void clickHospitalQuickLink() {
        click(androidHospitalQuickLink, iosHospitalQuickLink);
    }

    public void clickLocateABranchBackButton() {
        click(androidLocateABranchBackButton, iosLocateABranchBackButton);
    }

    public void clickFindBranchQuickLinks() {
        click(androidFindBranchQuickLinks, iosFindBranchQuickLinks);
    }

    public void KeyboardBack() {
        try {
            driver.navigate().back();
            staticWait(1);
        } catch (Exception ignored) {
        }
    }

    public void clickDoctorAccessQuickLinks() {
        click(androidDoctorAccessQuickLinks, iosDoctorAccessQuickLinks);
    }

    public void clickHospitalQuickContinueButton() {
        click(androidHospitalQuickContinueButton, iosHospitalQuickContinueButton);
    }

    public void clickHospitalQuickBackButton() {
        click(androidHospitalQuickBackButton, iosHospitalQuickBackButton);
    }

    public void clickGetMotorQuoteTab() {
        click(androidGetMotorQuoteTab, iosGetMotorQuoteTab);
    }

    public void clickViewProfile() {
        click(androidProfileButton, iosProfileButton);
    }

    public void clickLocationDeclineButton() {
        click(androidLocationDeclineButton, iosLocationDeclineButton);
    }

    public void waitForShareSheetToOpen() {
        for (int attempts = 0; attempts < 10; attempts++) {
            if (pageSourceContains("1 item")) {
                return;
            }
            staticWait(1);
        }
        throw new RuntimeException("Share sheet did not open");
    }

    public void findBranchScript() {
        if (findBranchPage.isLocationPromptDisplayed()) {
            findBranchPage.clickLocationPromptAllow();
            if (findBranchPage.isSystemLocationPromptDisplayed()) {
                findBranchPage.clickSystemLocationPromptAllowWhileUsing();
            }
        }
    }

    public void closeZoomCard() {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            Dimension size = driver.manage().window().getSize();
            int startX = size.width / 2;
            int startY = (int) (size.height * 0.4);
            int endY = (int) (size.height * 0.9);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Collections.singletonList(swipe));
        } else {
            driver.navigate().back();
        }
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
        By locator = platform.equalsIgnoreCase("android") ? androidHospitalQuickLink : iosHospitalQuickLink;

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

        throw new NoSuchElementException("Quick link not found after scrolling");
    }
}
