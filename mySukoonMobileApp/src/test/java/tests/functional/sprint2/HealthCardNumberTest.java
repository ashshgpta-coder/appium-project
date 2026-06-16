package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.flows.PolicyJourneyFlow;
import framework.utils.PageSourceValueUtils;
import framework.media.MediaPreparer;
import framework.pages.HealthCardNumberPage;
import framework.pages.HealthPolicyEmiratesIDPage;
import framework.pages.MotorPolicyPage;
import framework.pages.SSOLoginRegisterForgotPasswordPage;
import framework.reports.ReportStep;
import framework.utils.DataReader;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class HealthCardNumberTest extends BaseTest {


    private HealthCardNumberPage healthCardNumberPage;
    private MotorPolicyPage legalTermsPage;
    private HealthPolicyEmiratesIDPage healthPolicyEmiratesIDPage;
    private SSOLoginRegisterForgotPasswordPage ssoLoginRegisterForgotPasswordPage;

    @Test(groups = {"functional", "sprint2", "policy", "healthcard"},
            description = "Link Health Policy via Health Card Number (Manual) - Validate T&C Modal Display, Agree and Navigation")
    public void testTermsModalDisplayAndNavigation() {
        healthCardNumberPage = createPage(HealthCardNumberPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);
        healthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);

        PolicyJourneyFlow.loginAndAssertDashboard(
                healthCardNumberPage::waitForDashboardToLoad,
                healthCardNumberPage::isDashboardDisplayed,
                healthCardNumberPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");
        ReportStep.infoWithScreenshot("Health policy dashboard displayed successfully", "HealthCardDashboard");

        // Open the health policy journey and stop at the modal.
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyEmiratesIDPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");
        ReportStep.infoWithScreenshot("Health policy terms modal displayed successfully", "HealthCardTermsModal");

        // Accept the modal to reach the policy selection screen.
        ReportStep.info("Accepting the modal should continue to Link Your Health Policy");
        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyEmiratesIDPage, legalTermsPage);

        // Choose the Health Card Number path.
        healthCardNumberPage.clickHealthCardNumberOption();
         if(healthCardNumberPage.isHealthcardNumberOptionDisplayed()){
                healthCardNumberPage.clickHealthCardNumberOption2();
        }
        ReportStep.infoWithScreenshot("Health Card Number option selected successfully", "HealthCardSelectionScreen");
    }

    @Test(groups = {"functional", "sprint2", "policy", "healthcard"},
            description = "Link Health Policy via Health Card Number (Manual) - Validate Read Full T&C and Back Navigation")
    public void testReadFullTermsAndBackNavigation() {
        healthCardNumberPage = createPage(HealthCardNumberPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);
        healthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);

        PolicyJourneyFlow.loginAndAssertDashboard(
                healthCardNumberPage::waitForDashboardToLoad,
                healthCardNumberPage::isDashboardDisplayed,
                healthCardNumberPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");
        ReportStep.infoWithScreenshot("Health policy dashboard displayed successfully", "HealthCardDashboard");

        // Open the health policy journey from the dashboard.
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyEmiratesIDPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");
        ReportStep.infoWithScreenshot("Health policy terms modal displayed successfully", "HealthCardTermsModal");

        // AC7-AC9: Read full terms, navigate back, then accept from the full screen.
        ReportStep.info("AC7-AC9: Validating Read Full Terms -> full screen -> back arrow -> I Agree -> Link Your Policy routing");
        legalTermsPage.clickReadFullTermsCTA();
        legalTermsPage.waitForFullTermsScreenToLoad();

        Assert.assertTrue(legalTermsPage.isFullTermsTitleDisplayed(),
                "Full terms title should be displayed");
        Assert.assertTrue(legalTermsPage.isAgreeButtonFullDisplayed(),
                "I Agree CTA should be displayed on the full terms screen");

        ReportStep.infoWithScreenshot("Full terms screen validated successfully", "FullTermsScreen");

        legalTermsPage.clickAgreeButtonFull();

        Assert.assertTrue(healthCardNumberPage.isHealthcardNumberOptionDisplayed(),
                "Health Card option should be displayed");

        ReportStep.infoWithScreenshot(
                "Navigation to Health Card option screen after I Agree from Full Terms validated successfully",
                "HealthCardNumberScreenAfterFullTerms");
    }

    @Test(groups = {"functional", "sprint2", "policy", "healthcard"},
            description = "Link Health Policy via Health Card Number (Manual) - Validate T&C Close and Back Actions")
    public void testModalCloseAndBackActions() {
        healthCardNumberPage = createPage(HealthCardNumberPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);
        healthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);

        PolicyJourneyFlow.loginAndAssertDashboard(
                healthCardNumberPage::waitForDashboardToLoad,
                healthCardNumberPage::isDashboardDisplayed,
                healthCardNumberPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");
        ReportStep.infoWithScreenshot("Health policy dashboard displayed successfully", "HealthCardDashboard");

        // Open the health policy journey and validate the modal actions.
        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyEmiratesIDPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");
        ReportStep.infoWithScreenshot("Health policy terms modal displayed successfully", "HealthCardTermsModal");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");

        ReportStep.info("Closing the terms modal");
        legalTermsPage.clickCloseButton();

        Assert.assertTrue(legalTermsPage.isDashboardDisplayed());

        ReportStep.info("Dashboard displayed after closing the terms modal");
        ReportStep.infoWithScreenshot("Health policy dashboard displayed after closing modal", "HealthCardDashboardAfterClose");

        PolicyJourneyFlow.openHealthPolicyJourneyAndAcceptTerms(healthPolicyEmiratesIDPage, legalTermsPage);

        Assert.assertTrue(healthCardNumberPage.isHealthcardNumberOptionDisplayed(),
                "Health card option should be displayed");
           
          ReportStep.info("Health card option displayed");      

        healthPolicyEmiratesIDPage.clickBackButton();

        ReportStep.info("Back button cliked from Health policy options"); 

        Assert.assertTrue(healthPolicyEmiratesIDPage.isAddHealthPolicyButtonDisplayed(),
                "Add policy CTA should be displayed");
        ReportStep.infoWithScreenshot("Health policy dashboard displayed after back navigation", "HealthCardDashboardAfterBack");

        healthPolicyEmiratesIDPage.clickAddHealthPolicyButton();

        ReportStep.info("Link health policy clicked and Terms and condition modala should not be disoplayed");

        Assert.assertTrue(healthCardNumberPage.isHealthcardNumberOptionDisplayed(),
                "Health card option should be displayed");

        ReportStep.infoWithScreenshot("Link Your Health Policy screen displayed successfully",
                "LinkPolicyScreen");
    }

    @Test(groups = {"functionalE", "sprint2", "policyE", "healthcardE"},
            description = "Link Health Policy via Health Card Number (Manual) - Validate sucessful linking of Health Card Policy")
    public void testLinkHealthPolicyCompleteFlow() {
        healthCardNumberPage = createPage(HealthCardNumberPage::new);
        legalTermsPage = createPage(MotorPolicyPage::new);
        healthPolicyEmiratesIDPage = createPage(HealthPolicyEmiratesIDPage::new);
        ssoLoginRegisterForgotPasswordPage = createPage(SSOLoginRegisterForgotPasswordPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> healthPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
                "healthPolicy");

        String healthCardNumber = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) healthPolicyData.get("iosHealthCardNumber")
                : (String) healthPolicyData.get("androidHealthCardNumber");
        String dateOfBirth = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? (String) healthPolicyData.get("iosDateOfBirth")
                : (String) healthPolicyData.get("androidDateOfBirth");

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = "ios".equalsIgnoreCase(System.getProperty("platform"))
                ? AuthFlow.resolveRegisteredEmail(ssoData, "iosauto2")
                : AuthFlow.resolveRegisteredEmail(ssoData, "androidauto2");

        PolicyJourneyFlow.loginAndAssertDashboard(
                registeredEmail,
                healthCardNumberPage::waitForDashboardToLoad,
                legalTermsPage::isDashboardDisplayed,
                healthPolicyEmiratesIDPage::isAddHealthPolicyButtonDisplayed,
                "Add policy CTA should be displayed");
        ReportStep.infoWithScreenshot("Health policy dashboard displayed successfully", "HeealthCardDashboard");

        //Open the health policy journey.
        ReportStep.info("Opening the health policy journey");
        PolicyJourneyFlow.openHealthPolicyJourney(healthPolicyEmiratesIDPage, legalTermsPage);
        ReportStep.info("Health policy button clicked");
        ReportStep.infoWithScreenshot("Health policy terms modal displayed successfully", "HeealthCardTermsModal");

        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "ELegalTermsModal");

        PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyEmiratesIDPage, legalTermsPage);

        Assert.assertTrue(healthCardNumberPage.isHealthcardNumberOptionDisplayed(),
                "Health card option should be displayed");
        ReportStep.infoWithScreenshot("Health Card Number selection screen displayed successfully", "EHealthCardNumberScreen");

        // Select Health Card Number and complete the flow.
        ReportStep.info("Selecting Health Card Number");
        healthCardNumberPage.clickHealthCardNumberOption();

        if(healthCardNumberPage.isHealthcardNumberOptionDisplayed()){
                healthCardNumberPage.clickHealthCardNumberOption2();
        }

        ReportStep.info("Entering Health Card Number and Date of Birth");
        ssoLoginRegisterForgotPasswordPage.closeKeyboardIfVisible();

        healthCardNumberPage.enterHealthCardNumber(healthCardNumber);
        ReportStep.infoWithScreenshot("Health Card Number entered", "EHealthCardNumberEntered");
        healthCardNumberPage.clickNextButton();

        healthCardNumberPage.enterDateOfBirth(dateOfBirth);
        ReportStep.infoWithScreenshot("Date of Birth entered", "EHealthCardDOBEntered");
        healthCardNumberPage.clickVerifyLinkButton();
        

        legalTermsPage.isViewPolicyButtonDisplayed();
        legalTermsPage.isBackToHomePolicyLinkedButtonDisplayed();

        legalTermsPage.clickBackToHomePolicyLinkedButton();
        legalTermsPage.isHealthDashboardDisplayed();

         ReportStep.info("Dashboard page open after linking of policy");

        ReportStep.infoWithScreenshot(
                    "Dashboard page open after succefully linked of health policy",
                    "EDashboardLinkPolicyScreen");


        legalTermsPage.clickHealthDashboard();
        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");

        ReportStep.infoWithScreenshot(
                    "Agree T&C",
                    "ELinkPolicyScreenTC");

         PolicyJourneyFlow.acceptHealthPolicyTerms(healthPolicyEmiratesIDPage, legalTermsPage);

        legalTermsPage.isHealthCardNumberFetchDisplayed();


        ReportStep.infoWithScreenshot(
                    "Health policy details displayed",
                    "EViewPolicyScreen");

        String actualHealthCardNumber =
                healthPolicyEmiratesIDPage.getDashboardHealthCardNumberLast8FromPageSource();
        ReportStep.info("Fetched Health Card number from page source: " + actualHealthCardNumber);
        ReportStep.info("Expected Health Card number from JSON: "
                + PageSourceValueUtils.lastDigits(healthCardNumber, 8));

        Assert.assertEquals(
                actualHealthCardNumber,
                PageSourceValueUtils.lastDigits(healthCardNumber, 8),
                "Dashboard Health Card number should match the JSON value");
                
        ReportStep.info("Dashboard Health Card number matched the JSON value");

    }
}
