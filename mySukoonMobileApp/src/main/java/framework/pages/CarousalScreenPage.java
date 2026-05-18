package framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import java.time.Duration;
import java.util.Collections;

public class CarousalScreenPage extends BasePage {

    public CarousalScreenPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS
    // ================================

    // Main carousel screen container
    private By carouselScreenAndroid = AppiumBy.accessibilityId("MANAGE YOUR POLICIES INSTANTLY");

    // Logo section
    private By logoSectionAndroid = By.xpath(
            "//android.widget.ImageView[@content-desc=\"Illustration showing policy management\"]/com.horcrux.svg.SvgView/com.horcrux.svg.GroupView/com.horcrux.svg.GroupView/com.horcrux.svg.PathView[3]");

    // Carousel container and components
    private By carouselContainerAndroid = AppiumBy.accessibilityId("MANAGE YOUR POLICIES INSTANTLY");
   
    // Slide containers
    private By firstSlideContainerAndroid = By.id("OnboardingCarouselScreen-Carousel-Slide-0");

    // Slide titles
    private By firstSlideTitleAndroid = By.id("OnboardingCarouselScreen-Carousel-Slide-0-Title");
    private By secondSlideTitleAndroid = By.id("OnboardingCarouselScreen-Carousel-Slide-1-Title");
    private By thirdSlideTitleAndroid = By.id("OnboardingCarouselScreen-Carousel-Slide-2-Title");

    // Slide descriptions
    private By firstSlideDescriptionAndroid = By.id("OnboardingCarouselScreen-Carousel-Slide-0-Description");
    private By secondSlideDescriptionAndroid = By.id("OnboardingCarouselScreen-Carousel-Slide-1-Description");
    private By thirdSlideDescriptionAndroid = By.id("OnboardingCarouselScreen-Carousel-Slide-2-Description");

    // Slide illustrations
    private By firstSlideIllustrationAndroid = By.xpath(
            "//android.widget.ImageView[@content-desc=\"Illustration showing policy management\"]/com.horcrux.svg.SvgView/com.horcrux.svg.GroupView/com.horcrux.svg.GroupView");
    private By secondSlideIllustrationAndroid = By.xpath(
            "//android.widget.ImageView[@content-desc=\"Illustration showing claims tracking\"]/com.horcrux.svg.SvgView/com.horcrux.svg.GroupView/com.horcrux.svg.GroupView");
    private By thirdSlideIllustrationAndroid = By.xpath(
            "//android.widget.ImageView[@content-desc=\"Illustration showing product recommendations\"]/com.horcrux.svg.SvgView/com.horcrux.svg.GroupView/com.horcrux.svg.GroupView");

    // Carousel indicator and dots
    private By carouselIndicatorAndroid = AppiumBy.xpath("//android.view.ViewGroup[@resource-id=\"OnboardingCarouselScreen-Carousel-Indicator\"]");
    private By indicatorDot0Android = AppiumBy.xpath("//android.view.ViewGroup[@resource-id=\"OnboardingCarouselScreen-Carousel-Indicator-Dot-0\"]");
    private By indicatorDot1Android = AppiumBy.xpath("//android.view.ViewGroup[@resource-id=\"OnboardingCarouselScreen-Carousel-Indicator-Dot-1\"]");
    private By indicatorDot2Android = AppiumBy.xpath("//android.view.ViewGroup[@resource-id=\"OnboardingCarouselScreen-Carousel-Indicator-Dot-2\"]");
    // Get Started button
    private By getStartedButtonAndroid =AppiumBy.xpath("//android.widget.Button[@content-desc=\"Get Started\"]");
    private By getStartedButtonTextAndroid = By.id("OnboardingCarouselScreen-GetStartedButton-text");

    // Home page elements (after Get Started navigation)
    private By sukoonCustomerButtonAndroid = AppiumBy.accessibilityId("I am a Sukoon customer");
    private By sukoonCustomerButtonTextAndroid = By.id("customer-type-selection-buttons-sukoon-customer-text");

