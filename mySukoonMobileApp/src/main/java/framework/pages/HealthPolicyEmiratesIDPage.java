package framework.pages;

import framework.base.BasePage;
import framework.utils.PageSourceValueUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HealthPolicyEmiratesIDPage extends BasePage {

     private static final String DASHBOARD_HEALTH_CARD_NODE_ID =
            "animated-carousel-card-details-0-row1-item1-value";
    private static final String DASHBOARD_EMIRATES_ID_NODE_ID =
            "animated-carousel-card-details-0-row2-item1-value";

    public HealthPolicyEmiratesIDPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // DASHBOARD
    // ================================

    private final By androidDashboardHomeTab = AppiumBy.accessibilityId("Home");
    private final By iosDashboardHomeTab = AppiumBy.accessibilityId("Welcome back");
    private final By androidAddHealthPolicyButton = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"options-health-insurance\")");
    private final By iosAddPolicyButton = AppiumBy.accessibilityId("options-health-insurance");

    // ================================
    // POLICY SELECTION
    // ================================

    private final By androidEmiratesIdOption = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"emirates-id-option\")");
    private final By iosEmiratesIdOption = AppiumBy.accessibilityId("emirates-id-option");
    private final By iosBackButton = AppiumBy.accessibilityId("link-your-policy-header-left-button");
    private final By androidBackButton = AppiumBy.accessibilityId("Go back"); //new UiSelector().resourceId("link-your-policy-header-left-button")

    // ================================
    // EMIRATES ID FLOW / UPLOAD
    // ================================

    private final By androidEmiratesUpload = AppiumBy.accessibilityId("Scan Emirates ID using OCR");
    private final By androidMotorUpload = AppiumBy.accessibilityId("Scan document using OCR"); //new UiSelector().description("Scan document using OCR")

    private final By androidGalleryUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-gallery");
    private final By androidFileUpload = AppiumBy.accessibilityId("Files. PDFs, images & more"); //UI - new UiSelector().resourceId("EmiratesIdScreen-document-picker-option-files")
    private final By androidHamburger = AppiumBy.accessibilityId("Show roots"); //UI - new UiSelector().description("Show roots")
    private final By androidDownloadsFolder = AppiumBy.androidUIAutomator("new UiSelector().text(\"Downloads\")"); // new UiSelector().text("Downloads")
    private final By androidSelectFile = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RelativeLayout\").instance(0)");
    private final By androidSelectImage = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.google.android.documentsui:id/item_root\").instance(0)"); // new UiSelector().resourceId("com.google.android.documentsui:id/nameplate").instance(0)   //new UiSelector().resourceId("com.google.android.documentsui:id/icon_thumb").instance(0)
                                                                                    


    private final By androidCameraUpload = AppiumBy.accessibilityId("Camera. Take a new photo"); // UI -  new UiSelector().resourceId("EmiratesIdScreen-document-picker-option-camera")
    private final By androidAllow = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.android.permissioncontroller:id/permission_allow_foreground_only_button\")"); //id - com.android.permissioncontroller:id/permission_allow_foreground_only_button
    private final By androidTakePicture = AppiumBy.accessibilityId("Capture"); // UI - new UiSelector().resourceId("com.google.android.gms.optional_mlkit_docscan_ui:id/capture_button")
    private final By androidKeepScan = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.google.android.gms.optional_mlkit_docscan_ui:id/confirm_crop_button\")"); // id - com.google.android.gms.optional_mlkit_docscan_ui:id/confirm_crop_button
    private final By androidSaveScan = AppiumBy.accessibilityId("Next"); // ui-  new UiSelector().resourceId("com.google.android.gms.optional_mlkit_docscan_ui:id/save_document_button")

    private final By iosEmiratesUpload = AppiumBy.accessibilityId("Scan Emirates ID using OCR");
    private final By iosGalleryUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-gallery");
    private final By iosFileUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-files");

    private final By iosCameraUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-camera");
    private final By iosAllow = AppiumBy.accessibilityId("Allow");
    private final By iosTakePicture = AppiumBy.accessibilityId("Take picture");
    private final By iosKeepScan = AppiumBy.accessibilityId("Keep");
    private final By iosSaveScan = AppiumBy.accessibilityId("Save, 1 scan");


    private final By iosFileBrowse = AppiumBy.accessibilityId("Browse");
    private final By iosFileChrome = AppiumBy.accessibilityId("Chrome");
    private final By iosFileInjected = AppiumBy.accessibilityId("Injected\\ Files");
    private final By iosFileSelect = AppiumBy.accessibilityId("test");

    // ================================
    // HEALTH CARD NUMBER SCREEN
    // ================================

    private final By androidEmiratesIdField = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"EmiratesIdScreen-step-1-input\")");
    private final By iosEmiratedIdField = AppiumBy.accessibilityId("EmiratesIdScreen-step-1-input");
    private final By androidHealthCardNextButton = AppiumBy.accessibilityId("NEXT");  //new UiSelector().resourceId("EmiratesIdScreen-step-1-cta")
    private final By iosHealthCardNextButton = AppiumBy.accessibilityId("NEXT");
    private final By androidDateOfBirthField = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"EmiratesIdScreen-step-2-input\")");
    private final By iosDateOfBirthField = AppiumBy.accessibilityId("EmiratesIdScreen-step-2-input");
    private final By androidVerifyAndLinkButton = AppiumBy.accessibilityId("Verify & Link Policy"); //new UiSelector().resourceId("EmiratesIdScreen-step-2-cta")
    private final By iosVerifyAndLinkButton = AppiumBy.accessibilityId("EmiratesIdScreen-step-2-cta");

    // ================================
    // VERIFYING / SUCCESS / ERROR
    // ================================

    private final By androidPolicyLinkedScreen = AppiumBy.accessibilityId("POLICY LINKED SUCCESSFULLY");
    private final By iosPolicyLinkedScreen = AppiumBy.accessibilityId("POLICY LINKED SUCCESSFULLY");
    private final By androidViewPolicyButton = AppiumBy.accessibilityId("View Policy Details");
    private final By iosViewPolicyButton = AppiumBy.accessibilityId("View Policy Details");
    private final By androidBackToHomePolicyLinkedButton = AppiumBy.accessibilityId("Back to Home");
    private final By iosBackToHomePolicyLinkedButton = AppiumBy.accessibilityId("Back to Home");
    private final By androidPolicyNotLinkedScreen = AppiumBy.accessibilityId("POLICY NOT LINKED");
    private final By iosPolicyNotLinkedScreen = AppiumBy.accessibilityId("POLICY NOT LINKED");
    private final By androidTryAgainButton = AppiumBy.accessibilityId("TRY Again");
    private final By iosTryAgainButton = AppiumBy.accessibilityId("TRY Again");
    private final By androidBackToHomePolicyNotLinkedButton = AppiumBy.accessibilityId("Back to Home");
    private final By iosBackToHomePolicyNotLinkedButton = AppiumBy.accessibilityId("Back to Home");

    // ================================
    // DASHBOARD
    // ================================

    public boolean isDashboardDisplayed() {
        return isDisplayed(androidDashboardHomeTab, iosDashboardHomeTab);
    }

    public boolean isAddHealthPolicyButtonDisplayed() {
        return isDisplayed(androidAddHealthPolicyButton, iosAddPolicyButton);
    }

    public void clickAddHealthPolicyButton() {
        click(androidAddHealthPolicyButton, iosAddPolicyButton);
    }

    // ================================
    // POLICY SELECTION
    // ================================

    public boolean isEmiratesIdOptionDisplayed() {
        return isDisplayed(androidEmiratesIdOption, iosEmiratesIdOption);
    }

    public void clickEmiratesIdOption() {
        click(androidEmiratesIdOption, iosEmiratesIdOption);
    }

    // ================================
    // EMIRATES ID FLOW / UPLOAD
    // ================================

    public void clickEmiratesUpload() {
        click(androidEmiratesUpload, iosEmiratesUpload);
    }

      public void clickMotorUpload() {
        click(androidMotorUpload, androidMotorUpload);
    }

    public void clickGalleryUpload() {
        click(androidGalleryUpload, iosGalleryUpload);
    }

    public boolean isCameraUploadDisplayed() {
        return isDisplayed(androidCameraUpload, iosCameraUpload);
    }

    public void clickCameraUpload() {
        click(androidCameraUpload, iosCameraUpload);
    }

    public boolean isTakePictureDisplayed() {
        return isDisplayed(androidTakePicture, iosTakePicture);
    }

    public void clickTakePicture() {
        click(androidTakePicture, iosTakePicture);
    }

    public boolean isKeepScanDisplayed() {
        return isDisplayed(androidKeepScan, iosKeepScan);
    }

    public void clickKeepScan() {
        click(androidKeepScan, iosKeepScan);
    }

    public boolean isAllowDisplayed() {
        return isDisplayed(androidAllow, iosAllow);
    }

    public void clickAllow() {
        click(androidAllow, iosAllow);
    }

    public boolean isSaveScanDisplayed() {
        return isDisplayed(androidSaveScan, iosSaveScan);
    }

    public void clickSaveScan() {
        click(androidSaveScan, iosSaveScan);
    }

    public void clickFileUpload() {
        click(androidFileUpload, iosFileUpload);
    }

    public boolean isAndroidHamburgerDisplayed() {
        return isDisplayed(androidHamburger, androidHamburger);
    }

    public void clickAndroidHamburger() {
        click(androidHamburger, androidHamburger);
    }

    public boolean isAndroidDownloadsFolderDisplayed() {
        return isDisplayed(androidDownloadsFolder, androidDownloadsFolder);
    }

    public void clickAndroidDownloadsFolder() {
        click(androidDownloadsFolder, androidDownloadsFolder);
    }

    public boolean isAndroidSelectFileDisplayed() {
        return isDisplayed(androidSelectFile, androidSelectFile);
    }

     public boolean isAndroidSelectImageDisplayed() {
        return isDisplayed(androidSelectImage, androidSelectImage);
    }

    public void clickAndroidSelectFile() {
        click(androidSelectFile, androidSelectFile);
    }

     public void clickAndroidSelectImage() {
        click(androidSelectImage, androidSelectImage);
    }

    public boolean isIosFileBrowseDisplayed() {
        return isDisplayed(iosFileBrowse, iosFileBrowse);
    }

    public void clickIosFileBrowse() {
        click(iosFileBrowse, iosFileBrowse);
    }

    public boolean isIosFileChromeDisplayed() {
        return isDisplayed(iosFileChrome, iosFileChrome);
    }

    public void clickIosFileChrome() {
        click(iosFileChrome, iosFileChrome);
    }

    public boolean isIosFileInjectedDisplayed() {
        return isDisplayed(iosFileInjected, iosFileInjected);
    }

    public void clickIosFileInjected() {
        click(iosFileInjected, iosFileInjected);
    }

    public boolean isIosFileSelectDisplayed() {
        return isDisplayed(iosFileSelect, iosFileSelect);
    }

    public void clickIosFileSelect() {
        click(iosFileSelect, iosFileSelect);
    }

    public void selectIosFileFromInjectedFiles() {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (!platform.equalsIgnoreCase("ios")) {
            return;
        }

        if (isIosFileBrowseDisplayed()) {
            clickIosFileBrowse();
        }

        if (isIosFileChromeDisplayed()) {
            clickIosFileChrome();
        }

        if (isIosFileInjectedDisplayed()) {
            clickIosFileInjected();
        }

        if (isIosFileSelectDisplayed()) {
            clickIosFileSelect();
        }
    }

     public void selectImageFromInjectedFiles() {
        String platform = driver.getCapabilities().getPlatformName().name();

        isCameraUploadDisplayed();
        clickCameraUpload();

        isAllowDisplayed();
        clickAllow();

        isTakePictureDisplayed();
        clickTakePicture();

        // waiting for 15 seconds for the image to get capture
         waitForCaptureImage();

        isKeepScanDisplayed();
        clickKeepScan();

        isSaveScanDisplayed();
        clickSaveScan();
    }

     public void selectFileFromInjectedFiles() {
        String platform = driver.getCapabilities().getPlatformName().name();

        clickFileUpload();

        isAndroidHamburgerDisplayed();
        clickAndroidHamburger();

        isAndroidDownloadsFolderDisplayed();
        clickAndroidDownloadsFolder();

        isAndroidSelectFileDisplayed();
        clickAndroidSelectFile();

    }


     public void selectImageFromInjectedImages() {
        String platform = driver.getCapabilities().getPlatformName().name();

        clickFileUpload();
        isAndroidHamburgerDisplayed();
        isAndroidSelectImageDisplayed();
        clickAndroidSelectImage();

    }


    public boolean isEmiratedIDDisplayed() {
        return isDisplayed(androidEmiratesIdField, iosEmiratedIdField);
    }

          public void clickBackButton() {
        click(androidBackButton, iosBackButton);
    }

    public void enterEmiratesID(String emiratesID) {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            WebElement healthCardField = driver.findElement(iosEmiratedIdField);
            staticWait(5);
            healthCardField.sendKeys(emiratesID);
        } else {
            WebElement healthCardField = waitUtils.waitForVisibility(androidEmiratesIdField);
            healthCardField.click();
            healthCardField.clear();
            healthCardField.sendKeys(emiratesID);
        }
    }

    public void clickHealthCardNextButton() {
        click(androidHealthCardNextButton, iosHealthCardNextButton);
    }

    public boolean isDateOfBirthFieldDisplayed() {
        return isDisplayed(androidDateOfBirthField, iosDateOfBirthField);
    }

    public void enterDateOfBirth(String dateOfBirth) {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            WebElement dobField = driver.findElement(iosDateOfBirthField);
            staticWait(5);
            dobField.sendKeys(dateOfBirth);
        } else {
            WebElement dobField = waitUtils.waitForVisibility(androidDateOfBirthField);
            dobField.click();
            dobField.clear();
            dobField.sendKeys(dateOfBirth);
        }
    }

    public boolean isVerifyAndLinkDisplayed() {
        return isDisplayed(androidVerifyAndLinkButton, iosVerifyAndLinkButton);
    }

    public void clickVerifyAndLinkButton() {
        click(androidVerifyAndLinkButton, iosVerifyAndLinkButton);
    }

    // ================================
    // VERIFYING / SUCCESS / ERROR
    // ================================

    public boolean isPolicyLinkedScreenDisplayed() {
        return isDisplayed(androidPolicyLinkedScreen, iosPolicyLinkedScreen);
    }

    public boolean isViewPolicyButtonDisplayed() {
        return isDisplayed(androidViewPolicyButton, iosViewPolicyButton);
    }

    public boolean isBackToHomePolicyLinkedButtonDisplayed() {
        return isDisplayed(androidBackToHomePolicyLinkedButton, iosBackToHomePolicyLinkedButton);
    }

    public boolean isPolicyNotLinkedScreenDisplayed() {
        return isDisplayed(androidPolicyNotLinkedScreen, iosPolicyNotLinkedScreen);
    }

    public boolean isTryAgainButtonDisplayed() {
        return isDisplayed(androidTryAgainButton, iosTryAgainButton);
    }

    public boolean isBackToHomePolicyNotLinkedButtonDisplayed() {
        return isDisplayed(androidBackToHomePolicyNotLinkedButton, iosBackToHomePolicyNotLinkedButton);
    }

    public void clickViewPolicyButton() {
        click(androidViewPolicyButton, iosViewPolicyButton);
    }

    public void clickBackToHomePolicyLinkedButton() {
        click(androidBackToHomePolicyLinkedButton, iosBackToHomePolicyLinkedButton);
    }

    public void clickTryAgainButton() {
        click(androidTryAgainButton, iosTryAgainButton);
    }

    public void clickBackToHomePolicyNotLinkedButton() {
        click(androidBackToHomePolicyNotLinkedButton, iosBackToHomePolicyNotLinkedButton);
    }

    // ================================
    // WAIT HELPERS
    // ================================

    public void waitForDashboardToLoad() {
        staticWait(3);
    }

    public void waitForPolicySelectionToLoad() {
        staticWait(2);
    }

    public void waitForEmiratesIdScreenToLoad() {
        staticWait(2);
    }

    public void waitForDateOfBirthScreenToLoad() {
        staticWait(2);
    }

    public void waitForVerificationToLoad() {
        staticWait(3);
    }
    public void waitForCaptureImage() {
        staticWait(15);
    }

     public String getDashboardEmiratesIdFromPageSource() {
        return PageSourceValueUtils.extractNodeValue(driver.getPageSource(), DASHBOARD_EMIRATES_ID_NODE_ID);
    }

    public String getDashboardHealthCardNumberLast8FromPageSource() {
        return PageSourceValueUtils.lastDigits(
                PageSourceValueUtils.extractNodeValue(driver.getPageSource(), DASHBOARD_HEALTH_CARD_NODE_ID),
                8);
    }

    public boolean isDashboardEmiratesIdMatching(String expectedEmiratesId) {
        return PageSourceValueUtils.normalizeDigits(getDashboardEmiratesIdFromPageSource())
                .equals(PageSourceValueUtils.normalizeDigits(expectedEmiratesId));
    }

    public boolean isDashboardHealthCardNumberMatching(String expectedHealthCardNumber) {
        return getDashboardHealthCardNumberLast8FromPageSource()
                .equals(PageSourceValueUtils.lastDigits(expectedHealthCardNumber, 8));
    }

    public void debugDashboardNodes() {
    String pageSource = driver.getPageSource();

    for (String line : pageSource.split("\n")) {
        if (line.contains(DASHBOARD_HEALTH_CARD_NODE_ID) || line.contains(DASHBOARD_EMIRATES_ID_NODE_ID)) {
            System.out.println(line);
        }
    }
}

    public void printDashboardValues() {
    String pageSource = driver.getPageSource();

    String healthCardValue = PageSourceValueUtils.extractNodeValue(
            pageSource, DASHBOARD_HEALTH_CARD_NODE_ID);
    String emiratesIdValue = PageSourceValueUtils.extractNodeValue(
            pageSource, DASHBOARD_EMIRATES_ID_NODE_ID);

    System.out.println("Health card value: " + healthCardValue);
    System.out.println("Emirates ID value: " + emiratesIdValue);
}
}
