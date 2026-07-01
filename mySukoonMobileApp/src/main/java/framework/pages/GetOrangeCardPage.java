package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class GetOrangeCardPage extends BasePage {

    public GetOrangeCardPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // LOCATORS
    // ================================

    private final By androidScreenTitle = AppiumBy.accessibilityId("Get Orange Card");
    private final By iosScreenTitle = AppiumBy.accessibilityId("Get Orange Card");

    // ================================
    // VALIDATIONS
    // ================================

    public boolean isOrangeCardScreenDisplayed() {
        return isDisplayed(androidScreenTitle, iosScreenTitle);
    }

    public String getOrangeCardScreenTitle() {
        return getText(androidScreenTitle, iosScreenTitle);
    }
}
