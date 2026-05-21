package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class RoadsideAssistancePage extends BasePage {

    public RoadsideAssistancePage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS
    // ================================

    // Bottom Sheet Title
    private By androidBottomSheetTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"roadside-assistance-bottom-sheet-title\")");

    // Description
    private By androidDescription = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"roadside-assistance-bottom-sheet-description\")");

    // UAE Button
    private By androidUaeButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"roadside-assistance-bottom-sheet-uae-button\")");

    // Outside UAE Button
    private By androidOutsideUaeButton = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"roadside-assistance-bottom-sheet-outside-uae-button\")");

    // Close Button
    private By androidCloseButton = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"roadside-assistance-bottom-sheet-close-button\")");

    // UAE Button Text
    private By androidUaeButtonText = AppiumBy.xpath(
            "//android.widget.TextView[@text='UAE : 8006565']");

    // Outside UAE Button Text
    private By androidOutsideUaeButtonText = AppiumBy.xpath(
            "//android.widget.TextView[@text='OUTSIDE UAE : +971 4 387 6649']");

    private By androidQuickLink1 = AppiumBy.accessibilityId("Roadside\nAssistance");

    // ================================
    // IOS LOCATORS
    // ================================

    private By iosQuickLink1 = AppiumBy.accessibilityId("quick-footer-card-roadside-assistance");
    // Bottom Sheet Title
    private By iosBottomSheetTitle = AppiumBy.accessibilityId(
            "roadside-assistance-bottom-sheet-title");

    // Description
    private By iosDescription = AppiumBy.accessibilityId(
            "roadside-assistance-bottom-sheet-description");

    // UAE Button
    private By iosUaeButton = AppiumBy.accessibilityId(
            "roadside-assistance-bottom-sheet-uae-button");

    // Outside UAE Button
    private By iosOutsideUaeButton = AppiumBy.accessibilityId(
            "roadside-assistance-bottom-sheet-outside-uae-button");

    // call outside UAE number in Native Dialaer
    private By iosoutsideUaeButtoncall = AppiumBy.accessibilityId("Call +971 4 387 6649");

    // Close Button
    private By iosCloseButton = AppiumBy.accessibilityId(
            "roadside-assistance-bottom-sheet-close-button");

    // cancel UAE number in Native Dialaer
    private By iosCloseButtoncancel = AppiumBy.accessibilityId("Cancel");

    // UAE Button Text
    private By iosUaeButtonText = AppiumBy.xpath(
            "//XCUIElementTypeStaticText[@value='UAE : 8006565']");

    // Outside UAE Button Text
    private By iosOutsideUaeButtonText = AppiumBy.xpath(
            "//XCUIElementTypeStaticText[@value='OUTSIDE UAE : +971 4 387 6649']");

    private By iosDialerCancelButton = AppiumBy.accessibilityId("Cancel");

    private By iosDialerUaeCallButton =
        AppiumBy.accessibilityId("Call 8006565");

    private By iosDialerOutsideUaeCallButton =
        AppiumBy.accessibilityId("Call +971 4 387 6649");

    // ================================
    // VALIDATIONS
    // ================================

    public boolean isIosDialerPopupDisplayed() {

    String platform = driver.getCapabilities().getPlatformName().name();

    if (platform.equalsIgnoreCase("ios")) {

        return isDisplayed(androidBottomSheetTitle, iosDialerCancelButton);
        }

        return true;
    }

    public boolean isUaeDialerNumberDisplayed() {

        return isDisplayed(androidBottomSheetTitle, iosDialerUaeCallButton);
    }

    public boolean isOutsideUaeDialerNumberDisplayed() {

    return isDisplayed(androidBottomSheetTitle, iosDialerOutsideUaeCallButton);
    }

    public void clickRoadsideAssistanceQuickLink() {
        click(androidQuickLink1, iosQuickLink1);
    }
    
    /**
     * Validates if the Roadside Assistance bottom sheet title is displayed
     */
    public boolean isRoadsideAssistanceTitleDisplayed() {
        return isDisplayed(androidBottomSheetTitle, iosBottomSheetTitle);
    }

    /**
     * Gets the title text of the Roadside Assistance screen
     */
    public String getRoadsideAssistanceTitle() {
        return getText(androidBottomSheetTitle, iosBottomSheetTitle);
    }

    /**
     * Validates if the description is displayed
     */
    public boolean isDescriptionDisplayed() {
        return isDisplayed(androidDescription, iosDescription);
    }

    /**
     * Gets the description text
     */
    public String getDescriptionText() {
        return getText(androidDescription, iosDescription);
    }

    /**
     * Validates if UAE button is displayed
     */
    public boolean isUaeButtonDisplayed() {
        return isDisplayed(androidUaeButton, iosUaeButton);
    }

    /**
     * Gets the UAE button text
     */
    public String getUaeButtonText() {
        return getText(androidUaeButtonText, iosUaeButtonText);
    }

    /**
     * Validates if Outside UAE button is displayed
     */
    public boolean isOutsideUaeButtonDisplayed() {
        return isDisplayed(androidOutsideUaeButton, iosOutsideUaeButton);
    }

    /**
     * Gets the Outside UAE button text
     */
    public String getOutsideUaeButtonText() {
        return getText(androidOutsideUaeButtonText, iosOutsideUaeButtonText);
    }

    /**
     * Validates if both UAE and Outside UAE buttons are clickable
     */
    public boolean areCallButtonsClickable() {
        return isUaeButtonDisplayed() && isOutsideUaeButtonDisplayed();
    }

    /**
     * Validates if close button is displayed
     */
    public boolean isCloseButtonDisplayed() {
        return isDisplayed(androidCloseButton, iosCloseButton);
    }

    // ================================
    // ACTIONS
    // ================================

    /**
     * Clicks on UAE call button
     */
    public void clickUaeButton() {
        click(androidUaeButton, iosUaeButton);
    }

    //click on call UAE number button from native dialler popup
    public void clickuaeNumber(){
        click(androidBottomSheetTitle, iosDialerUaeCallButton);
    }

    /**
     * Clicks on Outside UAE call button
     */
    public void clickOutsideUaeButton() {
        click(androidOutsideUaeButton, iosOutsideUaeButton);
    }

        //click on call OutSide UAE number button from native dialler popup
     public void clickOutsideuaeNumber() {
        click(androidBottomSheetTitle, iosDialerOutsideUaeCallButton);
    }

    public void clickCloseButton() {
        click(androidCloseButton, iosCloseButton);
    }

    public void closeIosDialer() {
        driver.findElement(iosCloseButtoncancel).click();
    }

    /**
     * Waits for Roadside Assistance screen to load
     */
    public void waitForRoadsideAssistanceScreenToLoad() {
        waitUtils.waitForVisibility(getLocator(androidBottomSheetTitle, iosBottomSheetTitle));
    }

    // Helper method to get platform-specific locator
    private By getLocator(By androidBy, By iosBy) {
        String platform = driver.getCapabilities().getPlatformName().name();
        return platform.equalsIgnoreCase("android") ? androidBy : iosBy;
    }

    public void WaitForDialer() throws InterruptedException {
            Thread.sleep(1000);  
    }

    public void iosoutsideUaeButtoncall() {
        click(androidUaeButton, iosoutsideUaeButtoncall);
    }

    public void closeNativeDialer() {

        String platform = driver.getCapabilities()
                .getPlatformName()
                .name();

        if (platform.equalsIgnoreCase("android")) {

            driver.navigate().back();

        } 
        // else {

        //     driver.findElement(iosDialerCancelButton).click();

        // }
    }

    public void waitForUaeDialerPopup() throws InterruptedException {

        String platform = driver.getCapabilities()
            .getPlatformName()
            .name();

        if (platform.equalsIgnoreCase("ios")) {

        waitUtils.waitForVisibility(iosDialerUaeCallButton);
        }
        else{ this.WaitForDialer();

        }
    }

    public void waitForOutsideUaeDialerPopup() throws InterruptedException {

        String platform = driver.getCapabilities()
            .getPlatformName()
            .name();

        if (platform.equalsIgnoreCase("ios")) {

        waitUtils.waitForVisibility(iosDialerOutsideUaeCallButton);
        }
        else{
            this.WaitForDialer();
        }
    }

}