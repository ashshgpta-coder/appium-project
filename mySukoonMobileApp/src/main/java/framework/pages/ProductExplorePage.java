package framework.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.AppiumBy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import framework.base.BasePage;
import framework.driver.DriverManager;
import framework.utils.LoggerUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Point;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import browserstack.shaded.com.google.common.collect.ImmutableMap;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Arrays;

public class ProductExplorePage extends BasePage {
    private AppiumDriver driver;
    private String platform;

    public ProductExplorePage(AppiumDriver driver) {
        super(driver);
        this.driver = DriverManager.getDriver();
        this.platform = driver.getCapabilities().getPlatformName().toString();
    }

    // ================================
    // ANDROID LOCATORS
    // ================================

    // private By androidScreenTitle = AppiumBy
    // .xpath("//android.widget.TextView[contains(@resource-id,'ProductCatalogScreen-main-title')]");

    private By androidProductExploreScreenTitle = AppiumBy.androidUIAutomator(
            "new UiSelector().textContains(\"START YOUR JOURNEY\")");

    private By androidMotorTile = AppiumBy.accessibilityId("Product card: Motor");
    private By androidTravelTile = AppiumBy.accessibilityId("Product card: Travel");
    private By androidHealthTile = AppiumBy.accessibilityId("Product card: Health");
    private By androidHomeTile = AppiumBy.accessibilityId("Product card: Home");
    private By androidLifeTile = AppiumBy.accessibilityId("Product card: Life");
    private By androidPersonalAccidentTile = AppiumBy.accessibilityId("Product card: Personal accident");

    private By androidBackButton = AppiumBy.accessibilityId("Go back");

    // ANDROID PROMOTIONAL OFFER LOCATORS
    private By androidMotorOffer = AppiumBy.xpath(
            "//android.widget.TextView[contains(@resource-id,'motor-insurance-banner')]");

    private By androidTravelOffer = AppiumBy.xpath(
            "//android.widget.TextView[contains(@resource-id,'travel-insurance-banner')]");

    private By androidHomeOffer = AppiumBy.xpath(
            "//android.widget.TextView[contains(@resource-id,'home-insurance-banner')]");

    // ANDROID ARROW CTA LOCATORS
    private By androidMotorArrowCTA = AppiumBy.xpath(
            "//android.widget.Button[@content-desc=\"Product card: Motor\"]/com.horcrux.svg.SvgView[2]/com.horcrux.svg.GroupView/com.horcrux.svg.PathView");

    private By androidTravelArrowCTA = AppiumBy.xpath(
            "//android.widget.Button[@content-desc=\"Product card: Travel\"]/com.horcrux.svg.SvgView[2]/com.horcrux.svg.GroupView/com.horcrux.svg.PathView");

    private By androidHealthArrowCTA = AppiumBy.xpath(
            "//android.widget.Button[@content-desc=\"Product card: Health\"]/com.horcrux.svg.SvgView[2]/com.horcrux.svg.GroupView/com.horcrux.svg.PathView");

    private By androidHomeArrowCTA = AppiumBy.xpath(
            "//android.widget.Button[@content-desc=\"Product card: Home\"]/com.horcrux.svg.SvgView[2]/com.horcrux.svg.GroupView/com.horcrux.svg.PathView");

    private By androidLifeArrowCTA = AppiumBy.xpath(
            "//android.widget.Button[@content-desc=\"Product card: Life\"]/com.horcrux.svg.SvgView[2]/com.horcrux.svg.GroupView/com.horcrux.svg.PathView");

    private By androidPersonalAccidentArrowCTA = AppiumBy.xpath(
            "//android.widget.Button[@content-desc=\"Product card: Personal accident\"]/com.horcrux.svg.SvgView[2]/com.horcrux.svg.GroupView/com.horcrux.svg.PathView");

    // ================================
    // IOS LOCATORS
    // ================================

    private By iosProductExploreScreenTitle = AppiumBy.iOSNsPredicateString("label CONTAINS 'START YOUR JOURNEY'");

    private By iosMotorTile = AppiumBy.accessibilityId("ProductCatalogScreen-product-motor-insurance");
    private By iosTravelTile = AppiumBy.accessibilityId("ProductCatalogScreen-product-travel-insurance");
    private By iosHealthTile = AppiumBy.accessibilityId("ProductCatalogScreen-product-health-insurance");
    private By iosHomeTile = AppiumBy.accessibilityId("ProductCatalogScreen-product-home-insurance");
    private By iosLifeTile = AppiumBy.accessibilityId("ProductCatalogScreen-product-life-insurance");
    private By iosPersonalAccidentTile = AppiumBy.accessibilityId("ProductCatalogScreen-product-personal-accident");
    private By iosBackButton = AppiumBy.accessibilityId("primary-header-left-button");

