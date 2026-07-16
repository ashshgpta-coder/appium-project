package framework.pages;

import framework.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.SupportsContextSwitching;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.LinkedHashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NetworkCoveragePage extends BasePage {

    public NetworkCoveragePage(AppiumDriver driver) {
        super(driver);
    }

    // ================================
    // ANDROID LOCATORS
    // ================================
    private final By androidDisclaimerContinue = AppiumBy.accessibilityId("CONTINUE");
    private final By androidDisclaimerClose = AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");
    private final By androidAllow = AppiumBy.accessibilityId("android:id/button1");
    private final By androidAllowWhileUsingApp = AppiumBy.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");
    private final By androidSearchError = AppiumBy.accessibilityId("Enter valid Search Provider");
    private final By androidClinicDisclaimerContinue = AppiumBy.accessibilityId("CONTINUE");
    private final By androidClinicDisclaimerClose = AppiumBy.accessibilityId("bottomSheetModal.closeButtonLabel");
    
    private final By androidHeader = AppiumBy.accessibilityId("Network Coverage");
    private final By androidTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"primary-header-title\")");
    private final By androidBackButton = AppiumBy.xpath("//android.view.View[@content-desc=\"Network Coverage\"]/android.widget.Button[1]");//primary-header-left-button
    private final By androidEmirateDropdown = AppiumBy.accessibilityId("Emirate selection");  // Emirate selection
    private final By androidProviderSearch = AppiumBy.androidUIAutomator("new UiSelector().text(\"Search Provider\")");
    private final By androidSearchButton1 = AppiumBy.xpath("(//android.widget.EditText[@text='Search Provider']/following-sibling::android.widget.Button)[1]");// new UiSelector().className("android.widget.Button").instance(3) // new UiSelector().className("com.horcrux.svg.SvgView").instance(3) // new UiSelector().className("com.horcrux.svg.GroupView").instance(3) // new UiSelector().className("com.horcrux.svg.PathView").instance(6)
    private final By androidSearchButton = AppiumBy.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.widget.Button[1]/com.horcrux.svg.SvgView");
    private final By androidSearchButton2 = AppiumBy.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.widget.Button[1]/com.horcrux.svg.SvgView/com.horcrux.svg.GroupView/com.horcrux.svg.PathView");
    private final By androidDisclaimer = AppiumBy.accessibilityId("Important disclaimer");
    private final By androidClinicsRow = AppiumBy.accessibilityId("Clinics");
    private final By androidHospitalsRow = AppiumBy.accessibilityId("Hospitals");
    private final By androidDayCareRow = AppiumBy.accessibilityId("Day Care");
    private final By androidPharmaciesRow = AppiumBy.accessibilityId("Pharmacies");
    private final By androidExcludedMedicalFacilitiesButton = AppiumBy.accessibilityId("EXCLUDED MEDICAL FACILITIES");
    private final By androidNonContractedPhysiciansButton = AppiumBy.accessibilityId("NON CONTRACTED PHYSICIANS");
    private final By androidHelpFab = AppiumBy.accessibilityId("Need help? Contact us");
    private final By androidResultTitle = AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\"branch-card-.*-info-title\")");
    private final By androidContactButton = AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\"branch-card-.*-actions-contact-button\")");
    private final By androidDirectionsButton = AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\"branch-card-.*-actions-directions-button\")");

    // ================================
    // IOS LOCATORS
    // ================================
    private final By iosDisclaimerContinue = AppiumBy.accessibilityId("network-locator-screen-network-disclaimer-network-disclaimer-continue-button");
    private final By iosDisclaimerClose = AppiumBy.accessibilityId("network-locator-screen-network-disclaimer-network-disclaimer-close-button");
    private final By iosAllow = AppiumBy.accessibilityId("Allow");
    private final By iosAllowWhileUsingApp = AppiumBy.accessibilityId("Allow While Using App");
    private final By iosSearchError = AppiumBy.accessibilityId("toast-message"); // Enter valid Search Provider // chain - // **/XCUIElementTypeStaticText[`name == "Enter valid Search Provider"`] // toast-container // **/XCUIElementTypeOther[`name == "toast-container"`]
    private final By iosClinicDisclaimerContinue = AppiumBy.accessibilityId("network-locator-screen-login-disclaimer-login-disclaimer-accept-button"); // network-locator-screen-login-disclaimer-login-disclaimer-accept-button
    private final By iosClinicDisclaimerClose = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`label == \"bottomSheetModal.closeButtonLabel\"`]"); // **/XCUIElementTypeButton[`label == "bottomSheetModal.closeButtonLabel"`]
    private final By iosHeader = AppiumBy.accessibilityId("primary-header");
    private final By iosTitle = AppiumBy.accessibilityId("primary-header-title");
    private final By iosBackButton = AppiumBy.accessibilityId("primary-header-left-button");
    private final By iosEmirateDropdown = AppiumBy.accessibilityId("network-locator-screen-emirate-dropdown-input");
    private final By iosProviderSearch = AppiumBy.iOSNsPredicateString("value == 'Search Provider' OR placeholderValue == 'Search Provider'");
    private final By iosSearchButton = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"idle-timeout-wrapper\"`]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[5]/XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeButton[1]");
    private final By iosDisclaimer = AppiumBy.accessibilityId("network-locator-screen-disclaimer-text-pressable");
    private final By iosClinicsRow = AppiumBy.accessibilityId("network-provider-row-0");
    private final By iosHospitalsRow = AppiumBy.accessibilityId("network-provider-row-1");
    private final By iosDayCareRow = AppiumBy.accessibilityId("network-provider-row-2");
    private final By iosPharmaciesRow = AppiumBy.accessibilityId("network-provider-row-3");
    private final By iosExcludedMedicalFacilitiesButton = AppiumBy.accessibilityId("network-locator-screen-excluded-facilities");
    private final By iosNonContractedPhysiciansButton = AppiumBy.accessibilityId("network-locator-screen-non-contracted-physicians");
    private final By iosHelpFab = AppiumBy.accessibilityId("help-fab");
    private final By iosResultTitle = AppiumBy.iOSNsPredicateString("name BEGINSWITH 'branch-card-' AND name CONTAINS '-info-title'");
    private final By iosContactButton = AppiumBy.iOSNsPredicateString("name BEGINSWITH 'branch-card-' AND name CONTAINS '-actions-contact-button'");
    private final By iosDirectionsButton = AppiumBy.iOSNsPredicateString("name BEGINSWITH 'branch-card-' AND name CONTAINS '-actions-directions-button'");

    // ================================
    // VALIDATIONS
    // ================================
    public boolean isHeaderDisplayed() {
        return isDisplayed(androidHeader, iosHeader);
    }

    public boolean isTitleDisplayed() {
        return isDisplayed(androidTitle, iosTitle);
    }

    public boolean isBackButtonDisplayed() {
        return isDisplayed(androidBackButton, iosBackButton);
    }

    public boolean isEmirateDropdownDisplayed() {
        return isDisplayed(androidEmirateDropdown, iosEmirateDropdown);
    }

    public boolean isProviderSearchDisplayed() {
        return isDisplayed(androidProviderSearch, iosProviderSearch);
    }

    public boolean isDisclaimerDisplayed() {
        return isDisplayed(androidDisclaimer, iosDisclaimer);
    }

    public boolean isClinicsRowDisplayed() {
        return isDisplayed(androidClinicsRow, iosClinicsRow);
    }

    public boolean isHospitalsRowDisplayed() {
        return isDisplayed(androidHospitalsRow, iosHospitalsRow);
    }

    public boolean isDayCareRowDisplayed() {
        return isDisplayed(androidDayCareRow, iosDayCareRow);
    }

    public boolean isPharmaciesRowDisplayed() {
        return isDisplayed(androidPharmaciesRow, iosPharmaciesRow);
    }

    public boolean isExcludedMedicalFacilitiesButtonDisplayed() {
        return isDisplayed(androidExcludedMedicalFacilitiesButton, iosExcludedMedicalFacilitiesButton);
    }

    public boolean isNonContractedPhysiciansButtonDisplayed() {
        return isDisplayed(androidNonContractedPhysiciansButton, iosNonContractedPhysiciansButton);
    }

    public boolean isHelpFabDisplayed() {
        return isDisplayed(androidHelpFab, iosHelpFab);
    }

    public boolean isDisclaimerContinueDisplayed() {
        return isDisplayed(androidDisclaimerContinue, iosDisclaimerContinue);
    }

    public boolean isDisclaimerCloseDisplayed() {
        return isDisplayed(androidDisclaimerClose, iosDisclaimerClose);
    }

    public boolean isAllowDisplayed() {
        return isDisplayed(androidAllow, iosAllow);
    }

    public boolean isAllowWhileUsingAppDisplayed() {
        return isDisplayed(androidAllowWhileUsingApp, iosAllowWhileUsingApp);
    }

    public boolean isSearchErrorDisplayed() {
        return isDisplayed(androidSearchError, iosSearchError);
    }

    public boolean isClinicDisclaimerContinueDisplayed() {
        return isDisplayed(androidClinicDisclaimerContinue, iosClinicDisclaimerContinue);
    }

    public boolean isClinicDisclaimerCloseDisplayed() {
        return isDisplayed(androidClinicDisclaimerClose, iosClinicDisclaimerClose);
    }

    public int getSearchResultCount() {
        return driver.findElements(getLocator(androidResultTitle, iosResultTitle)).size();
    }

    public int getContactCount() {
        return driver.findElements(getLocator(androidContactButton, iosContactButton)).size();
    }

    public int getDirectionsCount() {
        return driver.findElements(getLocator(androidDirectionsButton, iosDirectionsButton)).size();
    }

    private String getPageSourceSafe() {
        try {
            return driver.getPageSource();
        } catch (Exception ignored) {
            return "";
        }
    }

    private String getFirstAttributeValue(String source, String attributeName) {
        if (source == null || source.isEmpty() || attributeName == null || attributeName.isEmpty()) {
            return "";
        }

        Matcher matcher = Pattern.compile(attributeName + "=\"([^\"]*)\"", Pattern.CASE_INSENSITIVE)
                .matcher(source);
        return matcher.find() ? matcher.group(1) : "";
    }

    public static final class SearchPageCounts {
        public final int resultCount;
        public final int contactCount;
        public final int directionsCount;
        public final int keywordMatchCount;
        public final int rawResultCount;
        public final int rawContactCount;
        public final int rawDirectionsCount;

        public SearchPageCounts(int resultCount, int contactCount, int directionsCount, int keywordMatchCount) {
            this(resultCount, contactCount, directionsCount, keywordMatchCount, resultCount, contactCount, directionsCount);
        }

        public SearchPageCounts(
                int resultCount,
                int contactCount,
                int directionsCount,
                int keywordMatchCount,
                int rawResultCount,
                int rawContactCount,
                int rawDirectionsCount) {
            this.resultCount = resultCount;
            this.contactCount = contactCount;
            this.directionsCount = directionsCount;
            this.keywordMatchCount = keywordMatchCount;
            this.rawResultCount = rawResultCount;
            this.rawContactCount = rawContactCount;
            this.rawDirectionsCount = rawDirectionsCount;
        }
    }

    private void collectCardData(
            String source,
            String cardSuffix,
            Set<String> seenCardIds,
            Map<String, String> collectedTexts) {
        if (source == null || source.isEmpty()) {
            return;
        }

        Pattern pattern = Pattern.compile(
                "(?is)<[^>]*(?:resource-id|name)=\"(branch-card-[^\"]*" + Pattern.quote(cardSuffix) + ")\"[^>]*>");
        Matcher matcher = pattern.matcher(source);

        while (matcher.find()) {
            String element = matcher.group();
            String cardId = matcher.group(1);
            String baseCardId = cardId.endsWith(cardSuffix)
                    ? cardId.substring(0, cardId.length() - cardSuffix.length())
                    : cardId;

            if (!seenCardIds.add(baseCardId)) {
                continue;
            }

            String text = getFirstAttributeValue(element, "text");

            if (text.isEmpty()) {
                text = getFirstAttributeValue(element, "value");
            }

            if (text.isEmpty()) {
                text = getFirstAttributeValue(element, "label");
            }

            if (text.isEmpty()) {
                text = getFirstAttributeValue(element, "content-desc");
            }

            if (text.isEmpty()) {
                text = baseCardId;
            }

            if (collectedTexts != null) {
                collectedTexts.put(baseCardId, text);
            }
        }
    }

    private SearchPageCounts collectSearchPageCountsFromSource(String source, String searchText) {
        Set<String> resultIds = new LinkedHashSet<>();
        Set<String> contactIds = new LinkedHashSet<>();
        Set<String> directionsIds = new LinkedHashSet<>();
        Map<String, String> resultTexts = new LinkedHashMap<>();

        collectCardData(source, "-info-title", resultIds, resultTexts);
        collectCardData(source, "-actions-contact-button", contactIds, null);
        collectCardData(source, "-actions-directions-button", directionsIds, null);

        Set<String> matchedCardIds = new LinkedHashSet<>(resultIds);
        matchedCardIds.retainAll(contactIds);
        matchedCardIds.retainAll(directionsIds);

        int keywordMatchCount = 0;
        if (searchText != null && !searchText.trim().isEmpty()) {
            String needle = searchText.toLowerCase();
            for (String cardId : matchedCardIds) {
                String title = resultTexts.get(cardId);
                if (title != null && title.toLowerCase().contains(needle)) {
                    keywordMatchCount++;
                }
            }
        }

        return new SearchPageCounts(
                matchedCardIds.size(),
                matchedCardIds.size(),
                matchedCardIds.size(),
                keywordMatchCount,
                resultIds.size(),
                contactIds.size(),
                directionsIds.size());
    }

    public SearchPageCounts collectSearchPageCountsFromXml(String searchText) {
        return collectSearchPageCountsFromSource(getPageSourceSafe(), searchText);
    }

    public SearchPageCounts collectSearchPageCountsWithScroll(String searchText) {
        Set<String> resultIds = new LinkedHashSet<>();
        Set<String> contactIds = new LinkedHashSet<>();
        Set<String> directionsIds = new LinkedHashSet<>();
        Map<String, String> resultTexts = new LinkedHashMap<>();

        int stableScrolls = 0;
        int maxAttempts = 20;

        for (int attempts = 0; attempts < maxAttempts; attempts++) {
            int previousResultCount = resultIds.size();
            int previousContactCount = contactIds.size();
            int previousDirectionsCount = directionsIds.size();
            int previousTextCount = resultTexts.size();

            String source = getPageSourceSafe();
            collectCardData(source, "-info-title", resultIds, resultTexts);
            collectCardData(source, "-actions-contact-button", contactIds, null);
            collectCardData(source, "-actions-directions-button", directionsIds, null);

            boolean newItemsFound = resultIds.size() > previousResultCount
                    || contactIds.size() > previousContactCount
                    || directionsIds.size() > previousDirectionsCount
                    || resultTexts.size() > previousTextCount;

            if (newItemsFound) {
                stableScrolls = 0;
            } else {
                stableScrolls++;
            }

            if (stableScrolls >= 2) {
                break;
            }

            scrollDown();
            staticWait(1);
        }

        int keywordMatchCount = 0;
        Set<String> matchedCardIds = new LinkedHashSet<>(resultIds);
        matchedCardIds.retainAll(contactIds);
        matchedCardIds.retainAll(directionsIds);

        if (searchText != null && !searchText.trim().isEmpty()) {
            String needle = searchText.toLowerCase();
            for (String cardId : matchedCardIds) {
                String title = resultTexts.get(cardId);
                if (title != null && title.toLowerCase().contains(needle)) {
                    keywordMatchCount++;
                }
            }
        }

        return new SearchPageCounts(
                matchedCardIds.size(),
                matchedCardIds.size(),
                matchedCardIds.size(),
                keywordMatchCount,
                resultIds.size(),
                contactIds.size(),
                directionsIds.size());
    }

    public SearchPageCounts collectSearchPageCounts(String searchText) {
        return collectSearchPageCountsWithScroll(searchText);
    }

    public int getAllSearchResultCount() {
        return collectSearchPageCountsWithScroll(null).resultCount;
    }

    public int getAllContactCount() {
        return collectSearchPageCountsWithScroll(null).contactCount;
    }

    public int getAllDirectionsCount() {
        return collectSearchPageCountsWithScroll(null).directionsCount;
    }

    public int getSearchTextOccurrenceCount(String searchText) {
        if (searchText == null || searchText.trim().isEmpty()) {
            return 0;
        }

        String source = driver.getPageSource().toLowerCase();
        String needle = searchText.toLowerCase();
        int count = 0;
        int index = 0;

        while ((index = source.indexOf(needle, index)) != -1) {
            count++;
            index += needle.length();
        }

        return count;
    }

    private String getElementText(WebElement element) {
        if (element == null) {
            return "";
        }

        String[] attributes = new String[] { "text", "name", "label", "content-desc", "value" };

        for (String attribute : attributes) {
            try {
                String value = element.getAttribute(attribute);
                if (value != null && !value.trim().isEmpty()) {
                    return value;
                }
            } catch (Exception ignored) {
                // Try the next attribute fallback.
            }
        }

        try {
            String text = element.getText();
            return text == null ? "" : text;
        } catch (Exception ignored) {
            return "";
        }
    }

    public int getSearchKeywordMatchCount(String searchText) {
        if (searchText == null || searchText.trim().isEmpty()) {
            return 0;
        }

        String needle = searchText.toLowerCase();
        List<WebElement> resultTitles = driver.findElements(getLocator(androidResultTitle, iosResultTitle));
        int count = 0;

        for (WebElement resultTitle : resultTitles) {
            String titleText = getElementText(resultTitle).toLowerCase();
            if (titleText.contains(needle)) {
                count++;
            }
        }

        return count;
    }

    public int getAllSearchKeywordMatchCount(String searchText) {
        return collectSearchPageCountsWithScroll(searchText).keywordMatchCount;
    }

    public boolean areResultActionCountsEqual() {
        return getSearchResultCount() == getContactCount()
                && getContactCount() == getDirectionsCount();
    }

    public boolean isValidationMessageDisplayed() {
        String source = driver.getPageSource().toLowerCase();
        return source.contains("error")
                || source.contains("required")
                || source.contains("invalid");
    }

    public boolean isNetworkCoverageScreenLoaded() {
        return isHeaderDisplayed()
                && isTitleDisplayed()
                && isEmirateDropdownDisplayed()
                && isProviderSearchDisplayed()
                && isDisclaimerDisplayed()
                && isClinicsRowDisplayed()
                && isHospitalsRowDisplayed()
                && isDayCareRowDisplayed()
                && isPharmaciesRowDisplayed()
                && isExcludedMedicalFacilitiesButtonDisplayed()
                && isNonContractedPhysiciansButtonDisplayed()
                && isHelpFabDisplayed();
    }

    public void waitForNetworkCoverageScreenToLoad() {
        waitUtils.waitForVisibility(getLocator(androidTitle, iosTitle));
    }

    // ================================
    // ACTIONS
    // ================================
    public void clickBackButton() {
        click(androidBackButton, iosBackButton);
    }

    public void clickEmirateDropdown() {
        click(androidEmirateDropdown, iosEmirateDropdown);
    }

    public void selectEmirate(String emirate) {
        clickEmirateDropdown();

        By option = isAndroid()
                ? AppiumBy.androidUIAutomator("new UiSelector().text(\"" + emirate + "\")")
                : AppiumBy.iOSNsPredicateString("label == '" + emirate + "' OR name == '" + emirate + "'");

        driver.findElement(option).click();
    }

    public void enterProviderName(String providerName) {
        type(androidProviderSearch, iosProviderSearch, providerName);
    }

    public void clickSearchButton() {
        click(androidSearchButton, iosSearchButton);
    }

    public void clickClinicsRow() {
        click(androidClinicsRow, iosClinicsRow);
    }

    public void clickHospitalsRow() {
        click(androidHospitalsRow, iosHospitalsRow);
    }

    public void clickDayCareRow() {
        click(androidDayCareRow, iosDayCareRow);
    }

    public void clickPharmaciesRow() {
        click(androidPharmaciesRow, iosPharmaciesRow);
    }

    public void clickExcludedMedicalFacilitiesButton() {
        click(androidExcludedMedicalFacilitiesButton, iosExcludedMedicalFacilitiesButton);
    }

    public void clickNonContractedPhysiciansButton() {
        click(androidNonContractedPhysiciansButton, iosNonContractedPhysiciansButton);
    }

    public void clickHelpFab() {
        click(androidHelpFab, iosHelpFab);
    }

    public void clickDisclaimerContinue() {
        click(androidDisclaimerContinue, iosDisclaimerContinue);
    }

    public void clickDisclaimerClose() {
        click(androidDisclaimerClose, iosDisclaimerClose);
    }

    public void clickAllow() {
        click(androidAllow, iosAllow);
    }

    public void clickAllowWhileUsingApp() {
        click(androidAllowWhileUsingApp, iosAllowWhileUsingApp);
    }

    public void clickClinicDisclaimerContinue() {
        click(androidClinicDisclaimerContinue, iosClinicDisclaimerContinue);
    }

    public void clickClinicDisclaimerClose() {
        click(androidClinicDisclaimerClose, iosClinicDisclaimerClose);
    }

    public boolean isExtraContextAvailable() {
        Set<String> contexts = ((SupportsContextSwitching) driver).getContextHandles();

        for (String context : contexts) {
            if (!"NATIVE_APP".equalsIgnoreCase(context)) {
                return true;
            }
        }

        return false;
    }

    public void switchToNativeApp() {
        ((SupportsContextSwitching) driver).context("NATIVE_APP");
    }
}
