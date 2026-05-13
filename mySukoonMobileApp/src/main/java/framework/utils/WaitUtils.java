package framework.utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private AppiumDriver driver;
    private WebDriverWait wait;

    public WaitUtils(AppiumDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );
    }

    // ================================
    // WAIT FOR VISIBILITY
    // ================================

    public WebElement waitForVisibility(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    // ================================
    // WAIT FOR CLICKABLE
    // ================================

    public WebElement waitForClickable(By locator) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    // ================================
    // WAIT FOR PRESENCE
    // ================================

    public WebElement waitForPresence(By locator) {

        return wait.until(
                ExpectedConditions.presenceOfElementLocated(locator)
        );
    }

    // ================================
    // WAIT FOR INVISIBILITY
    // ================================

    public boolean waitForInvisibility(By locator) {

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }

    // ================================
    // WAIT FOR TEXT
    // ================================

    public boolean waitForText(By locator, String text) {

        return wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        locator,
                        text
                )
        );
    }

    // ================================
    // WAIT FOR ATTRIBUTE
    // ================================

    public boolean waitForAttribute(
            By locator,
            String attribute,
            String value
    ) {

        return wait.until(
                ExpectedConditions.attributeToBe(
                        locator,
                        attribute,
                        value
                )
        );
    }

    // ================================
    // WAIT FOR PAGE SOURCE
    // ================================

    public boolean waitForPageSourceContains(String text) {

        return wait.until(
                driver -> driver.getPageSource().contains(text)
        );
    }

    // ================================
    // STATIC WAIT
    // ================================

    public void staticWait(int seconds) {

        try {

            Thread.sleep(seconds * 1000L);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(
                    "Interrupted during static wait",
                    e
            );
        }
    }

    // ================================
    // FLUENT WAIT
    // ================================

    public WebElement fluentWait(By locator) {

        FluentWait<AppiumDriver> fluentWait =
                new FluentWait<>(driver)
                        .withTimeout(Duration.ofSeconds(30))
                        .pollingEvery(Duration.ofSeconds(2))
                        .ignoring(Exception.class);

        return fluentWait.until(
                d -> d.findElement(locator)
        );
    }
}