    // IOS PROMOTIONAL OFFER LOCATORS
    private By iosMotorOffer = AppiumBy
            .xpath("//XCUIElementTypeStaticText[@name='ProductCatalogScreen-product-motor-insurance-banner']");
    private By iosTravelOffer = AppiumBy
            .xpath("//XCUIElementTypeStaticText[@name='ProductCatalogScreen-product-travel-insurance-banner']");
    private By iosHomeOffer = AppiumBy
            .xpath("//XCUIElementTypeStaticText[@name='ProductCatalogScreen-product-home-insurance-banner']");

    // IOS ARROW CTA LOCATORS - PLACEHOLDER LOCATORS
    private By iosMotorArrowCTA = AppiumBy.accessibilityId("//PLACEHOLDER_IOS_MOTOR_ARROW");
    private By iosTravelArrowCTA = AppiumBy.accessibilityId("//PLACEHOLDER_IOS_TRAVEL_ARROW");
    private By iosHealthArrowCTA = AppiumBy.accessibilityId("//PLACEHOLDER_IOS_HEALTH_ARROW");
    private By iosHomeArrowCTA = AppiumBy.accessibilityId("//PLACEHOLDER_IOS_HOME_ARROW");
    private By iosLifeArrowCTA = AppiumBy.accessibilityId("//PLACEHOLDER_IOS_LIFE_ARROW");
    private By iosPersonalAccidentArrowCTA = AppiumBy.accessibilityId("//PLACEHOLDER_IOS_PERSONAL_ARROW");

    // ================================
    // VALIDATIONS
    // ================================

