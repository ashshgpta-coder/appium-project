package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class ManageHealthPolicyPage extends BasePage {

    private static final int MAX_SCROLL_ATTEMPTS = 8;

    public ManageHealthPolicyPage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // MANAGE DEPENDANT
    // ================================

    private final By androidManageDependantButton = AppiumBy.accessibilityId("Manage dependant button");
    private final By androidDependant1 = AppiumBy.accessibilityId("YOUSEF");
    private final By androidDependant2 = AppiumBy.accessibilityId("AZZA");
    private final By androidDependantSamandeep = AppiumBy.accessibilityId("SAMANDEEP");

    private final By androidApproveButton = AppiumBy.accessibilityId("Approve");
    private final By androidBackButton = AppiumBy.accessibilityId("Go back to the previous screen");
    private final By androidManageAnotherDependantButton = AppiumBy.accessibilityId("Manage Another Dependant");
    private final By androidDependantBackToPolicy = AppiumBy.accessibilityId("Back to policy details");

    private final By iosManageDependantButton = AppiumBy.accessibilityId("manage-health-policy-manage-dependent");
    private final By iosDependantAdnan = AppiumBy.iOSClassChain("**/XCUIElementTypeSwitch[`name == \"dependent-item-switch\"`][2]");
    private final By iosDependantAbhay = AppiumBy.iOSClassChain("**/XCUIElementTypeSwitch[`name == \"dependent-item-switch\"`][1]");
    private final By iosDependantSamandeep = AppiumBy.iOSClassChain("**/XCUIElementTypeSwitch[`name == \"dependent-item-switch\"`][3]");

    private final By iosApproveButton = AppiumBy.accessibilityId("manage-dependents-approve-button");
    private final By iosBackButton = AppiumBy.accessibilityId("manage-dependents-header-left-button");
    private final By iosManageAnotherDependantButton = AppiumBy.accessibilityId("manage-dependents-primary-action");
    private final By iosDependantBackToPolicy = AppiumBy.accessibilityId("manage-dependents-secondary-action");

    // ================================
    // VIEW CARD DETAILS 
    // ================================


    private final By androidGoBackButton = AppiumBy.accessibilityId("app.screens.legalTermsOfUse.accessibility.goBack");
    private final By androidCardBackButton = AppiumBy.accessibilityId("ViewHealthCardDetailsScreen-card-action-panel-back-card"); //
    private final By androidViewCardDetails = AppiumBy.accessibilityId("View card details button");
    private final By androidShowCardBackButton = AppiumBy.accessibilityId("Show back of card");
    private final By androidCardZoomButton = AppiumBy.accessibilityId("Zoom card image");
    private final By androidCardShareButton = AppiumBy.accessibilityId("Share card");
    private final By androidCardDownloadButton = AppiumBy.accessibilityId("Download card");
    private final By androidCardDownloadOk = AppiumBy.id("android:id/button1");

    private final By iosGoBackButton = AppiumBy.accessibilityId("ViewHealthCardDetailsScreen-header-left-button"); //ViewHealthCardDetailsScreen-card-action-panel-back-card
    private final By iosCardBackButton = AppiumBy.accessibilityId("ViewHealthCardDetailsScreen-card-action-panel-back-card"); //
    private final By iosViewCardDetails = AppiumBy.accessibilityId("manage-health-policy-view-card-details");
    private final By iosShowCardBackButton = AppiumBy.accessibilityId("ViewHealthCardDetailsScreen-card-action-panel-back-card");
    private final By iosCardZoomButton = AppiumBy.accessibilityId("ViewHealthCardDetailsScreen-card-action-panel-zoom");
    private final By iosCardShareButton = AppiumBy.accessibilityId("ViewHealthCardDetailsScreen-card-action-panel-share");
    private final By iosCardDownloadButton = AppiumBy.accessibilityId("ViewHealthCardDetailsScreen-card-action-panel-download");
    private final By iosCardDownloadOk = AppiumBy.accessibilityId("Save");
    
    

    // ================================
    // MANAGE BANK ACCOUNT
    // ================================

    private final By androidManageBankAccountButton = AppiumBy.accessibilityId("Manage Bank Account button");
    private final By androidBackBankAccountButton = AppiumBy.accessibilityId("app.screens.bankAccount.existing.accessibility.header.backButton.label");
    private final By androidEditBankAccount = AppiumBy.accessibilityId("Edit bank account"); // Bank branch input field
    private final By androidBackBankAccountEditButton = AppiumBy.accessibilityId("app.screens.bankAccount.accessibility.header.backButton.label");

    private final By androidBankBranch = AppiumBy.accessibilityId("Bank branch input field");
    private final By androidSelectBank1 = AppiumBy.accessibilityId("Abu Dhabi Islamic Bank");
    private final By androidSelectBank2 = AppiumBy.accessibilityId("Ajman Bank");
    private final By androidRequestSent = AppiumBy.accessibilityId("Request sent");
    private final By androidBackToManageHealthPolicyButton = AppiumBy.accessibilityId("Back to manage health policy");
    private final By androidSendRequest = AppiumBy.accessibilityId("Send request");

    private final By iosManageBankAccountButton = AppiumBy.accessibilityId("manage-health-policy-manage-bank-account");
    private final By iosBackBankAccountButton = AppiumBy.accessibilityId("existing-bank-account-back-button");
    private final By iosEditBankAccount = AppiumBy.accessibilityId("existing-bank-account-edit-button");
    private final By iosBackBankAccountEditButton = AppiumBy.accessibilityId("add-bank-account-back-button");

    private final By iosBankBranch = AppiumBy.accessibilityId("add-bank-account-bank-branch-input"); //add-bank-account-bank-branch-input
    private final By iosSelectBank1 = AppiumBy.accessibilityId("add-bank-account-bank-name-dropdown-option-Abu Dhabi Islamic Bank");
    private final By iosSelectBank2 = AppiumBy.accessibilityId("add-bank-account-bank-name-dropdown-option-Ajman Bank");
    private final By iosRequestSent = AppiumBy.accessibilityId("Request sent");
    private final By iosBackToManageHealthPolicyButton = AppiumBy.accessibilityId("bank-account-request-sent-primary-button");
    private final By iosSendRequest = AppiumBy.accessibilityId("add-bank-account-send-request-button");

    // ================================
    // DOWNLOAD CERTIFICATES
    // ================================

    private final By androidDownloadCertificate = AppiumBy.accessibilityId("Download Certificates");
    private final By androidSelectMember= AppiumBy.accessibilityId("Select Member");
    private final By androidDownloadInsurance = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"DownloadCertificateItem_icon\").instance(0)");
    private final By androidDownloadTravel = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"DownloadCertificateItem_icon\").instance(1)");
    private final By androidDownloadInsuranceArabic = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"DownloadCertificateItem_icon\").instance(2)");
    private final By androidDownloadMyBenefits = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"DownloadCertificateItem_icon\").instance(3)");
    private final By androidbottomsheetClose= AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");

    private final By iosDownloadCertificate = AppiumBy.accessibilityId("manage-health-policy-download-certificate-button");
    private final By iosSelectMember = AppiumBy.accessibilityId("Select Member");
    private final By iosDownloadInsurance = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"DownloadCertificateItem_icon\"`][1]");
    private final By iosDownloadTravel = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"DownloadCertificateItem_icon\"`][2]");
    private final By iosDownloadInsuranceArabic = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"DownloadCertificateItem_icon\"`][3]");
    private final By iosDownloadMyBenefits = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"DownloadCertificateItem_icon\"`][4]");
    private final By iosbottomsheetClose = AppiumBy.accessibilityId("bottom-sheet-modal-close-button");
    private final By iosKeepBoth = AppiumBy.accessibilityId("Keep Both");


    // ================================
    // METHODS
    // ================================

   


    public void scrollDown() {
        super.scrollDown();
    }

    // ================================
    // MANAGE DEPENDANT
    // ================================

    public boolean isManageDependantButtonDisplayed() {
        return isDisplayed(androidManageDependantButton, iosManageDependantButton);
    }

    public boolean isDependant2Displayed() {
        return isDisplayed(androidDependant2, iosDependantAdnan);
    }

    public boolean isDependant1Displayed() {
        return isDisplayed(androidDependant1, iosDependantAbhay);
    }

    public boolean isDependantSamandeepDisplayed() {
        return isDisplayed(androidDependantSamandeep, iosDependantSamandeep);
    }

    public boolean isApproveButtonDisplayed() {
        return isDisplayed(androidApproveButton, iosApproveButton);
    }

    public boolean isBackButtonDisplayed() {
        return isDisplayed(androidBackButton, iosBackButton);
    }

    public boolean isManageAnotherDependantButtonDisplayed() {
        return isDisplayed(androidManageAnotherDependantButton, iosManageAnotherDependantButton);
    }

    public boolean isDependantBackToPolicyDisplayed() {
        return isDisplayed(androidDependantBackToPolicy, iosDependantBackToPolicy);
    }

    public boolean isViewCardDetailsDisplayed() {
        return isDisplayed(androidViewCardDetails, iosViewCardDetails);
    }

    public void clickViewCardDetailsButton() {
        click(androidViewCardDetails, iosViewCardDetails);
    }

    public void clickManageDependantButton() {
        click(androidManageDependantButton, iosManageDependantButton);
    }

    public void clickDependant2() {
        click(androidDependant2, iosDependantAdnan);
    }

    public void clickDependant1() {
        click(androidDependant1, iosDependantAbhay);
    }

    public void clickDependantSamandeep() {
        click(androidDependantSamandeep, iosDependantSamandeep);
    }

    public void clickApproveButton() {
        click(androidApproveButton, iosApproveButton);
    }

    public void clickBackButton() {
        click(androidBackButton, iosBackButton);
    }

    public void clickManageAnotherDependantButton() {
        click(androidManageAnotherDependantButton, iosManageAnotherDependantButton);
    }

    public void clickDependantBackToPolicy() {
        click(androidDependantBackToPolicy, iosDependantBackToPolicy);
    }

    // ================================
    // VIEW CARD DETAILS
    // ================================

    public boolean isGoBackButtonDisplayed() {
        return isDisplayed(androidGoBackButton, iosGoBackButton);
    }

    public boolean isShowCardBackButtonDisplayed() {
        return isDisplayed(androidShowCardBackButton, iosShowCardBackButton);
    }

    public boolean isCardZoomButtonDisplayed() {
        return isDisplayed(androidCardZoomButton, iosCardZoomButton);
    }

    public boolean isCardShareButtonDisplayed() {
        return isDisplayed(androidCardShareButton, iosCardShareButton);
    }

    public boolean isCardDownloadButtonDisplayed() {
        return isDisplayed(androidCardDownloadButton, iosCardDownloadButton);
    }

    public boolean isCardDownloadOkDisplayed() {
        return isDisplayed(androidCardDownloadOk, iosCardDownloadOk);
    }

    public void clickGoBackButton() {
        click(androidGoBackButton, iosGoBackButton);
    }

    public void clickShowCardBackButton() {
        click(androidShowCardBackButton, iosShowCardBackButton);
    }

    public void clickCardZoomButton() {
        click(androidCardZoomButton, iosCardZoomButton);
    }

    public void clickCardShareButton() {
        click(androidCardShareButton, iosCardShareButton);
    }

    public void clickCardDownloadButton() {
        click(androidCardDownloadButton, iosCardDownloadButton);
    }

    public void clickCardDownloadOkButton() {
        click(androidCardDownloadOk, iosCardDownloadOk);
    }

    // ================================
    // MANAGE BANK ACCOUNT
    // ================================

    public boolean isManageBankAccountButtonDisplayed() {
        return isDisplayed(androidManageBankAccountButton, iosManageBankAccountButton);
    }

    public boolean isBackBankAccountButtonDisplayed() {
        return isDisplayed(androidBackBankAccountButton, iosBackBankAccountButton);
    }

    public boolean isEditBankAccountDisplayed() {
        return isDisplayed(androidEditBankAccount, iosEditBankAccount);
    }

    public boolean isBackBankAccountEditButtonDisplayed() {
        return isDisplayed(androidBackBankAccountEditButton, iosBackBankAccountEditButton);
    }

    public boolean isBankBranchDisplayed() {
        return isDisplayed(androidBankBranch, iosBankBranch);
    }

    public boolean isSelectBank1Displayed() {
        return isDisplayed(androidSelectBank1, iosSelectBank1);
    }

    public boolean isSelectBank2Displayed() {
        return isDisplayed(androidSelectBank2, iosSelectBank2);
    }

    public boolean isRequestSentDisplayed() {
        return isDisplayed(androidRequestSent, iosRequestSent);
    }

    public boolean isBackToManageHealthPolicyButtonDisplayed() {
        return isDisplayed(androidBackToManageHealthPolicyButton, iosBackToManageHealthPolicyButton);
    }

    public boolean isSendRequestDisplayed() {
        return isDisplayed(androidSendRequest, iosSendRequest);
    }

    public void clickManageBankAccountButton() {
        click(androidManageBankAccountButton, iosManageBankAccountButton);
    }

    public void clickBackBankAccountButton() {
        click(androidBackBankAccountButton, iosBackBankAccountButton);
    }

    public void clickEditBankAccount() {
        click(androidEditBankAccount, iosEditBankAccount);
    }

    public void clickBackBankAccountEditButton() {
        click(androidBackBankAccountEditButton, iosBackBankAccountEditButton);
    }

    public void clickBankBranch() {
        click(androidBankBranch, iosBankBranch);
    }

     public void enterBankBranch(String password) {
        type(androidBankBranch, iosBankBranch, password);
    }

    public void clickSelectBank1() {
        click(androidSelectBank1, iosSelectBank1);
    }

    public void clickSelectBank2() {
        click(androidSelectBank2, iosSelectBank2);
    }

    public void clickRequestSent() {
        click(androidRequestSent, iosRequestSent);
    }

    public void clickBackToManageHealthPolicyButton() {
        click(androidBackToManageHealthPolicyButton, iosBackToManageHealthPolicyButton);
    }

    public void clickSendRequest() {
        click(androidSendRequest, iosSendRequest);
    }

    // ================================
    // DOWNLOAD CERTIFICATES
    // ================================

    public boolean isDownloadCertificateDisplayed() {
        return isDisplayed(androidDownloadCertificate, iosDownloadCertificate);
    }

    public boolean isSelectMemberDisplayed() {
        return isDisplayed(androidSelectMember, iosSelectMember);
    }

    public boolean isDownloadInsuranceDisplayed() {
        return isDisplayed(androidDownloadInsurance, iosDownloadInsurance);
    }

    public boolean isDownloadTravelDisplayed() {
        return isDisplayed(androidDownloadTravel, iosDownloadTravel);
    }

    public boolean isDownloadInsuranceArabicDisplayed() {
        return isDisplayed(androidDownloadInsuranceArabic, iosDownloadInsuranceArabic);
    }

    public boolean isDownloadMyBenefitsDisplayed() {
        return isDisplayed(androidDownloadMyBenefits, iosDownloadMyBenefits);
    }

    public boolean isBottomsheetCloseDisplayed() {
        return isDisplayed(androidbottomsheetClose, iosbottomsheetClose);
    }

     public boolean isKeepBothDisplayed() {
        return isDisplayed(iosKeepBoth, iosKeepBoth);
    }

     public void clickKeepBoth() {
        click(iosKeepBoth, iosKeepBoth);
    }

    public void clickDownloadCertificate() {
        click(androidDownloadCertificate, iosDownloadCertificate);
    }

    public void clickSelectMember() {
        click(androidSelectMember, iosSelectMember);
    }

    public void clickDownloadInsurance() {
        click(androidDownloadInsurance, iosDownloadInsurance);
    }

    public void clickDownloadTravel() {
        click(androidDownloadTravel, iosDownloadTravel);
    }

    public void clickDownloadInsuranceArabic() {
        click(androidDownloadInsuranceArabic, iosDownloadInsuranceArabic);
    }

    public void clickDownloadMyBenefits() {
        click(androidDownloadMyBenefits, iosDownloadMyBenefits);
    }

    public void clickBottomsheetClose() {
        click(androidbottomsheetClose, iosbottomsheetClose);
    }

    private void scrollDownIOSSlightly() {
        int startX = driver.manage().window().getSize().width / 2;
        int startY = (int) (driver.manage().window().getSize().height * 0.82);
        int endY = (int) (driver.manage().window().getSize().height * 0.18);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(new Pause(finger, Duration.ofMillis(80)));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }
}
