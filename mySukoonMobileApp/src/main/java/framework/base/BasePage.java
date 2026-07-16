package framework.base;

import framework.utils.WaitUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.HasOnScreenKeyboard;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.Point;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class BasePage {

    protected final AppiumDriver driver;
    protected final WaitUtils waitUtils;

    // ================================
    // CONSTRUCTOR
    // ================================
    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public AppiumDriver getDriver() {
        return driver;
    }

    // ================================
    // PLATFORM HELPERS
    // ================================
    protected boolean isAndroid() {
        return driver.getCapabilities()
                .getPlatformName()
                .name()
                .equalsIgnoreCase("android");
    }

    protected boolean isIOS() {
        return driver.getCapabilities()
                .getPlatformName()
                .name()
                .equalsIgnoreCase("ios");
    }

    protected String getPlatformName() {
        return driver.getCapabilities()
                .getPlatformName()
                .name();
    }

    // ================================
    // GET PLATFORM LOCATOR
    // ================================
    protected By getLocator(By androidBy, By iosBy) {
        if (isAndroid()) {
            return androidBy;
        }

        if (isIOS()) {
            return iosBy;
        }

        throw new IllegalArgumentException(
                "Unsupported platform: " + getPlatformName()
        );
    }

    // ================================
    // FIND / WAIT METHODS
    // ================================
    protected WebElement find(By androidBy, By iosBy) {
        return waitForVisibility(androidBy, iosBy);
    }

    protected WebElement waitForVisibility(By androidBy, By iosBy) {
        return waitUtils.waitForVisibility(getLocator(androidBy, iosBy));
    }

    protected WebElement waitForClickable(By androidBy, By iosBy) {
        return waitUtils.waitForClickable(getLocator(androidBy, iosBy));
    }

    protected WebElement waitForPresence(By androidBy, By iosBy) {
        return waitUtils.waitForPresence(getLocator(androidBy, iosBy));
    }

    protected boolean waitForInvisibility(By androidBy, By iosBy) {
        return waitUtils.waitForInvisibility(getLocator(androidBy, iosBy));
    }

    protected boolean waitForText(By androidBy, By iosBy, String text) {
        return waitUtils.waitForText(getLocator(androidBy, iosBy), text);
    }

    protected boolean waitForAttribute(By androidBy, By iosBy, String attribute, String value) {
        return waitUtils.waitForAttribute(getLocator(androidBy, iosBy), attribute, value);
    }

    // ================================
    // BASIC ACTIONS
    // ================================
    protected void click(By androidBy, By iosBy) {
        waitForClickable(androidBy, iosBy).click();
    }

    protected void click(By locator) {
        waitUtils.click(locator);
    }

    protected boolean isVisible(By locator) {
        return waitUtils.isVisible(locator);
    }

    protected void isVisibleAndClick(By locator) {
        waitUtils.isVisibleAndClick(locator);
    }

    protected void type(By androidBy, By iosBy, String text) {
        WebElement element = waitForClickable(androidBy, iosBy);
        element.click();
        element.clear();
        element.sendKeys(text);
    }

    protected void clear(By androidBy, By iosBy) {
        waitForClickable(androidBy, iosBy).clear();
    }

    protected String getText(By androidBy, By iosBy) {
        return waitForVisibility(androidBy, iosBy).getText();
    }

    protected String getAttribute(By androidBy, By iosBy, String attribute) {
        return waitForVisibility(androidBy, iosBy).getAttribute(attribute);
    }

    protected boolean isDisplayed(By androidBy, By iosBy) {
        try {
            return waitForVisibility(androidBy, iosBy).isDisplayed();
        } catch (NoSuchElementException | TimeoutException | StaleElementReferenceException e) {
            return false;
        }
    }

    protected boolean isElementPresent(By androidBy, By iosBy) {
        try {
            waitForPresence(androidBy, iosBy);
            return true;
        } catch (NoSuchElementException | TimeoutException | StaleElementReferenceException e) {
            return false;
        }
    }

    protected boolean isElementPresent(By locator) {
        try {
            waitUtils.waitForPresence(locator);
            return true;
        } catch (NoSuchElementException | TimeoutException | StaleElementReferenceException e) {
            return false;
        }
    }

    // ================================
    // PAGE SOURCE VALIDATION
    // ================================
    protected boolean pageSourceContains(String text) {
        return waitUtils.waitForPageSourceContains(text);
    }

    protected boolean pageSourceDoesNotContain(String text) {
        return waitUtils.waitForPageSourceNotContains(text);
    }

    // ================================
    // TEMP COMPATIBILITY WAIT
    // ================================
    /*
     * Temporary compatibility wrapper.
     * Existing pages/tests are still using staticWait().
     * We will gradually replace these calls with proper explicit waits.
     */
    @Deprecated
    public void staticWait(int seconds) {
        waitUtils.waitForSeconds(seconds);
    }

    // ================================
    // NAVIGATION HELPERS
    // ================================
   
public void navigateBack() {
    driver.navigate().back();
}


    protected void activateIosApp(String bundleId) {
        if (!isIOS()) {
            return;
        }

        Map<String, Object> params = new HashMap<>();
        params.put("bundleId", bundleId);
        driver.executeScript("mobile: activateApp", params);
    }

    // ================================
    // KEYBOARD HELPERS
    // ================================
    public void closeKeyboardIfVisible() {
        if (!isKeyboardVisible()) {
            return;
        }

        boolean dismissed = false;

        if (isIOS()) {
            dismissed = tryKeyboardDismiss("iOS hideKeyboard()", () -> ((IOSDriver) driver).hideKeyboard());
            if (!dismissed) dismissed = tryKeyboardDismiss("iOS tap outside", () -> {
                Dimension size = driver.manage().window().getSize();
                tapAt(Math.max(10, size.getWidth() / 2), Math.max(10, size.getHeight() / 4));
            });
        } else {
            dismissed = tryKeyboardDismiss("Android navigate back", () -> driver.navigate().back());
            if (!dismissed) dismissed = tryKeyboardDismiss("Android tap outside", () -> {
                Dimension size = driver.manage().window().getSize();
                tapAt(Math.max(10, size.getWidth() / 2), Math.max(10, size.getHeight() / 4));
            });
        }

        if (isKeyboardVisible()) {
            throw new IllegalStateException("Keyboard is still visible after all dismissal attempts");
        }
    }

    private boolean isKeyboardVisible() {
        try {
            if (driver instanceof HasOnScreenKeyboard keyboardDriver) {
                return keyboardDriver.isKeyboardShown();
            }
        } catch (Exception e) {
            return true;
        }

        return false;
    }

    private boolean tryKeyboardDismiss(String step, Runnable action) {
        if (!isKeyboardVisible()) {
            return true;
        }

        try {
            System.out.println("Keyboard dismiss attempt: " + step);
            action.run();
            return !isKeyboardVisible();
        } catch (Exception e) {
            System.out.println("Keyboard dismiss failed at step: " + step);
            return false;
        }
    }

    // ================================
    // TAP HELPERS
    // ================================
    protected void tap(By androidBy, By iosBy) {
        WebElement element = waitForClickable(androidBy, iosBy);
        tap(element);
    }

    protected void tap(By locator) {
        WebElement element = waitUtils.waitForClickable(locator);
        tap(element);
    }

    protected void tap(WebElement element) {
        Point point = element.getLocation();
        Dimension size = element.getSize();

        int centerX = point.getX() + (size.getWidth() / 2);
        int centerY = point.getY() + (size.getHeight() / 2);

        tapAt(centerX, centerY);
    }

    protected void tapAt(int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence tap = new Sequence(finger, 1);
        tap.addAction(
                finger.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        x,
                        y
                )
        );
        tap.addAction(
                finger.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()
                )
        );
        tap.addAction(new Pause(finger, Duration.ofMillis(150)));
        tap.addAction(
                finger.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()
                )
        );

        driver.perform(Collections.singletonList(tap));
    }

    // ================================
    // SCROLL HELPERS
    // ================================
    protected void scrollDown() {
        Dimension size = driver.manage().window().getSize();

        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.3);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(
                finger.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        startX,
                        startY
                )
        );
        swipe.addAction(
                finger.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()
                )
        );
        swipe.addAction(
                finger.createPointerMove(
                        Duration.ofMillis(500),
                        PointerInput.Origin.viewport(),
                        startX,
                        endY
                )
        );
        swipe.addAction(
                finger.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()
                )
        );

        driver.perform(Collections.singletonList(swipe));
    }

    protected void scrollUp() {
        Dimension size = driver.manage().window().getSize();

        int startX = size.width / 2;
        int startY = (int) (size.height * 0.3);
        int endY = (int) (size.height * 0.8);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(
                finger.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        startX,
                        startY
                )
        );
        swipe.addAction(
                finger.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()
                )
        );
        swipe.addAction(
                finger.createPointerMove(
                        Duration.ofMillis(500),
                        PointerInput.Origin.viewport(),
                        startX,
                        endY
                )
        );
        swipe.addAction(
                finger.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()
                )
        );

        driver.perform(Collections.singletonList(swipe));
    }

    protected void scrollToText(String text) {
        if (isAndroid()) {
            scrollToTextAndroid(text);
            return;
        }

        scrollToTextIOS(text);
    }

    protected void scrollToTextAndroid(String text) {
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".scrollIntoView(new UiSelector().textContains(\""
                                + text
                                + "\"))"
                )
        );
    }

    protected void scrollToTextIOS(String text) {
        Map<String, Object> params = new HashMap<>();
        params.put("direction", "down");
        params.put("predicateString", "label CONTAINS '" + text + "' OR name CONTAINS '" + text + "'");

        driver.executeScript("mobile: scroll", params);
    }

    protected void scrollToBottomIOS() {
        if (!isIOS()) {
            return;
        }

        Map<String, Object> params = new HashMap<>();
        params.put("direction", "up");
        params.put("velocity", 1200);

        driver.executeScript("mobile: swipe", params);
    }

    protected void scrollUntilVisible(By androidBy, By iosBy, int maxScrolls) {
        By locator = getLocator(androidBy, iosBy);

        for (int i = 0; i < maxScrolls; i++) {
            if (isElementPresent(locator)) {
                return;
            }

            scrollDown();
        }

        throw new NoSuchElementException(
                "Element not found after scrolling: " + locator
        );
    }

    protected void scrollDownUntilPageSourceContains(String text, int maxScrolls) {
        for (int i = 0; i < maxScrolls; i++) {
            if (driver.getPageSource().contains(text)) {
                return;
            }

            scrollDown();
        }

        throw new NoSuchElementException(
                "Text not found after scrolling: " + text
        );
    }

    // ================================
// SCROLL LEFT (CAROUSEL)
// ================================
public void scrollLeft() {
    Dimension size = driver.manage().window().getSize();

    int startX = (int) (size.width * 0.8);
    int endX = (int) (size.width * 0.2);
    int y = size.height / 2;

    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

    Sequence swipe = new Sequence(finger, 1);
    swipe.addAction(
            finger.createPointerMove(
                    Duration.ZERO,
                    PointerInput.Origin.viewport(),
                    startX,
                    y
            )
    );
    swipe.addAction(
            finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg())
    );
    swipe.addAction(
            finger.createPointerMove(
                    Duration.ofMillis(500),
                    PointerInput.Origin.viewport(),
                    endX,
                    y
            )
    );
    swipe.addAction(
            finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg())
    );

    driver.perform(Collections.singletonList(swipe));
}
}
