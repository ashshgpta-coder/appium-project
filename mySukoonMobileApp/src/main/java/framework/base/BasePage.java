package framework.base;

import framework.utils.WaitUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class BasePage {

    protected AppiumDriver driver;
    protected WaitUtils waitUtils;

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
    // GET PLATFORM LOCATOR
    // ================================

    private By getLocator(By androidBy, By iosBy) {

        String platform = driver.getCapabilities().getPlatformName().name();

        return platform.equalsIgnoreCase("android") ? androidBy : iosBy;
    }

    // ================================
    // FIND ELEMENT
    // ================================

    protected WebElement find(By androidBy, By iosBy) {

        By locator = getLocator(androidBy, iosBy);

        return waitUtils.waitForVisibility(locator);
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

    // ================================
    // CLICK
    // ================================

    protected void click(By androidBy, By iosBy) {

        By locator = getLocator(androidBy, iosBy);

        waitUtils.waitForClickable(locator).click();
    }

    // ================================
    // TYPE
    // ================================

    protected void type(By androidBy, By iosBy, String text) {

        WebElement element = find(androidBy, iosBy);

        element.clear();

        element.sendKeys(text);
    }

    // ================================
    // CLEAR FIELD
    // ================================

    protected void clear(By androidBy, By iosBy) {

        find(androidBy, iosBy).clear();
    }

    // ================================
    // GET TEXT
    // ================================

    protected String getText(By androidBy, By iosBy) {

        return find(androidBy, iosBy).getText();
    }

    // ================================
    // GET ATTRIBUTE
    // ================================

    protected String getAttribute(By androidBy, By iosBy, String attribute) {

        return find(androidBy, iosBy).getAttribute(attribute);
    }

    // ================================
    // IS DISPLAYED
    // ================================

    protected boolean isDisplayed(By androidBy, By iosBy) {

        try {

            return find(androidBy, iosBy).isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }

    // ================================
    // WAIT FOR TEXT
    // ================================

    protected boolean waitForText(By androidBy, By iosBy, String text) {

        By locator = getLocator(androidBy, iosBy);

        return waitUtils.waitForText(locator, text);
    }

    // ================================
    // WAIT FOR ATTRIBUTE
    // ================================

    protected boolean waitForAttribute(By androidBy, By iosBy, String attribute, String value) {

        By locator = getLocator(androidBy, iosBy);

        return waitUtils.waitForAttribute(locator, attribute, value);
    }

    // ================================
    // WAIT FOR INVISIBILITY
    // ================================

    protected boolean waitForInvisibility(By androidBy, By iosBy) {

        By locator = getLocator(androidBy, iosBy);

        return waitUtils.waitForInvisibility(locator);
    }

    // ================================
    // STATIC WAIT
    // ================================

    public void staticWait(int seconds) {

        waitUtils.staticWait(seconds);
    }

    // ================================
    // PAGE SOURCE VALIDATION
    // ================================

    protected boolean pageSourceContains(String text) {

        return waitUtils.waitForPageSourceContains(text);
    }

    // ================================
    // SIMPLE SCROLL PLACEHOLDER
    // ================================

    protected void scrollDown() {

        Dimension size = driver.manage().window().getSize();

        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.3);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                startY));

        swipe.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(500),
                PointerInput.Origin.viewport(),
                startX,
                endY));

        swipe.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    // ================================
    // SCROLL TO TEXT
    // ================================

    protected void scrollToText(String text) {

        try {

            driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" + ".scrollIntoView(new UiSelector().textContains(\"" + text + "\"))"));

        } catch (Exception e) {

            System.out.println("Unable to scroll to text: " + text);
        }
    }
}

/*
 * package framework.base;
 *
 * import io.appium.java_client.AppiumDriver;
 *
 * import org.openqa.selenium.By;
 * import org.openqa.selenium.WebElement;
 * import org.openqa.selenium.support.ui.ExpectedConditions;
 * import org.openqa.selenium.support.ui.WebDriverWait;
 *
 * import java.time.Duration;
 *
 * public class BasePage {
 *
 * protected AppiumDriver driver;
 * protected WebDriverWait wait;
 * protected String platform;
 *
 * public BasePage(AppiumDriver driver) {
 * this.driver = driver;
 * this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
 * this.platform =
 * driver.getCapabilities().getPlatformName().toString().toLowerCase();
 * }
 *
 * protected WebElement find(By androidBy, By iosBy) {
 * if (platform.contains("android")) {
 * return wait.until(ExpectedConditions.presenceOfElementLocated(androidBy));
 * } else {
 * return wait.until(ExpectedConditions.presenceOfElementLocated(iosBy));
 * }
 * }
 *
 * protected void click(By androidBy, By iosBy) {
 * WebElement element;
 * if (platform.contains("android")) {
 * element = wait.until(ExpectedConditions.elementToBeClickable(androidBy));
 * } else {
 * element = wait.until(ExpectedConditions.elementToBeClickable(iosBy));
 * }
 * element.click();
 * }
 *
 * protected void type(By androidBy, By iosBy, String text) {
 * WebElement element;
 * if (platform.contains("android")) {
 * element = wait.until(ExpectedConditions.elementToBeClickable(androidBy));
 * } else {
 * element = wait.until(ExpectedConditions.elementToBeClickable(iosBy));
 * }
 * element.clear();
 * element.sendKeys(text);
 * }
 *
 * protected boolean isDisplayed(By androidBy, By iosBy) {
 * try {
 * if (platform.contains("android")) {
 * wait.until(ExpectedConditions.presenceOfElementLocated(androidBy));
 * } else {
 * wait.until(ExpectedConditions.presenceOfElementLocated(iosBy));
 * }
 * return true;
 * } catch (Exception e) {
 * return false;
 * }
 * }
 * }
 */