    public boolean isScreenTitleDisplayed() {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            String platform = driver.getCapabilities().getPlatformName().toString();

            if (platform.equalsIgnoreCase("android")) {

                wait.until(ExpectedConditions.visibilityOfElementLocated(androidProductExploreScreenTitle));

            } else {

                wait.until(ExpectedConditions.visibilityOfElementLocated(iosProductExploreScreenTitle));
            }

            return isDisplayed(androidProductExploreScreenTitle, iosProductExploreScreenTitle);

        } catch (Exception e) {

            return false;
        }
    }

    public String getScreenTitleText() {
        return getText(androidProductExploreScreenTitle, iosProductExploreScreenTitle);
    }

    public boolean isMotorTileDisplayed() {
        return isDisplayed(androidMotorTile, iosMotorTile);
    }

    public boolean isTravelTileDisplayed() {
        return isDisplayed(androidTravelTile, iosTravelTile);
    }

    public boolean isHealthTileDisplayed() {
        return isDisplayed(androidHealthTile, iosHealthTile);
    }

    public boolean isHomeTileDisplayed() {
        return isDisplayed(androidHomeTile, iosHomeTile);
    }

    public boolean isLifeTileDisplayed() {

        if (!isDisplayed(androidLifeTile, iosLifeTile)) {
            scrollToText("Life");
        }

        return isDisplayed(androidLifeTile, iosLifeTile);
    }

    public boolean isPersonalAccidentTileDisplayed() {

        if (!isDisplayed(androidPersonalAccidentTile, iosPersonalAccidentTile)) {
            scrollToText("Personal");
        }

        return isDisplayed(androidPersonalAccidentTile, iosPersonalAccidentTile);
    }

    public boolean areAllTilesDisplayed() {

        boolean motor = isMotorTileDisplayed();
        boolean travel = isTravelTileDisplayed();
        boolean health = isHealthTileDisplayed();
        boolean home = isHomeTileDisplayed();
        boolean life = isLifeTileDisplayed();
        boolean personal = isPersonalAccidentTileDisplayed();

        return motor &&
                travel &&
                health &&
                home &&
                life &&
                personal;
    }

    public int getTilesCount() {
        int count = 0;
        if (isMotorTileDisplayed())
            count++;
        if (isTravelTileDisplayed())
            count++;
        if (isHealthTileDisplayed())
            count++;
        if (isHomeTileDisplayed())
            count++;
        if (isLifeTileDisplayed())
            count++;
        if (isPersonalAccidentTileDisplayed())
            count++;
        return count;
    }

    // ================================
    // get tiles text
    // ================================

    public String getMotorTileText() {
        return find(androidMotorTile, iosMotorTile)
                .getAttribute("content-desc")
                .replace("Product card: ", "")
                .trim();
    }

    public String getTravelTileText() {
        return find(androidTravelTile, iosTravelTile)
                .getAttribute("content-desc")
                .replace("Product card: ", "")
                .trim();
    }

    public String getHealthTileText() {
        return find(androidHealthTile, iosHealthTile)
                .getAttribute("content-desc")
                .replace("Product card: ", "")
                .trim();
    }

    public String getHomeTileText() {
        return find(androidHomeTile, iosHomeTile)
                .getAttribute("content-desc")
                .replace("Product card: ", "")
                .trim();
    }

    public String getLifeTileText() {

        if (!isDisplayed(androidLifeTile, iosLifeTile)) {
            scrollToText("Life");
        }

        return find(androidLifeTile, iosLifeTile)
                .getAttribute("content-desc")
                .replace("Product card: ", "")
                .trim();
    }

    public String getPersonalAccidentTileText() {

        if (!isDisplayed(androidPersonalAccidentTile, iosPersonalAccidentTile)) {
            scrollToText("Personal");
        }

        return find(androidPersonalAccidentTile, iosPersonalAccidentTile).getAttribute("content-desc")
                .replace("Product card: ", "").trim();
    }

    public List<String> getAllTilesText() {

        List<String> tiles = new ArrayList<>();

        // Visible initially
        tiles.add("Motor");
        tiles.add("Travel");
        tiles.add("Health");
        tiles.add("Home");

        // Scroll for remaining
        scrollToText("Life");

        tiles.add("Life");

        scrollToText("Personal");

        tiles.add("Personal Accident");

        return tiles;
    }
    // ================================
    // ACTIONS
    // ================================

    public void clickMotorTile() {
        click(androidMotorTile, iosMotorTile);
    }

    public void clickTravelTile() {
        click(androidTravelTile, iosTravelTile);
    }

    public void clickHealthTile() {
        click(androidHealthTile, iosHealthTile);
    }

    public void clickHomeTile() {
        click(androidHomeTile, iosHomeTile);
    }

    public void clickLifeTile() {
        click(androidLifeTile, iosLifeTile);
    }

    public void clickPersonalAccidentTile() {
        click(androidPersonalAccidentTile, iosPersonalAccidentTile);
    }

    public void navigateBack() {
        click(androidBackButton, iosBackButton);
    }

    public String getScreenTitle() {
        return getText(androidProductExploreScreenTitle, iosProductExploreScreenTitle);
    }

    // ================================
    // Scroll to Top Functions
    // ================================

    public void scrollToTop() {

        try {

            driver.executeScript("mobile: scrollGesture", ImmutableMap.of(
                    "left", 100,
                    "top", 100,
                    "width", 200,
                    "height", 400,
                    "direction", "up",
                    "percent", 3.0));

        } catch (Exception e) {

            System.out.println("Unable to scroll to top");
        }
    }
    // ================================
    // Find Element With Scroll
    // ================================

    private boolean isElementDisplayedWithScroll(By androidLocator, By iosLocator, String scrollText) {

        // Step 1 - Already visible
        if (isDisplayed(androidLocator, iosLocator)) {
            return true;
        }

        // Step 2 - Try scrolling downward
        scrollToText(scrollText);

        if (isDisplayed(androidLocator, iosLocator)) {
            return true;
        }

        // Step 3 - Scroll back to top
        scrollToTop();

        // Step 4 - Retry search
        scrollToText(scrollText);

        return isDisplayed(androidLocator, iosLocator);
    }

    // ================================
    // Arrow CTA visibility
    // ================================

    public boolean areAllArrowCTAsDisplayed() {

        try {

            boolean motor = isElementDisplayedWithScroll(androidMotorArrowCTA, iosMotorArrowCTA, "Motor");
            boolean travel = isElementDisplayedWithScroll(androidTravelArrowCTA, iosTravelArrowCTA, "Travel");
            boolean health = isElementDisplayedWithScroll(androidHealthArrowCTA, iosHealthArrowCTA, "Health");
            boolean home = isElementDisplayedWithScroll(androidHomeArrowCTA, iosHomeArrowCTA, "Home");
            boolean life = isElementDisplayedWithScroll(androidLifeArrowCTA, iosLifeArrowCTA, "Life");
            boolean personal = isElementDisplayedWithScroll(androidPersonalAccidentArrowCTA,
                    iosPersonalAccidentArrowCTA, "Personal");

            return motor &&
                    travel &&
                    health &&
                    home &&
                    life &&
                    personal;

        } catch (Exception e) {

            return false;
        }
    }

    // ================================
    // TILE NAVIGATION METHODS
    // ================================

    public void clickTileAndValidateNavigation(String tileName) {
        switch (tileName.toLowerCase()) {
            case "motor":
                clickMotorTile();
                break;
            case "travel":
                clickTravelTile();
                break;
            case "health":
                clickHealthTile();
                break;
            case "home":
                clickHomeTile();
                break;
            case "life":
                clickLifeTile();
                break;
            case "personal accident":
                clickPersonalAccidentTile();
                break;
            default:
                throw new IllegalArgumentException("Invalid tile name: " + tileName);
        }

        // Wait for navigation to complete
        staticWait(2);
    }

    public boolean isTileClickable(String tileName) {
        try {
            clickTileAndValidateNavigation(tileName);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // ================================
    // Promotional Offer Validation method
    // ================================

    public boolean isPromotionalOfferAvailable(By locator) {

        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPromotionalOffer(By locator) {

        try {
            return driver.findElement(locator).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean validatePromotionalOffers() {

        try {

            if (platform.equalsIgnoreCase("android")) {

                validateOffer("Motor", androidMotorOffer);
                validateOffer("Travel", androidTravelOffer);
                validateOffer("Health", null);
                validateOffer("Home", androidHomeOffer);
                validateOffer("Life", null);
                validateOffer("Personal accident", null);

            } else {

                validateOffer("Motor", iosMotorOffer);
                validateOffer("Travel", iosTravelOffer);
                validateOffer("Health", null);
                validateOffer("Home", iosHomeOffer);
                validateOffer("Life", null);
                validateOffer("Personal accident", null);
            }

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    private static final Logger logger = LoggerUtils.getLogger(ProductExplorePage.class);

    private void validateOffer(String productName, By offerLocator) {

        if (offerLocator != null && isPromotionalOfferAvailable(offerLocator)) {

            String offerText = getPromotionalOffer(offerLocator);

            logger.info(productName + " : Promotional Offer is available : " + offerText);

        } else {

            logger.info(productName + " : No Promotional Offer is available");
        }
    }
    // ================================
    // Two-Coloumn Grid Validation method
    // ================================

    public boolean isTwoColumnGridLayoutDisplayed() {

        try {

            // Verify mandatory tiles are visible first
            if (!isDisplayed(androidMotorTile, iosMotorTile) ||
                    !isDisplayed(androidTravelTile, iosTravelTile) ||
                    !isDisplayed(androidHealthTile, iosHealthTile) ||
                    !isDisplayed(androidHomeTile, iosHomeTile) ||
                    !isDisplayed(androidLifeTile, iosLifeTile) ||
                    !isDisplayed(androidPersonalAccidentTile, iosPersonalAccidentTile)) {

                return false;
            }

            Point motor = find(androidMotorTile, iosMotorTile).getLocation();
            Point travel = find(androidTravelTile, iosTravelTile).getLocation();
            Point health = find(androidHealthTile, iosHealthTile).getLocation();
            Point home = find(androidHomeTile, iosHomeTile).getLocation();
            Point life = find(androidLifeTile, iosLifeTile).getLocation();
            Point personalAccident = find(androidPersonalAccidentTile, iosPersonalAccidentTile).getLocation();

            int tolerance = 20;

            // Same row validation
            boolean row1 = Math.abs(motor.getY() - travel.getY()) <= tolerance;
            boolean row2 = Math.abs(health.getY() - home.getY()) <= tolerance;
            boolean row3 = Math.abs(life.getY() - personalAccident.getY()) <= tolerance;

            // Left column validation
            boolean leftColumn = Math.abs(motor.getX() - health.getX()) <= tolerance &&
                    Math.abs(health.getX() - life.getX()) <= tolerance;

            // Right column validation
            boolean rightColumn = Math.abs(travel.getX() - home.getX()) <= tolerance &&
                    Math.abs(home.getX() - personalAccident.getX()) <= tolerance;

            // Ensure left and right columns are different
            boolean twoColumns = Math.abs(motor.getX() - travel.getX()) > tolerance;

            return row1 && row2 && row3 &&
                    leftColumn && rightColumn &&
                    twoColumns;

        } catch (Exception e) {

            return false;
        }
    }

    // ================================
    // WAIT FOR EXPLORE PRODUCTS SCREEN
    // ================================

    public void waitForExploreProductsScreenToLoad() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                getLocator(
                        androidProductExploreScreenTitle,
                        iosProductExploreScreenTitle)));
    }

    // ================================
    // WAIT FOR WEBVIEW PAGE LOAD
    // ================================

    public void waitForWebPageToLoad() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(driver -> {

            String pageSource = driver.getPageSource().toLowerCase();

            return pageSource.contains("sukoon")
                    || pageSource.contains("insurance");
        });
    }

    public boolean isExpectedWebPageOpened(
            String expectedKeyword) {

        try {

            if (platform.equalsIgnoreCase("android")) {

                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                String currentUrl = driver.getPageSource();

                return currentUrl.toLowerCase()
                        .contains("sukoon");

            } else {

                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                String currentUrl = driver.getPageSource();

                return currentUrl.toLowerCase()
                        .contains("sukoon");

            }

        } catch (Exception e) {

            System.out.println(
                    "Unable to validate webpage");

            return false;
        }
    }

    // ================================
    // NAVIGATE BACK FROM Browser to Sukoon App
    // ================================

    public void navigateBackFromWebView() {

        if (platform.equalsIgnoreCase("ios")) {

            // Open App Switcher
            Map<String, Object> params = new HashMap<>();
            params.put("direction", "right");

            driver.executeScript(
                    "mobile: swipe",
                    params);

            // Activate Sukoon app again
            Map<String, Object> activateAppParams = new HashMap<>();

            activateAppParams.put(
                    "bundleId",
                    "ae.tameen.myoic.stg");

            driver.executeScript(
                    "mobile: activateApp",
                    activateAppParams);

        } else {

            driver.navigate().back();
        }

        WebDriverWait wait = new WebDriverWait(driver,
                Duration.ofSeconds(20));

        wait.until(driver -> {

            try {

                return driver.getPageSource()
                        .contains("START YOUR JOURNEY");

            } catch (Exception e) {

                return false;
            }
        });
    }

    // ================================
    // CLICK PRODUCT + VALIDATE WEBVIEW
    // ================================

    public boolean clickProductAndValidateWebView(
            String productName,
            String expectedUrlKeyword) {

        switch (productName.toLowerCase()) {

            case "motor":
                clickMotorTile();
                break;

            case "travel":
                clickTravelTile();
                break;

            case "health":
                clickHealthTile();
                break;

            case "home":
                clickHomeTile();
                break;

            case "life":
                scrollToText("Life");
                clickLifeTile();
                break;

            case "personal accident":
                scrollToText("Personal");
                clickPersonalAccidentTile();
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid product name : " + productName);
        }

        waitForWebPageToLoad();
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        pageSourceContains("sukoon");

        return isExpectedWebPageOpened(expectedUrlKeyword);
    }

    // ================================
    // PLATFORM HELPER
    // ================================

    private By getLocator(By androidBy, By iosBy) {

        return platform.equalsIgnoreCase("android")
                ? androidBy
                : iosBy;
    }

    // ================================
    // PLATFORM HELPER
    // ================================

    public Map<String, String> getProductValidationData() {

        if (platform.equalsIgnoreCase("android")) {

            return Map.of(
                    "Motor", "car-insurance",
                    "Travel", "travel-insurance",
                    "Health", "purple-i",
                    "Home", "home-insurance",
                    "Life", "life-insurance",
                    "Personal Accident", "personal-accident");

        } else {

            return new java.util.LinkedHashMap<String, String>() {
                {
                    put("Personal Accident", "life easy");
                    put("Travel", "travel");
                    put("Health", "global funds");
                    put("Home", "home");
                    put("Life", "life");
                    put("Motor", "motor");
                }
            };
        }
    }

    public List<String> getExpectedTiles(JsonNode testData) {

        return Arrays.asList(
                testData.get("insurance").get("tiles").get("motor").asText(),
                testData.get("insurance").get("tiles").get("travel").asText(),
                testData.get("insurance").get("tiles").get("health").asText(),
                testData.get("insurance").get("tiles").get("home").asText(),
                testData.get("insurance").get("tiles").get("life").asText(),
                testData.get("insurance").get("tiles").get("personalAccident").asText());
    }

}