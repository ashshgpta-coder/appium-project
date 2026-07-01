package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class DownloadClaimsGuidePage extends BasePage {

    public DownloadClaimsGuidePage(AppiumDriver driver) {
        super(driver);
    }

    private final By androidScreenTitle = AppiumBy.accessibilityId("Download Claims Guide");
    private final By iosScreenTitle = AppiumBy.accessibilityId("Download Claims Guide");

    public boolean isDownloadClaimsGuideScreenDisplayed() {
        return isDisplayed(androidScreenTitle, iosScreenTitle);
    }
}