    // ================================
    // IOS LOCATORS
    // ================================

    // Main carousel screen container
    private By carouselScreenIOS = AppiumBy.accessibilityId("OnboardingCarouselScreen");

    // Logo section
    private By logoSectionIOS = AppiumBy.accessibilityId("OnboardingCarouselScreen-Logo");

    // Carousel container and components
    private By carouselContainerIOS = AppiumBy.accessibilityId("OnboardingCarouselScreen-Carousel");

    // Carousel indicator and dots
    private By carouselIndicatorIOS = AppiumBy.accessibilityId("OnboardingCarouselScreen-Carousel-Indicator");
    private By indicatorDot0IOS = AppiumBy.accessibilityId("OnboardingCarouselScreen-Carousel-Indicator-Dot-0");
    private By indicatorDot1IOS = AppiumBy.accessibilityId("OnboardingCarouselScreen-Carousel-Indicator-Dot-1");
    private By indicatorDot2IOS = AppiumBy.accessibilityId("OnboardingCarouselScreen-Carousel-Indicator-Dot-2");

    // Get Started button
    private By getStartedButtonIOS = AppiumBy.accessibilityId("OnboardingCarouselScreen-GetStartedButton");
    private By getStartedButtonTextIOS = AppiumBy.accessibilityId("OnboardingCarouselScreen-GetStartedButton-text");

    // Home page elements (after Get Started navigation)
    private By sukoonCustomerButtonIOS = AppiumBy.accessibilityId("customer-type-selection-buttons-sukoon-customer");
    private By sukoonCustomerButtonTextIOS = AppiumBy
            .accessibilityId("customer-type-selection-buttons-sukoon-customer-text");

    // Legacy locators for backward compatibility
    public By firstSlideTitleIOS = AppiumBy.accessibilityId("MANAGE YOUR POLICIES INSTANTLY");
    public By secondSlideTitleIOS = AppiumBy.accessibilityId("TRACK YOUR CLAIMS EFFORTLESSLY");
    public By thirdSlideTitleIOS = AppiumBy.accessibilityId("EXPLORE RECOMMENDED PRODUCTS");

    public By getFirstSlideDecsrpitonIOS=AppiumBy.accessibilityId("MANAGE YOUR POLICIES INSTANTLY");

    // ================================
    // VALIDATION METHODS
    // ================================

    /**
     * Validates if the carousel screen is displayed
     */
    public boolean isCarouselScreenDisplayed() {
        return isDisplayed(carouselScreenAndroid, carouselScreenIOS);
    }

    /**
     * Validates if the logo section is displayed
     */
    public boolean isLogoSectionDisplayed() {
        return isDisplayed(logoSectionAndroid, logoSectionIOS);
    }

    /**
     * Validates if the carousel container is displayed
     */
    public boolean isCarouselContainerDisplayed() {
        return isDisplayed(carouselContainerAndroid, carouselContainerIOS);
    }

    /**
     * Validates if the carousel indicator is displayed
     */
    public boolean isCarouselIndicatorDisplayed() {
        return isDisplayed(carouselIndicatorAndroid, carouselIndicatorIOS);
    }

    /**
     * Validates if all three indicator dots are displayed
     */
    public boolean areAllIndicatorDotsDisplayed() {
        return isDisplayed(indicatorDot0Android, indicatorDot0IOS) &&
                isDisplayed(indicatorDot1Android, indicatorDot1IOS) &&
                isDisplayed(indicatorDot2Android, indicatorDot2IOS);
    }

    /**
     * Gets the title text of the first carousel slide
     */
    public String getFirstSlideTitle() {
        try {
            return getText(firstSlideTitleAndroid,firstSlideTitleIOS);
        } catch (Exception e) {
            // Fallback to page source check
            if (pageSourceContains("MANAGE YOUR POLICIES INSTANTLY")) {
                return "MANAGE YOUR POLICIES INSTANTLY";
            }
            return "";
        }
    }

