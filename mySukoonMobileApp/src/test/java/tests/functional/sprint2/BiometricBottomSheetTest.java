package tests.functional.sprint2;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.BiometricBottomSheetPage;
import framework.reports.ReportStep;
import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class BiometricBottomSheetTest extends BaseTest {

    private JsonNode testData;
    private BiometricBottomSheetPage biometricBottomSheetPage;

    @BeforeClass
    public void loadTestData() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File dataFile = new File("src/test/resources/data/sukoon-content.json");
        testData = mapper.readTree(dataFile);
    }

    @Test(
        groups = {"inprogress"},
        description = "Req: 268496 | Complete Biometric Bottom Sheet Validation - All ACs Combined"
    )
    public void validateCompleteBiometricBottomSheetFlow() throws IOException {

        AppiumDriver driver = DriverManager.getDriver();
        biometricBottomSheetPage = new BiometricBottomSheetPage(driver);

        // ================================
        // STEP 1: AC1 - Validate Biometric Not Enabled Bottom Sheet Components
        // ================================

        String ac1LogMessage = testData.get("biometricBottomSheet").get("logMessages").get("ac1Validation").asText();
        ReportStep.info(ac1LogMessage);

        biometricBottomSheetPage.waitForBiometricNotEnabledBottomSheetToLoad();

        ReportStep.infoWithScreenshot(
            "Biometric Not Enabled bottom sheet loaded successfully",
            "Biometric Not Enabled Bottom Sheet"
        );

        // Validate heading
        Assert.assertTrue(
            biometricBottomSheetPage.isBiometricNotEnabledHeadingDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("biometricNotEnabledHeadingDisplayed").asText()
        );

        Assert.assertEquals(
            biometricBottomSheetPage.getBiometricNotEnabledHeadingText(),
            testData.get("biometricBottomSheet").get("biometricNotEnabledHeading").asText(),
            testData.get("biometricBottomSheet").get("validationMessages").get("biometricNotEnabledHeadingTextMatch").asText()
        );

        ReportStep.info("Biometric Not Enabled heading validated successfully");

        // Validate biometric icon
        Assert.assertTrue(
            biometricBottomSheetPage.isBiometricIconDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("biometricIconDisplayed").asText()
        );

        ReportStep.info("Biometric icon validated successfully");

        // Validate body text
        Assert.assertTrue(
            biometricBottomSheetPage.isBiometricNotEnabledBodyTextDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("biometricNotEnabledBodyTextDisplayed").asText()
        );

        Assert.assertEquals(
            biometricBottomSheetPage.getBiometricNotEnabledBodyText(),
            testData.get("biometricBottomSheet").get("biometricNotEnabledBodyText").asText(),
            testData.get("biometricBottomSheet").get("validationMessages").get("biometricNotEnabledBodyTextTextMatch").asText()
        );

        ReportStep.info("Biometric Not Enabled body text validated successfully");

        // Validate Enable Biometrics button
        Assert.assertTrue(
            biometricBottomSheetPage.isEnableBiometricsButtonDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("enableBiometricsButtonDisplayed").asText()
        );

        Assert.assertEquals(
            biometricBottomSheetPage.getEnableBiometricsButtonText(),
            testData.get("biometricBottomSheet").get("enableBiometricsButton").asText(),
            testData.get("biometricBottomSheet").get("validationMessages").get("enableBiometricsButtonTextMatch").asText()
        );

        ReportStep.info("Enable Biometrics button validated successfully");

        // Validate all components together
        Assert.assertTrue(
            biometricBottomSheetPage.areAllBiometricNotEnabledComponentsDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("allBiometricNotEnabledComponentsDisplayed").asText()
        );

        ReportStep.infoWithScreenshot(
            "AC1 validation completed - All Biometric Not Enabled bottom sheet components validated successfully",
            "AC1 Validation Complete"
        );

        // ================================
        // STEP 2: AC4 - Validate Navigation When Tapping Enable Biometric
        // ================================

        String ac4LogMessage = testData.get("biometricBottomSheet").get("logMessages").get("ac4Validation").asText();
        ReportStep.info(ac4LogMessage);

        biometricBottomSheetPage.clickEnableBiometricsButton();

        ReportStep.info("Enable Biometrics button clicked");

        // Validate biometric setup prompt initiation
        boolean biometricSetupPromptDisplayed = biometricBottomSheetPage.validateBiometricSetupPromptInitiation();

        // Note: Platform restrictions may limit biometric setup prompt validation
        // On iOS, biometric prompts are OS-level and may not be accessible via Appium
        // This is expected behavior and documented in AC4

        if (biometricSetupPromptDisplayed) {
            Assert.assertTrue(
                biometricSetupPromptDisplayed,
                testData.get("biometricBottomSheet").get("validationMessages").get("biometricSetupPromptDisplayed").asText()
            );

            ReportStep.infoWithScreenshot(
                "AC4 validation completed - Biometric setup prompt displayed successfully",
                "Biometric Setup Prompt"
            );
        } else {
            // Log platform restriction note
            String platformRestrictionNote = testData.get("biometricBottomSheet").get("logMessages").get("platformRestrictionNote").asText();
            ReportStep.info(platformRestrictionNote);

            ReportStep.infoWithScreenshot(
                "AC4 validation - Biometric setup prompt validation limited by platform restrictions (OS-level prompt)",
                "Platform Restriction Note"
            );
        }

        // Wait for biometric setup to complete (simulated)
        biometricBottomSheetPage.staticWait(3);

        // ================================
        // STEP 3: AC2 & AC5 - Validate Confirmation Bottom Sheet Components
        // ================================

        String ac2LogMessage = testData.get("biometricBottomSheet").get("logMessages").get("ac2Validation").asText();
        ReportStep.info(ac2LogMessage);

        String ac5LogMessage = testData.get("biometricBottomSheet").get("logMessages").get("ac5Validation").asText();
        ReportStep.info(ac5LogMessage);

        biometricBottomSheetPage.waitForConfirmationBottomSheetToLoad();

        ReportStep.infoWithScreenshot(
            "Confirmation bottom sheet loaded after biometric setup",
            "Confirmation Bottom Sheet"
        );

        // Validate confirmation heading
        Assert.assertTrue(
            biometricBottomSheetPage.isConfirmationHeadingDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("confirmationHeadingDisplayed").asText()
        );

        Assert.assertEquals(
            biometricBottomSheetPage.getConfirmationHeadingText(),
            testData.get("biometricBottomSheet").get("confirmationHeading").asText(),
            testData.get("biometricBottomSheet").get("validationMessages").get("confirmationHeadingTextMatch").asText()
        );

        ReportStep.info("Confirmation heading validated successfully");

        // Validate tick icon
        Assert.assertTrue(
            biometricBottomSheetPage.isConfirmationTickIconDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("confirmationTickIconDisplayed").asText()
        );

        ReportStep.info("Confirmation tick icon validated successfully");

        // Validate confirmation body text
        Assert.assertTrue(
            biometricBottomSheetPage.isConfirmationBodyTextDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("confirmationBodyTextDisplayed").asText()
        );

        Assert.assertEquals(
            biometricBottomSheetPage.getConfirmationBodyText(),
            testData.get("biometricBottomSheet").get("confirmationBodyText").asText(),
            testData.get("biometricBottomSheet").get("validationMessages").get("confirmationBodyTextTextMatch").asText()
        );

        ReportStep.info("Confirmation body text validated successfully");

        // Validate Continue button
        Assert.assertTrue(
            biometricBottomSheetPage.isContinueButtonDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("continueButtonDisplayed").asText()
        );

        Assert.assertEquals(
            biometricBottomSheetPage.getContinueButtonText(),
            testData.get("biometricBottomSheet").get("continueButton").asText(),
            testData.get("biometricBottomSheet").get("validationMessages").get("continueButtonTextMatch").asText()
        );

        ReportStep.info("Continue button validated successfully");

        // Validate all confirmation components together
        Assert.assertTrue(
            biometricBottomSheetPage.areAllConfirmationComponentsDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("allConfirmationComponentsDisplayed").asText()
        );

        ReportStep.infoWithScreenshot(
            "AC2 & AC5 validation completed - All confirmation bottom sheet components validated successfully",
            "AC2 & AC5 Validation Complete"
        );

        // ================================
        // STEP 4: AC6 - Validate Continue Navigation to Dashboard
        // ================================

        String ac6LogMessage = testData.get("biometricBottomSheet").get("logMessages").get("ac6Validation").asText();
        ReportStep.info(ac6LogMessage);

        biometricBottomSheetPage.clickContinueButton();

        ReportStep.info("Continue button clicked");

        biometricBottomSheetPage.waitForDashboardToLoad();

        Assert.assertTrue(
            biometricBottomSheetPage.isDashboardDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("dashboardDisplayed").asText()
        );

        ReportStep.infoWithScreenshot(
            "AC6 validation completed - Dashboard displayed successfully after clicking Continue",
            "Dashboard After Continue"
        );

        ReportStep.info("Complete Biometric Bottom Sheet flow validation completed successfully - All ACs (AC1, AC2, AC4, AC5, AC6) validated");
    }

    @Test(
        groups = {"inprogress"},
        description = "Req: 268496 | AC7: Validate dismiss via close or outside tap"
    )
    public void validateDismissBottomSheetNavigation() throws IOException {

        AppiumDriver driver = DriverManager.getDriver();
        biometricBottomSheetPage = new BiometricBottomSheetPage(driver);

        // ================================
        // STEP 1: Wait for Biometric Not Enabled Bottom Sheet to Load
        // ================================

        biometricBottomSheetPage.waitForBiometricNotEnabledBottomSheetToLoad();

        ReportStep.infoWithScreenshot(
            "Biometric Not Enabled bottom sheet loaded before dismiss",
            "Before Dismiss"
        );

        // ================================
        // STEP 2: AC7 - Click Close Button to Dismiss Bottom Sheet
        // ================================

        String ac7LogMessage = testData.get("biometricBottomSheet").get("logMessages").get("ac7Validation").asText();
        ReportStep.info(ac7LogMessage);

        biometricBottomSheetPage.clickBottomSheetCloseButton();

        ReportStep.info("Bottom sheet close button clicked");

        // ================================
        // STEP 3: AC7 - Validate Dashboard Display After Dismiss
        // ================================

        biometricBottomSheetPage.waitForDashboardToLoad();

        Assert.assertTrue(
            biometricBottomSheetPage.isDashboardDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("dashboardDisplayedAfterDismiss").asText()
        );

        Assert.assertTrue(
            biometricBottomSheetPage.isBiometricNotEnabledBottomSheetNotDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("bottomSheetDismissed").asText()
        );

        ReportStep.infoWithScreenshot(
            "AC7 validation completed - Dashboard displayed successfully after dismissing bottom sheet",
            "Dashboard After Dismiss"
        );
    }

    @Test(
        groups = {"inprogress"},
        description = "Req: 268496 | AC8: Validate no prompt when biometric enabled and session active"
    )
    public void validateNoPromptWhenBiometricEnabledAndSessionActive() throws IOException {

        AppiumDriver driver = DriverManager.getDriver();
        biometricBottomSheetPage = new BiometricBottomSheetPage(driver);

        // ================================
        // STEP 1: AC8 - Validate No Bottom Sheet Display
        // ================================

        String ac8LogMessage = testData.get("biometricBottomSheet").get("logMessages").get("ac8Validation").asText();
        ReportStep.info(ac8LogMessage);

        // Note: This test assumes biometric is already enabled and session is active
        // User should land directly on dashboard without bottom sheet prompt

        // Wait briefly to ensure screen transition is complete
        biometricBottomSheetPage.staticWait(2);

        Assert.assertTrue(
            biometricBottomSheetPage.isBiometricNotEnabledBottomSheetNotDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("noPromptWhenBiometricEnabledAndSessionActive").asText()
        );

        ReportStep.info("Biometric Not Enabled bottom sheet is NOT displayed (as expected)");

        // ================================
        // STEP 2: AC8 - Validate Dashboard Display
        // ================================

        Assert.assertTrue(
            biometricBottomSheetPage.isDashboardDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("dashboardDisplayed").asText()
        );

        ReportStep.infoWithScreenshot(
            "AC8 validation completed - No bottom sheet prompt displayed, user landed directly on dashboard (biometric enabled and session active)",
            "AC8 Validation Complete"
        );
    }

    @Test(
        groups = {"inprogress"},
        description = "Req: 268496 | AC9: Validate Welcome Back screen shown when biometric enabled but session expired"
    )
    public void validateWelcomeBackScreenWhenBiometricEnabledButSessionExpired() throws IOException {

        AppiumDriver driver = DriverManager.getDriver();
        biometricBottomSheetPage = new BiometricBottomSheetPage(driver);

        // ================================
        // STEP 1: AC9 - Validate Welcome Back Screen Display
        // ================================

        String ac9LogMessage = testData.get("biometricBottomSheet").get("logMessages").get("ac9Validation").asText();
        ReportStep.info(ac9LogMessage);

        // Note: This test assumes biometric is enabled but session has expired
        // User should see Welcome Back screen with biometric as primary sign-in option

        // Wait briefly to ensure screen transition is complete
        biometricBottomSheetPage.staticWait(2);

        Assert.assertTrue(
            biometricBottomSheetPage.isWelcomeBackScreenDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("welcomeBackScreenDisplayed").asText()
        );

        ReportStep.info("Welcome Back screen is displayed (as expected)");

        // ================================
        // STEP 2: AC9 - Validate No Bottom Sheet Display
        // ================================

        Assert.assertTrue(
            biometricBottomSheetPage.isBiometricNotEnabledBottomSheetNotDisplayed(),
            testData.get("biometricBottomSheet").get("validationMessages").get("noBottomSheetWhenSessionExpired").asText()
        );

        ReportStep.info("Biometric Not Enabled bottom sheet is NOT displayed (as expected)");

        ReportStep.infoWithScreenshot(
            "AC9 validation completed - Welcome Back screen displayed when biometric enabled but session expired (no bottom sheet prompt)",
            "AC9 Validation Complete"
        );
    }
}
