package framework.utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.function.Function;

public class WaitUtils {

    private static final int DEFAULT_TIMEOUT_SECONDS = 25;
    private static final int FLUENT_TIMEOUT_SECONDS = 30;
    private static final int POLLING_INTERVAL_SECONDS = 2;

    private final AppiumDriver driver;
    private final WebDriverWait wait;

    public WaitUtils(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS)
        );
    }

    // ================================
    // VISIBILITY
    // ================================
    public WebElement waitForVisibility(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    // ================================
    // CLICKABLE
    // ================================
    public WebElement waitForClickable(By locator) {
        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    // ================================
    // PRESENCE
    // ================================
    public WebElement waitForPresence(By locator) {
        return wait.until(
                ExpectedConditions.presenceOfElementLocated(locator)
        );
    }

    // ================================
    // INVISIBILITY
    // ================================
    public boolean waitForInvisibility(By locator) {
        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }

    // ================================
    // TEXT
    // ================================
    public boolean waitForText(By locator, String text) {
        return wait.until(
                ExpectedConditions.textToBePresentInElementLocated(locator, text)
        );
    }

    // ================================
    // ATTRIBUTE
    // ================================
    public boolean waitForAttribute(By locator, String attribute, String value) {
        return wait.until(
                ExpectedConditions.attributeToBe(locator, attribute, value)
        );
    }

    // ================================
    // PAGE SOURCE CONTAINS
    // ================================
    public boolean waitForPageSourceContains(String text) {
        return wait.until(driver ->
                driver.getPageSource().contains(text)
        );
    }

    // ================================
    // PAGE SOURCE NOT CONTAINS
    // ================================
    public boolean waitForPageSourceNotContains(String text) {
        return wait.until(driver ->
                !driver.getPageSource().contains(text)
        );
    }

   // ================================
// GENERIC WAIT
// ================================
public <T> T waitUntil(Function<? super AppiumDriver, T> condition) {
    return new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(30))
            .pollingEvery(Duration.ofSeconds(2))
            .ignoring(NoSuchElementException.class)
            .ignoring(StaleElementReferenceException.class)
            .until(driver -> condition.apply(driver));
}


    // ================================
    // FLUENT WAIT
    // ================================
    public WebElement fluentWait(By locator) {
        FluentWait<AppiumDriver> fluentWait =
                new FluentWait<>(driver)
                        .withTimeout(Duration.ofSeconds(FLUENT_TIMEOUT_SECONDS))
                        .pollingEvery(Duration.ofSeconds(POLLING_INTERVAL_SECONDS))
                        .ignoring(NoSuchElementException.class)
                        .ignoring(StaleElementReferenceException.class);

        return fluentWait.until(d -> d.findElement(locator));
    }

    // ================================
// TEMP WAIT (SHOULD BE REPLACED)
// ================================
@Deprecated
public void waitForSeconds(int seconds) {
    try {
        Thread.sleep(seconds * 1000L);
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        throw new RuntimeException("Interrupted during wait", e);
    }
}

}