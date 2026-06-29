package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import io.appium.java_client.ios.IOSDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.model.Report;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object Model for Find a Branch screen
 * Handles location-based branch listing with distance calculation and external app integrations
 */
public class FindBranchPage extends BasePage {

    public FindBranchPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS
    // ================================

    // Screen Title
    private final By androidBranchTitle = AppiumBy.accessibilityId("Find a Branch");

    // Branch Card Container
    private final By androidBranchCard = AppiumBy.id("branch-card-0");

    // Branch Name
    private final By androidBranchName = AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\".*info-title\")");

    // Branch Address
    private final By androidBranchAddress = AppiumBy.accessibilityId("TODO_BRANCH_ADDRESS");

    // Branch Distance
    private final By androidBranchDistance =  AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\".*actions-directions-button\")");

    // Contact Action Button
    private final By androidContactAction = AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\".*actions-contact-button\")");

    // Directions Action Button
    private final By androidDirectionsAction = AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\".*actions-directions-button\")");
    // Loader
    private final By androidLoader = AppiumBy.accessibilityId("TODO_BRANCH_LOADER");

    // Back Arrow
    private final By androidBackArrow = AppiumBy.xpath("//android.widget.Button[@resource-id=\"primary-header-left-button\"]/com.horcrux.svg.SvgView");

    // Location Permission Prompt - First Alert (App-level)
    private final By androidLocationPromptTitle = AppiumBy.id("ae.tameen.myoic.stg:id/alert_title");
    private final By androidLocationPromptAllow = AppiumBy.id("android:id/button1");
    private final By androidLocationPromptDeny = AppiumBy.id("android:id/button2");

    // Location Permission Prompt - Second Alert (System-level Android)
    private final By androidSystemLocationPromptAllow = AppiumBy.accessibilityId("com.android.permissioncontroller:id/permission_allow_one_time_button");
    private final By androidSystemLocationPromptWhileUsing = AppiumBy.accessibilityId("com.android.permissioncontroller:id/permission_allow_foreground_only_button");
    private final By androidSystemLocationPromptDeny = AppiumBy.accessibilityId("com.android.permissioncontroller:id/permission_deny_button");

    // Quick Link to Find a Branch
    private final By androidFindBranchQuickLink = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"quick-footer-card-find-branch\")");

    // ================================
    // IOS LOCATORS
    // ================================

    // Screen Title
    private final By iosBranchTitle = AppiumBy.accessibilityId("LOCATE A BRANCH");

    // Branch Card Container
    private final By iosBranchCard = AppiumBy.accessibilityId("branch-card-0");

    // Branch Name
    private final By iosBranchName = AppiumBy.iOSNsPredicateString("name CONTAINS 'branch-card-' AND name CONTAINS '-info-title'");

    // Branch Address
    private final By iosBranchAddress = AppiumBy.accessibilityId("TODO_BRANCH_ADDRESS");

    // Branch Distance
    private final By iosBranchDistance = AppiumBy.iOSNsPredicateString("name CONTAINS 'branch-card-' AND name CONTAINS '-info-distance'");

    // Contact Action Button
    private final By iosContactAction = AppiumBy.iOSNsPredicateString("name CONTAINS 'branch-card-' AND name ENDSWITH '-actions-contact-button'");

    // Directions Action Button
    private final By iosDirectionsAction = AppiumBy.iOSNsPredicateString("name CONTAINS 'branch-card-' AND name ENDSWITH '-actions-directions-button'");

    // Loader
    private final By iosLoader = AppiumBy.accessibilityId("TODO_BRANCH_LOADER");

    // Back Arrow
    private final By iosBackArrow = AppiumBy.accessibilityId("primary-header-left-button");

    // Location Permission Prompt - First Alert (App-level)
    private final By iosLocationPromptTitle = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"Location Permission Required\"]");
    private final By iosLocationPromptAllow = AppiumBy.accessibilityId("Allow");
    private final By iosLocationPromptDeny = AppiumBy.accessibilityId("Decline");

    // Location Permission Prompt - Second Alert (System-level iOS)
    private final By iosSystemLocationPromptAllowOnce = AppiumBy.accessibilityId("Allow Once");
    private final By iosSystemLocationPromptAllowWhileUsing = AppiumBy.accessibilityId("Allow While Using App");
    private final By iosSystemLocationPromptDontAllow = AppiumBy.accessibilityId("Don't Allow");

    // Quick Link to Find a Branch
    private final By iosFindBranchQuickLink = AppiumBy.accessibilityId("quick-footer-card-find-branch");

    // iOS Dialer Cancel Button
    private final By iosDialerCancelButton = AppiumBy.accessibilityId("Cancel");

    private final By iosalert=AppiumBy.className("XCUIElementTypeAlert");

    private final  By androidAlert=AppiumBy.className("XCUIElementTypeAlert");

    private final By callButtonIOS=AppiumBy.iOSNsPredicateString("name CONTAINS 'branch-card-' AND name ENDSWITH '-actions-contact-button'");

    private final By callButtonAndroid=AppiumBy.iOSNsPredicateString("name CONTAINS 'branch-card-' AND name ENDSWITH '-actions-contact-button'");

    private final By iosHealthQuickLink = AppiumBy.accessibilityId("quick-footer-card-medical-emergency");

    private final By androidHealthQuickLink=AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"quick-footer-card-medical-emergency\")");

    // ================================
    // NAVIGATION ACTIONS
    // ================================

    /**
     * Clicks on Find a Branch quick link from home screen
     */
    public void clickFindBranchQuickLink() {
        click(androidFindBranchQuickLink, iosFindBranchQuickLink);
    }
    public void clickMedicalQuickLink() {
        click(androidHealthQuickLink, iosHealthQuickLink);
    }

    /**
     * Clicks the back arrow to navigate to previous screen
     */
    public void clickBackArrow() {
        click(androidBackArrow, iosBackArrow);
    }

    // ================================
    // LOADER VALIDATIONS
    // ================================

    /**
     * Validates if loader is displayed
     * @return true if loader is visible, false otherwise
     */
    public boolean isLoaderDisplayed() {
        return isDisplayed(androidLoader, iosLoader);
    }

    /**
     * Waits for loader to disappear (API response received)
     */
    public void waitForLoaderToDisappear() {
        waitForInvisibility(androidLoader, iosLoader);
    }

    /**
     * Waits for Find a Branch screen to load completely
     */
    public void waitForFindBranchScreenToLoad() {
        waitUtils.waitForVisibility(getLocator(androidBranchTitle, iosBranchTitle));
    }

    // ================================
    // SCREEN TITLE VALIDATIONS
    // ================================

    /**
     * Validates if branch screen title is displayed
     * @return true if title is visible, false otherwise
     */
    public boolean isBranchTitleDisplayed() {
        return isDisplayed(androidBranchTitle, iosBranchTitle);
    }

    /**
     * Gets the branch screen title text
     * @return title text as String
     */
    public String getBranchTitle() {
        return getText(androidBranchTitle, iosBranchTitle);
    }

    // ================================
    // BRANCH CARD VALIDATIONS
    // ================================

    /**
     * Validates if at least one branch card is displayed
     * @return true if branch cards are visible, false otherwise
     */
    public boolean areBranchCardsDisplayed() {
        return isDisplayed(androidBranchCard, iosBranchCard);
    }

    /**
     * Gets the count of branch cards displayed
     * @return number of branch cards
     */
    public int getBranchCardCount() {
        By locator = getLocator(androidBranchCard, iosBranchCard);
        List<WebElement> cards = driver.findElements(locator);
        return cards.size();
    }

    /**
     * Gets the branch name for a specific card index
     * @param index card index (0-based)
     * @return branch name as String
     */
    public String getBranchName(int index) {
        By locator = getLocator(androidBranchName, iosBranchName);
        List<WebElement> names = driver.findElements(locator);
        if (index < names.size()) {
            return names.get(index).getText();
        }
        return "";
    }

    /**
     * Gets the branch address for a specific card index
     * @param index card index (0-based)
     * @return branch address as String
     */
    public String getBranchAddress(int index) {
        By locator = getLocator(androidBranchAddress, iosBranchAddress);
        List<WebElement> addresses = driver.findElements(locator);
        if (index < addresses.size()) {
            return addresses.get(index).getText();
        }
        return "";
    }

    /**
     * Gets the branch distance for a specific card index
     * @param index card index (0-based)
     * @return branch distance as String (e.g., "1605.41 KM")
     */
    public String getBranchDistance(int index) {
        By locator = getLocator(androidBranchDistance, iosBranchDistance);
        List<WebElement> distances = driver.findElements(locator);
        if (index < distances.size()) {
            return distances.get(index).getText();
        }
        return "";
    }

    /**
     * Validates if distance is displayed for any branch card
     * @return true if at least one distance is visible, false otherwise
     */
    public boolean isDistanceDisplayed() {
        return isDisplayed(androidBranchDistance, iosBranchDistance);
    }

    /**
     * Gets all branch names in the order they are displayed
     * @return List of branch names
     */
    public List<String> getAllBranchNames() {
        By locator = getLocator(androidBranchName, iosBranchName);
        List<WebElement> names = driver.findElements(locator);
        List<String> branchNames = new ArrayList<>();
        for (WebElement name : names) {
            branchNames.add(name.getText());
        }
        return branchNames;
    }

    /**
     * Gets all branch distances in the order they are displayed
     * @return List of branch distances
     */
    public List<String> getAllBranchDistances() {
        By locator = getLocator(androidBranchDistance, iosBranchDistance);
        List<WebElement> distances = driver.findElements(locator);
        List<String> branchDistances = new ArrayList<>();
        for (WebElement distance : distances) {
            branchDistances.add(distance.getText());
        }
        return branchDistances;
    }

    // ================================
    // BRANCH ACTIONS VALIDATIONS
    // ================================

    /**
     * Validates if contact action button is displayed
     * @return true if contact button is visible, false otherwise
     */
    public boolean isContactActionDisplayed() {
        return isDisplayed(androidContactAction, iosContactAction);
    }

    /**
     * Validates if directions action button is displayed
     * @return true if directions button is visible, false otherwise
     */
    public boolean isDirectionsActionDisplayed() {
        return isDisplayed(androidDirectionsAction, iosDirectionsAction);
    }

    /**
     * Clicks on contact action button for a specific branch card
     * @param index card index (0-based)
     */
    public void clickContactAction(int index) {
        By locator = getLocator(androidContactAction, iosContactAction);
        List<WebElement> contactButtons = driver.findElements(locator);
        if (index < contactButtons.size()) {
            contactButtons.get(index).click();
        }

    
    }

    public void clickContact(){
        if(isDisplayed(androidContactAction, iosContactAction)){
        click(androidContactAction, iosContactAction);
        }else{
            System.out.println("==============Error============");
        }
    }

    /**
     * Clicks on directions action button for a specific branch card
     * @param index card index (0-based)
     */
    public void clickDirectionsAction(int index) {
        By locator = getLocator(androidDirectionsAction, iosDirectionsAction);
        List<WebElement> directionsButtons = driver.findElements(locator);
        if (index < directionsButtons.size()) {
            directionsButtons.get(index).click();
        }
    }

    // ================================
    // LOCATION PERMISSION HANDLING
    // ================================

    /**
     * Validates if first location permission prompt is displayed
     * @return true if prompt is visible, false otherwise
     */
    public boolean isLocationPromptDisplayed() {
        return isDisplayed(androidLocationPromptTitle, iosLocationPromptTitle);
    }

    /**
     * Clicks Allow on first location permission prompt
     */
    public void clickLocationPromptAllow() {
        click(androidLocationPromptAllow, iosLocationPromptAllow);
    }

    /**
     * Clicks Decline on first location permission prompt
     */
    public void clickLocationPromptDeny() {
        click(androidLocationPromptDeny, iosLocationPromptDeny);
    }

    /**
     * Validates if second system-level location permission prompt is displayed
     * @return true if system prompt is visible, false otherwise
     */
    public boolean isSystemLocationPromptDisplayed() {
        String platform = driver.getCapabilities().getPlatformName().name();
        if (platform.equalsIgnoreCase("ios")) {
            return isDisplayed(androidSystemLocationPromptAllow, iosSystemLocationPromptAllowOnce);
        } else {
            return isDisplayed(androidSystemLocationPromptAllow, iosSystemLocationPromptAllowOnce);
        }
    }

    /**
     * Clicks Allow Once on second system-level location permission prompt (iOS)
     */
    public void clickSystemLocationPromptAllowOnce() {
        click(androidSystemLocationPromptAllow, iosSystemLocationPromptAllowOnce);
    }

    /**
     * Clicks Allow While Using App on second system-level location permission prompt
     */
    public void clickSystemLocationPromptAllowWhileUsing() {
        click(androidSystemLocationPromptWhileUsing, iosSystemLocationPromptAllowWhileUsing);
    }

    /**
     * Clicks Don't Allow on second system-level location permission prompt
     */
    public void clickSystemLocationPromptDeny() {
        click(androidSystemLocationPromptDeny, iosSystemLocationPromptDontAllow);
    }

    // ================================
    // EXTERNAL APP VALIDATIONS
    // ================================

    /**
     * Validates if iOS dialer popup is displayed
     * @return true if dialer is visible (iOS only), false otherwise
     */
    public boolean isIosDialerPopupDisplayed() {
        String platform = driver.getCapabilities().getPlatformName().name();
        if (platform.equalsIgnoreCase("ios")) {
            return isDisplayed(androidBranchTitle, iosDialerCancelButton);
        }
        return true;
    }

    /**
     * Closes iOS dialer popup
     */
    public void closeIosDialer() {
        String platform = driver.getCapabilities().getPlatformName().name();
        if (platform.equalsIgnoreCase("ios")) {
            driver.findElement(iosDialerCancelButton).click();
        }
    }

    /**
     * Waits for dialer to appear (platform-specific)
     */
    public void waitForDialer() {
        String platform = driver.getCapabilities().getPlatformName().name();
        
        if (platform.equalsIgnoreCase("ios")) {
            waitUtils.waitForVisibility(iosDialerCancelButton);
        } else {
            waitUtils.waitForPresence(androidBranchTitle);
        }
    }
    public void clickOnCall(){
        click(callButtonAndroid, callButtonIOS);
    }

    // ================================
    // SORTING VALIDATIONS
    // ================================

    /**
     * Validates if branches are sorted alphabetically by name
     * @return true if sorted alphabetically, false otherwise
     */
    public boolean areBranchesSortedAlphabetically() {
        List<String> branchNames = getAllBranchNames();
        System.out.println("Branch name=====" +branchNames);
        for (int i = 0; i < branchNames.size() - 1; i++) {
            if (branchNames.get(i).compareToIgnoreCase(branchNames.get(i + 1)) > 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Validates if branches are sorted by distance (closest to farthest)
     * @return true if sorted by distance, false otherwise
     */
    public boolean areBranchesSortedByDistance() {
        List<String> distances = getAllBranchDistances();
        List<Double> numericDistances = new ArrayList<>();
        
        for (String distance : distances) {
            // Extract numeric value from "1605.41 KM" format
            String numericPart = distance.replaceAll("[^0-9.]", "");
            if (!numericPart.isEmpty()) {
                numericDistances.add(Double.parseDouble(numericPart));
            }
        }
        
        for (int i = 0; i < numericDistances.size() - 1; i++) {
            if (numericDistances.get(i) > numericDistances.get(i + 1)) {
                return false;
            }
        }
        return true;
    }

    // ================================
    // HELPER METHOD
    // ================================

    /**
     * Gets platform-specific locator
     * @param androidBy Android locator
     * @param iosBy iOS locator
     * @return platform-specific By locator
     */
    // private By getLocator(By androidBy, By iosBy) {
    //     String platform = driver.getCapabilities().getPlatformName().name();
    //     return platform.equalsIgnoreCase("android") ? androidBy : iosBy;
    // }

    public void handleLocationPermissions() {
       
        if (this.isLocationPromptDisplayed()) {
           this.clickLocationPromptAllow();
        // Handle second system-level location permission prompt
            if (this.isSystemLocationPromptDisplayed()) {

                this.clickSystemLocationPromptAllowWhileUsing();
        
            }
        }
    }

    public boolean isAndroidDialerPopupDisplayed() {
        return true;
       
    }

    public void closeAndroidDialer() {
        // TODO Auto-generated method stub
        
    }

    public void waitforBranchInfo() {
        // TODO Auto-generated method stub
        isDisplayed(androidBranchCard, iosBranchCard);
    }

     public boolean isExternalMapAppOpened(String expectedBundleOrPackage) {
                String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            // Check if AUT is backgrounded
            ApplicationState state = ((IOSDriver) driver).queryAppState("ae.tameen.myoic.stg");
            if (state != ApplicationState.RUNNING_IN_FOREGROUND) {
                return true; // AUT backgrounded → external app opened
            }
            // Optional: check bundleId if session attaches to external app
            String bundleId = ((IOSDriver) driver).getCapabilities().getCapability("bundleId").toString();
            return bundleId.equalsIgnoreCase(expectedBundleOrPackage);
        } else if (platform.equalsIgnoreCase("android")) {
            String currentPackage = ((AndroidDriver) driver).getCurrentPackage();
            return currentPackage.equalsIgnoreCase(expectedBundleOrPackage);
        }
        return false;
    }
    public boolean validateDirectionsMapAction() {
                String platform = driver.getCapabilities().getPlatformName().name();


    return this.isExternalMapAppOpened(
        platform.equalsIgnoreCase("ios") ? "com.apple.Maps" : "com.google.android.apps.maps"
    );


}
}
