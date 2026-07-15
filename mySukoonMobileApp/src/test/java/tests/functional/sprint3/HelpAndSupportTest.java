package tests.functional.sprint3;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.pages.DashboardPage;
import framework.pages.HelpAndSupportPage;
import framework.reports.ReportStep;

public class HelpAndSupportTest extends BaseTest {

    @Test(groups = { "functional", "sprint3", "helpandsupport" },
            description = "Validate Help and Support screen options for Health tab")
    public void validateHelpAndSupportHealthTab() {

        DashboardPage dashboardPage = createPage(DashboardPage::new);
        HelpAndSupportPage supportPage = createPage(HelpAndSupportPage::new);

        String[] credentials = getSupportCredentials();
        AuthFlow.loginAndReachDashboard(credentials[0], credentials[1], () -> {
        });

        dashboardPage.clickSupportTab();

        assertCommonSupportElements(supportPage);
        //supportPage.clickHealthTab();

        Assert.assertTrue(supportPage.isHealthTabDisplayed(), "Health tab is not displayed");

        assertAndClick(supportPage.isHealthPreAuthorizationDisplayed(),
                supportPage::clickHealthPreAuthorization,
                "Pre-Authorization button is not displayed");
        assertAndClick(supportPage.isHealthClaimReimbursementDisplayed(),
                supportPage::clickHealthClaimReimbursement,
                "Claim Reimbursement Inquiries button is not displayed");
        assertAndClick(supportPage.isHealthComplaintDisplayed(),
                supportPage::clickHealthComplaint,
                "Complaint button is not displayed");
        assertAndClick(supportPage.isHealthGlobalEmergencyDisplayed(),
                supportPage::clickHealthGlobalEmergency,
                "Global Emergency Services button is not displayed");

        supportPage.scrollToBottom();
        ReportStep.infoWithScreenshot("Health tab scrolled to bottom", "HelpAndSupportHealthBottom");

        assertAndClick(supportPage.isHealthInternationalDirectBillingDisplayed(),
                supportPage::clickHealthInternationalDirectBilling,
                "International Direct Billing button is not displayed");
        assertAndClick(supportPage.isHealthEmployeeAssistantDisplayed(),
                supportPage::clickHealthEmployeeAssistant,
                "Employee Assistant Program (EAP) button is not displayed");
        assertAndClick(supportPage.isHealthTelehealthDisplayed(),
                supportPage::clickHealthTelehealth,
                "Telehealth Consultation button is not displayed");
        assertAndClick(supportPage.isHealthWebsiteDisplayed(),
                supportPage::clickHealthWebsite,
                "Website button is not displayed");
        assertAndClick(supportPage.isHealthGlossaryDisplayed(),
                supportPage::clickHealthGlossary,
                "Glossary button is not displayed");
        assertAndClick(supportPage.isHealthFaqDisplayed(),
                supportPage::clickHealthFaq,
                "FAQ button is not displayed");

        ReportStep.infoWithScreenshot("Health tab validation completed", "HelpAndSupportHealth");
    }

    @Test(groups = { "functional", "sprint3", "helpandsupport" },
            description = "Validate Help and Support screen options for Motor tab")
    public void validateHelpAndSupportMotorTab() {

        DashboardPage dashboardPage = createPage(DashboardPage::new);
        HelpAndSupportPage supportPage = createPage(HelpAndSupportPage::new);

        String[] credentials = getSupportCredentials();
        AuthFlow.loginAndReachDashboard(credentials[0], credentials[1], () -> {
        });

        dashboardPage.clickSupportTab();

        assertCommonSupportElements(supportPage);
        supportPage.clickMotorTab();

        Assert.assertTrue(supportPage.isMotorTabDisplayed(), "Motor tab is not displayed");

        assertAndClick(supportPage.isMotorClaimIntimationDisplayed(),
                supportPage::clickMotorClaimIntimation,
                "Claim Intimation & General Inquiries button is not displayed");
        assertAndClick(supportPage.isMotorRoadsideAssistanceDisplayed(),
                supportPage::clickMotorRoadsideAssistance,
                "Roadside Assistance (24/7) button is not displayed");
        assertAndClick(supportPage.isMotorComplaintDisplayed(),
                supportPage::clickMotorComplaint,
                "Complaint button is not displayed");
        assertAndClick(supportPage.isMotorPolicyCancellationDisplayed(),
                supportPage::clickMotorPolicyCancellation,
                "Policy Cancellation button is not displayed");

        supportPage.scrollToBottom();
        ReportStep.infoWithScreenshot("Motor tab scrolled to bottom", "HelpAndSupportMotorBottom");

        assertAndClick(supportPage.isMotorNoClaimLetterDisplayed(),
                supportPage::clickMotorNoClaimLetter,
                "No Claim Letter button is not displayed");
        assertAndClick(supportPage.isMotorGarageDetailsDisplayed(),
                supportPage::clickMotorGarageDetails,
                "Garage Details button is not displayed");
        assertAndClick(supportPage.isMotorWebsiteDisplayed(),
                supportPage::clickMotorWebsite,
                "Website button is not displayed");
        assertAndClick(supportPage.isMotorGlossaryDisplayed(),
                supportPage::clickMotorGlossary,
                "Glossary button is not displayed");

        ReportStep.infoWithScreenshot("Motor tab validation completed", "HelpAndSupportMotor");
    }

    private void assertCommonSupportElements(HelpAndSupportPage supportPage) {
        Assert.assertTrue(supportPage.isHelpAndSupportHeaderDisplayed(),
                "Help and Support header is not displayed");
        Assert.assertTrue(supportPage.isSupportSectionTitleDisplayed(),
                "Support section title is not displayed");
        Assert.assertTrue(supportPage.isGeneralCardDisplayed(),
                "General inquiries card is not displayed");
        Assert.assertTrue(supportPage.isGeneralPhone0Displayed(),
                "General phone option 1 is not displayed");
        Assert.assertTrue(supportPage.isGeneralPhone1Displayed(),
                "General phone option 2 is not displayed");
        Assert.assertTrue(supportPage.isGeneralEmailDisplayed(),
                "General email option is not displayed");
        Assert.assertTrue(supportPage.isHealthTabDisplayed(),
                "Health tab is not displayed");
        Assert.assertTrue(supportPage.isMotorTabDisplayed(),
                "Motor tab is not displayed");
        Assert.assertTrue(supportPage.isHelpFabDisplayed(),
                "Need help? Contact us button is not displayed");

        if (isIOS()) {
            Assert.assertTrue(supportPage.isNotificationsButtonDisplayed(),
                    "Notifications button is not displayed on iOS");
        }
    }

    private void assertAndClick(boolean displayed, Runnable clickAction, String message) {
        Assert.assertTrue(displayed, message);
        clickAction.run();
    }

    @SuppressWarnings("unchecked")
    private String[] getSupportCredentials() {
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String email = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");
        return new String[] { email, password };
    }
}