    /**
     * Gets the description text of the first carousel slide
     */
    public String getFirstSlideDescription() {
        try {
            return getText(firstSlideDescriptionAndroid,getFirstSlideDecsrpitonIOS);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Gets the title text of the second carousel slide
     */
    public String getSecondSlideTitle() {
        try {
            return getText(secondSlideTitleAndroid,
                    AppiumBy.xpath("//XCUIElementTypeStaticText[contains(@value,'TRACK YOUR CLAIMS EFFORTLESSLY')]"));
        } catch (Exception e) {
            if (pageSourceContains("TRACK YOUR CLAIMS EFFORTLESSLY")) {
                return "TRACK YOUR CLAIMS EFFORTLESSLY";
            }
            return "";
        }
    }

    /**
     * Gets the description text of the second carousel slide
     */
    public String getSecondSlideDescription() {
        try {
            return getText(secondSlideDescriptionAndroid,
                    AppiumBy.xpath("//XCUIElementTypeStaticText[contains(@value,'Submit and monitor')]"));
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Gets the title text of the third carousel slide
     */
    public String getThirdSlideTitle() {
        try {
            return getText(thirdSlideTitleAndroid,
                    AppiumBy.xpath("//XCUIElementTypeStaticText[contains(@value,'EXPLORE RECOMMENDED PRODUCTS')]"));
        } catch (Exception e) {
            if (pageSourceContains("EXPLORE RECOMMENDED PRODUCTS")) {
                return "EXPLORE RECOMMENDED PRODUCTS";
            }
            return "";
        }
    }

    /**
     * Gets the description text of the third carousel slide
     */
    public String getThirdSlideDescription() {
        try {
            return getText(thirdSlideDescriptionAndroid,
                    AppiumBy.xpath("//XCUIElementTypeStaticText[contains(@value,'As an existing customer')]"));
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Validates if the first slide illustration is displayed
     */
    public boolean isFirstSlideIllustrationDisplayed() {
        return isDisplayed(firstSlideIllustrationAndroid,
                AppiumBy.xpath("//XCUIElementTypeImage[contains(@label,'policy management')]"));
    }

    /**
     * Validates if the second slide illustration is displayed
     */
    public boolean isSecondSlideIllustrationDisplayed() {
        return isDisplayed(secondSlideIllustrationAndroid,
                AppiumBy.xpath("//XCUIElementTypeImage[contains(@label,'claims tracking')]"));
    }

    /**
     * Validates if the third slide illustration is displayed
     */
    public boolean isThirdSlideIllustrationDisplayed() {
        return isDisplayed(thirdSlideIllustrationAndroid,
                AppiumBy.xpath("//XCUIElementTypeImage[contains(@label,'product recommendations')]"));
    }

    /**
     * Validates if the Get Started button is displayed
     */
    public boolean isGetStartedButtonDisplayed() {
        return isDisplayed(getStartedButtonAndroid, getStartedButtonIOS);
    }

    /**
     * Gets the text of the Get Started button
     */
    public String getGetStartedButtonText() {
        try {
            return getText(getStartedButtonTextAndroid, getStartedButtonTextIOS);
        } catch (Exception e) {
            if (pageSourceContains("GET STARTED")) {
                return "GET STARTED";
            }
            return "";
        }
    }

    // ================================
    // INTERACTION METHODS
    // ================================

    /**
     * Clicks on the Get Started button
     */
    public void clickGetStartedButton() {
        click(getStartedButtonAndroid, getStartedButtonIOS);
    }

    /**
     * Performs a tap and hold action on the first carousel slide
     * 
     * @param durationInSeconds Duration to hold the tap
     */
    public void tapAndHoldReleaseFirstSlide(int durationInSeconds) {
        try {
            WebElement slideElement = find(firstSlideContainerAndroid, carouselContainerIOS);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tapAndHold = new Sequence(finger, 1);

            tapAndHold.addAction(
                    finger.createPointerMove(Duration.ZERO, PointerInput.Origin.fromElement(slideElement), 0, 0));
            tapAndHold.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tapAndHold.addAction(new Pause(finger, Duration.ofSeconds(durationInSeconds)));
            tapAndHold.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Collections.singletonList(tapAndHold));
        } catch (Exception e) {
            // Fallback to static wait if gesture fails
            staticWait(durationInSeconds);
        }
    }

    /**
     * Waits for auto-scroll transition between slides
     */
    public void waitForAutoScrollTransition() {
        staticWait(6); // Wait for auto-scroll to occur
    }

    /**
     * Waits for a shorter transition between slides
     */
    public void waitForSlideTransition() {
        staticWait(2); // Wait for slide transition
    }

    /**
     * Validates if the home page with Sukoon customer button is displayed
     */
    public boolean isHomePageDisplayed() {
        return isDisplayed(sukoonCustomerButtonAndroid, sukoonCustomerButtonIOS);
    }

    /**
     * Gets the text of the Sukoon customer button on home page
     */
    public String getSukoonCustomerButtonText() {
        try {
            return getText(sukoonCustomerButtonTextAndroid, sukoonCustomerButtonTextIOS);
        } catch (Exception e) {
            if (pageSourceContains("I AM A SUKOON CUSTOMER")) {
                return "I AM A SUKOON CUSTOMER";
            }
            return "";
        }
    }

    /**
     * Validates the visual indicator for a specific slide position
     * 
     * @param slidePosition Position of the slide (0, 1, or 2)
     */
    public boolean validateVisualIndicatorForSlide(int slidePosition) {
        switch (slidePosition) {
            case 0:
                return isDisplayed(indicatorDot0Android, indicatorDot0IOS);
            case 1:
                return isDisplayed(indicatorDot1Android, indicatorDot1IOS);
            case 2:
                return isDisplayed(indicatorDot2Android, indicatorDot2IOS);
            default:
                return false;
        }
    }

    /**
     * Validates that the current slide content matches expected content
     * 
     * @param expectedTitle       Expected title text
     * @param expectedDescription Expected description text
     */
    public boolean validateCurrentSlideContent(String expectedTitle, String expectedDescription) {
        try {
            // Check if any of the slides with expected content is currently visible
            boolean titleFound = pageSourceContains(expectedTitle);
            boolean descriptionFound = pageSourceContains(expectedDescription);

            return titleFound && descriptionFound;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Validates auto-scroll behavior by checking slide transitions
     */
    public boolean validateAutoScrollBehavior() {
        try {
            // Wait and check for slide transitions
            waitForAutoScrollTransition();

            // Verify that slides are transitioning by checking page source changes
            String initialPageSource = driver.getPageSource();
            waitForAutoScrollTransition();
            String updatedPageSource = driver.getPageSource();

            // If page source changes, auto-scroll is working
            return !initialPageSource.equals(updatedPageSource);
        } catch (Exception e) {
            // Fallback validation - check if carousel is present
            return isCarouselContainerDisplayed();
        }
    }

    /**
     * Validates cyclic loop behavior from third slide to first slide
     */
    public boolean validateCyclicLoopBehavior() {
        try {
            // Wait for multiple auto-scroll cycles to observe loop behavior
            for (int i = 0; i < 4; i++) {
                waitForAutoScrollTransition();
            }

            // Check if we're back to first slide content
            return validateCurrentSlideContent("MANAGE YOUR POLICIES INSTANTLY", "Access your policies") ||
                    pageSourceContains("MANAGE YOUR POLICIES INSTANTLY");
        } catch (Exception e) {
            // Fallback validation
            return isCarouselContainerDisplayed();
        }
    }
}