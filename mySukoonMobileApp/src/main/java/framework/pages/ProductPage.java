package framework.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import framework.base.BasePage;

public class ProductPage extends BasePage {

    public ProductPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS
    // ================================

    private By androidProduct =
            AppiumBy.xpath("//android.widget.TextView[@content-desc='store item text' and @text='Sauce Labs Backpack']");

    private By androidAddToCart =
            AppiumBy.xpath("//android.view.ViewGroup[@content-desc='Add To Cart button']");

    private By androidCartIcon =
            AppiumBy.xpath("//android.view.ViewGroup[@content-desc='cart badge']");


    // ================================
    // IOS LOCATORS
    // ================================

    private By iosProduct =
            AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"store item text\" and @label=\"Sauce Labs Backpack\"]");

    private By iosAddToCart =
            AppiumBy.xpath("//XCUIElementTypeOther[@name=\"Add To Cart button\"]");

    private By iosCartIcon =
            AppiumBy.xpath("//XCUIElementTypeButton[@name=\"tab bar option cart\"]");


    // ================================
    // ACTIONS
    // ================================

    public void selectProduct() {
        click(androidProduct, iosProduct);
    }

    public void addToCart() {
        click(androidAddToCart, iosAddToCart);
    }

    public void goToCart() {
        click(androidCartIcon, iosCartIcon);
    }
}