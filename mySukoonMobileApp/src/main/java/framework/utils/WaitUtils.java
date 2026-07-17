package framework.utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.function.Function;

public class WaitUtils {

    private static final int DEFAULT_TIMEOUT_SECONDS = 20;
    private static final int FLUENT_TIMEOUT_SECONDS = 20;
    private static final int POLLING_INTERVAL_SECONDS = 1;

    private final AppiumDriver driver;

    public WaitUtils(AppiumDriver driver) {
        this.driver = driver;
    }

    private FluentWait<AppiumDriver> fluentWait() {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS))
                .pollingEvery(Duration.ofSeconds(POLLING_INTERVAL_SECONDS))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);
    }

    // ================================
    // VISIBILITY
    // ================================
    public WebElement waitForVisibility(By locator) {
        return fluentWait().until(d -> {
            WebElement element = d.findElement(locator);
            return element.isDisplayed() ? element : null;
        });
    }

    // ================================
    // CLICKABLE
    // ================================
    public WebElement waitForClickable(By locator) {
        return fluentWait().until(d -> {
            WebElement element = d.findElement(locator);
            return element.isDisplayed() && element.isEnabled() ? element : null;
        });
    }

    // ================================
    // PRESENCE
    // ================================
    public WebElement waitForPresence(By locator) {
        return fluentWait().until(d -> d.findElement(locator));
    }

    public void click(By locator) {
        waitForClickable(locator).click();
    }

    public boolean isVisible(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            return false;
        }
    }

    public void isVisibleAndClick(By locator) {
        waitForVisibility(locator).click();
    }

    // ================================
    // INVISIBILITY
    // ================================
    public boolean waitForInvisibility(By locator) {
        return fluentWait().until(d -> {
            try {
                return !d.findElement(locator).isDisplayed();
            } catch (NoSuchElementException e) {
                return true;
            }
        });
    }

    // ================================
    // TEXT
    // ================================
    public boolean waitForText(By locator, String text) {
        return fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                String value = element.getText();
                return value != null && value.contains(text);
            } catch (NoSuchElementException e) {
                return false;
            }
        });
    }

    // ================================
    // ATTRIBUTE
    // ================================
    public boolean waitForAttribute(By locator, String attribute, String value) {
        return fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                String actual = element.getAttribute(attribute);
                return value == null ? actual == null : value.equals(actual);
            } catch (NoSuchElementException e) {
                return false;
            }
        });
    }

    // ================================
    // PAGE SOURCE CONTAINS
    // ================================
    public boolean waitForPageSourceContains(String text) {
        return fluentWait().until(driver ->
                driver.getPageSource().contains(text)
        );
    }

    // ================================
    // PAGE SOURCE NOT CONTAINS
    // ================================
    public boolean waitForPageSourceNotContains(String text) {
        return fluentWait().until(driver ->
                !driver.getPageSource().contains(text)
        );
    }

   // ================================
// GENERIC WAIT
// ================================
public <T> T waitUntil(Function<? super AppiumDriver, T> condition) {
    return fluentWait().until(condition::apply);
}


    // ================================
    // FLUENT WAIT
    // ================================
    public WebElement fluentWait(By locator) {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(FLUENT_TIMEOUT_SECONDS))
                .pollingEvery(Duration.ofSeconds(POLLING_INTERVAL_SECONDS))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .until(d -> d.findElement(locator));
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
