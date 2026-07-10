package framework.pages;

import framework.base.BasePage;
import framework.media.MediaContext;
import framework.utils.PageSourceValueUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.util.List;
import java.util.ArrayList;
import java.time.Duration;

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
    private final By iosDashboardHomeTab = AppiumBy.accessibilityId("Welcome");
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
    private final By androidFileUpload = AppiumBy.accessibilityId("Files. PDFs, images & more"); //Files. PDFs, images & more //UI - new UiSelector().resourceId("EmiratesIdScreen-document-picker-option-files")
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
    private final By iosGalleryUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-gallery");// link-motor-policy-traffic-file-number-screen-document-picker-option-gallery
    private final By iosGalleryImagesClassChain = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeImage[`name == \"PXGGridLayout-Info\"`]");
    private final By iosGalleryImagesXpath = AppiumBy.xpath(
            "//XCUIElementTypeImage[@name='PXGGridLayout-Info']");
    private final By iosGalleryFirstImageInGroup = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"PXGGridLayout-Group\"`]/XCUIElementTypeImage[1]");
    private final By iosGalleryFirstImageByLabel = AppiumBy.iOSNsPredicateString(
            "name == 'PXGGridLayout-Info' OR label CONTAINS 'Photo'");
    private final By iosCameraUpload = AppiumBy.accessibilityId("EmiratesIdScreen-document-picker-option-camera");
    private final By iosAllow = AppiumBy.accessibilityId("Allow");
    private final By iosTakePicture = AppiumBy.accessibilityId("Take picture");
    private final By iosKeepScan = AppiumBy.accessibilityId("Keep");
    private final By iosSaveScan = AppiumBy.accessibilityId("Save, 1 scan");


    private final By iosFileBrowse = AppiumBy.accessibilityId("Browse");
    private final By iosFileCIBG = AppiumBy.accessibilityId("Sukoon CIBG (Dev), Container");
    private final By iosOnMyIphone = AppiumBy.accessibilityId("DOC.sidebar.item.On My iPhone");
    private final By iosFileCustomeFiles = AppiumBy.accessibilityId("Custom_Files, Folder");
    private final By iosFileInjected = AppiumBy.accessibilityId("Injected\\ Files");

    private static final String IOS_EMIRATES_UPLOAD_PREFIX = "EmiratesIdScreen";
    private static final String IOS_MOTOR_UPLOAD_PREFIX = "link-motor-policy-traffic-file-number-screen";

    // ================================
    // HEALTH CARD NUMBER SCREEN
    // ================================

    private final By androidEmiratesIdField = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"EmiratesIdScreen-step-1-input\")");
    private final By iosEmiratedIdField = AppiumBy.accessibilityId("EmiratesIdScreen-step-1-input");
    private final By androidHealthCardNextButton = AppiumBy.accessibilityId("NEXT");  //new UiSelector().resourceId("EmiratesIdScreen-step-1-cta")
    private final By iosHealthCardNextButton = AppiumBy.accessibilityId("EmiratesIdScreen-step-1-cta");
    private final By androidDateOfBirthField = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"EmiratesIdScreen-step-2-input\")");
    private final By iosDateOfBirthField = AppiumBy.accessibilityId("EmiratesIdScreen-step-2-input");
    private final By androidVerifyAndLinkButton = AppiumBy.accessibilityId("Verify & Link Policy"); //new UiSelector().resourceId("EmiratesIdScreen-step-2-cta")
    private final By iosVerifyAndLinkButton = AppiumBy.accessibilityId("EmiratesIdScreen-step-2-cta");
    private final By androidHealthCardNumberOption = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"health-card-option\")"); // //Health Card Number. Use your insurance health card number. // new UiSelector().text("Health Card Number")
    private final By androidHealthCardNumberOption2 = AppiumBy.androidUIAutomator("new UiSelector().text(\"Health Card Number\")"); // //Health Card Number. Use your insurance health card number. // new UiSelector().text("Health Card Number")
    private final By iosHealthCardNumberOption = AppiumBy.accessibilityId("health-card-option");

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
        clickGalleryUpload(IOS_EMIRATES_UPLOAD_PREFIX);
    }

    public void clickGalleryUpload(String screenPrefix) {
        click(androidGalleryUpload, iosGalleryUpload(screenPrefix));
    }

    public boolean isCameraUploadDisplayed() {
        return isDisplayed(androidCameraUpload, iosCameraUpload);
    }

     public void clickFirstImage() {
        WebElement firstVisibleImage = findFirstVisibleIosGalleryImage();

        if (firstVisibleImage == null) {
            throw new IllegalStateException("No visible gallery image found in iOS picker");
        }

        tapElementCenter(firstVisibleImage);
    }

    public boolean isFirstImageDisplayed() {
        return findFirstVisibleIosGalleryImage() != null;
    }

    private WebElement findFirstVisibleIosGalleryImage() {
        for (By locator : getIosGalleryImageCandidates()) {
            List<WebElement> images = safeFindElements(locator);

            for (WebElement image : images) {
                try {
                    if (image.isDisplayed()) {
                        return image;
                    }
                } catch (Exception ignored) {
                    // Continue scanning remaining candidates.
                }
            }

            if (!images.isEmpty()) {
                return images.get(0);
            }
        }

        return null;
    }

    private List<By> getIosGalleryImageCandidates() {
        List<By> locators = new ArrayList<>();
        locators.add(iosGalleryImagesClassChain);
        locators.add(iosGalleryImagesXpath);
        locators.add(iosGalleryFirstImageInGroup);
        locators.add(iosGalleryFirstImageByLabel);
        return locators;
    }

    private List<WebElement> safeFindElements(By locator) {
        try {
            return driver.findElements(locator);
        } catch (Exception e) {
            return List.of();
        }
    }

    private void tapElementCenter(WebElement element) {
        try {
            Point location = element.getLocation();
            org.openqa.selenium.Dimension size = element.getSize();
            int centerX = location.getX() + (size.getWidth() / 2);
            int centerY = location.getY() + (size.getHeight() / 2);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger, 1);
            tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY));
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(List.of(tap));
        } catch (Exception e) {
            throw new IllegalStateException("Failed to tap gallery image by coordinates", e);
        }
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
        clickFileUpload(IOS_EMIRATES_UPLOAD_PREFIX);
    }

    public void clickFileUpload(String screenPrefix) {
        click(androidFileUpload, iosFileUpload(screenPrefix));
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

     public boolean isIosOnMyIphoneDisplayed() {
        return isDisplayed(iosOnMyIphone, iosOnMyIphone);
    }

    public void clickIosOnMyIphone() {
        click(iosOnMyIphone, iosOnMyIphone);
    }

    public boolean isIosFileCIBGDisplayed() {
        return isDisplayed(iosFileCIBG, iosFileCIBG);
    }

    public void clickIosFileCIBG() {
        click(iosFileCIBG, iosFileCIBG);
    }


    public boolean isiosCustomFilesDisplayed() {
        return isDisplayed(iosFileCustomeFiles, iosFileCustomeFiles);
    }

    public void clickIosCustomFiles() {
        click(iosFileCustomeFiles, iosFileCustomeFiles);
    }

    public boolean isIosFileInjectedDisplayed() {
        return isDisplayed(iosFileInjected, iosFileInjected);
    }

    public void clickIosFileInjected() {
        click(iosFileInjected, iosFileInjected);
    }

    private By iosGalleryUpload(String screenPrefix) {
        return AppiumBy.accessibilityId(screenPrefix + "-document-picker-option-gallery");
    }

    private By iosFileUpload(String screenPrefix) {
        return AppiumBy.accessibilityId(screenPrefix + "-document-picker-option-files");
    }

    private By iosFileSelect(String filePrefix) {
        return AppiumBy.iOSNsPredicateString(
                "name BEGINSWITH[c] '" + filePrefix + "' OR label BEGINSWITH[c] '" + filePrefix + "'");
    }

    private String resolveUploadedFilePrefix() {
        String displayFileName = MediaContext.getDisplayFileName();

        if (displayFileName == null || displayFileName.isBlank()) {
            return "EID-67";
        }

        int extensionIndex = displayFileName.lastIndexOf('.');
        return extensionIndex > 0 ? displayFileName.substring(0, extensionIndex) : displayFileName;
    }

    public boolean isIosFileSelectDisplayed() {
        By locator = iosFileSelect(resolveUploadedFilePrefix());
        return isDisplayed(locator, locator);
    }

    public void clickIosFileSelect() {
        By locator = iosFileSelect(resolveUploadedFilePrefix());
        click(locator, locator);
    }

    public void clickIosFileSelect(String filePrefix) {
        By locator = iosFileSelect(filePrefix);
        click(locator, locator);
    }

    public void selectIosFileFromInjectedFiles() {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (!platform.equalsIgnoreCase("ios")) {
            return;
        }

        if (isIosFileBrowseDisplayed()) {
            clickIosFileBrowse();
        }

         if (isIosOnMyIphoneDisplayed()) {
            clickIosOnMyIphone();
        }

        if (isiosCustomFilesDisplayed()) {
            clickIosCustomFiles();
        }

         if (isIosFileCIBGDisplayed()) {
            clickIosFileCIBG();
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

    public boolean isEmiratedIDDisplayed() {
        return isDisplayed(androidEmiratesIdField, iosEmiratedIdField);
    }

          public void clickBackButton() {
        click(androidBackButton, iosBackButton);
    }

    public void enterEmiratesID(String emiratesID) {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            WebElement healthCardField = waitUtils.waitForClickable(iosEmiratedIdField);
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

    public boolean isHealthCardNextButtonDisplayed() {
        return isDisplayed(androidHealthCardNextButton, iosHealthCardNextButton);
    }

    public boolean isDateOfBirthFieldDisplayed() {
        return isDisplayed(androidDateOfBirthField, iosDateOfBirthField);
    }

    public void enterDateOfBirth(String dateOfBirth) {
        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            WebElement dobField = waitUtils.waitForClickable(iosDateOfBirthField);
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
        waitForVisibility(androidAddHealthPolicyButton, iosAddPolicyButton);
    }

    public void waitForPolicySelectionToLoad() {
        waitForVisibility(androidHealthCardNumberOption, iosHealthCardNumberOption);
    }

    public void waitForEmiratesIdScreenToLoad() {
        waitForVisibility(androidEmiratesUpload, iosEmiratesUpload);
    }

    public void waitForDateOfBirthScreenToLoad() {
        waitForVisibility(androidDateOfBirthField, iosDateOfBirthField);
    }

    public void waitForVerificationToLoad() {
        waitForVisibility(androidVerifyAndLinkButton, iosVerifyAndLinkButton);
    }
    public void waitForCaptureImage() {
        waitForVisibility(androidKeepScan, iosKeepScan);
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
