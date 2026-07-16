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
        HelpAndSupportPage supportPage = openSupportPage();
        

        validateHealthTabOptions(supportPage);
    }

    @Test(groups = { "functional", "sprint3", "helpandsupport" },
            description = "Validate Help and Support screen options for Motor tab")
    public void validateHelpAndSupportMotorTab() {
        HelpAndSupportPage supportPage = openSupportPage();
        supportPage.clickMotorTab();

        validateMotorTabOptions(supportPage);
    }

    private HelpAndSupportPage openSupportPage() {
        DashboardPage dashboardPage = createPage(DashboardPage::new);
        HelpAndSupportPage supportPage = createPage(HelpAndSupportPage::new);

        String[] credentials = getSupportCredentials();
        AuthFlow.loginAndReachDashboard(credentials[0], credentials[1], () -> {
        });

        dashboardPage.clickSupportTab();

        return supportPage;
    }

    private void validateHealthTabOptions(HelpAndSupportPage supportPage) {
        supportPage.clickHealthPreAuthorization();
        Assert.assertTrue(supportPage.isPreAuthorizationVisible(), "Pre-Authorization bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickHealthClaimReimbursement();
        Assert.assertTrue(supportPage.isClaimReimbursementVisible(), "Claim Reimbursement Inquiries bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.scrollToBottom();
        ReportStep.infoWithScreenshot("Health tab scrolled to bottom", "HelpAndSupportHealthBottom");

        supportPage.clickHealthComplaint();
        Assert.assertTrue(supportPage.isComplaintVisible(), "Complaint bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickHealthGlobalEmergency();
        Assert.assertTrue(supportPage.isGlobalEmergencyVisible(), "Global Emergency Services bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickHealthInternationalDirectBilling();
        Assert.assertTrue(supportPage.isInternationalDirectBillingVisible(), "International Direct Billing bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickHealthEmployeeAssistant();
        Assert.assertTrue(supportPage.isEmployeeAssistantVisible(), "Employee Assistant Program (EAP) bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickHealthTelehealth();
        Assert.assertTrue(supportPage.isTelehealthVisible(), "Telehealth Consultation bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickHealthWebsite();
        Assert.assertTrue(supportPage.isCorporateWebsiteVisible(), "Corporate Website bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickHealthFaq();
        Assert.assertTrue(supportPage.isFaqVisible(), "FAQS bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        ReportStep.infoWithScreenshot("Health tab validation completed", "HelpAndSupportHealth");
    }

    private void validateMotorTabOptions(HelpAndSupportPage supportPage) {
        supportPage.clickMotorClaimIntimation();
        Assert.assertTrue(supportPage.isClaimIntimationVisible(), "Claim Intimation & General Inquiries bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickMotorRoadsideAssistance();
        Assert.assertTrue(supportPage.isRoadsideAssistanceVisible(), "Roadside Assistance (24/7) bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.scrollToBottom();
        ReportStep.infoWithScreenshot("Motor tab scrolled to bottom", "HelpAndSupportMotorBottom");

        supportPage.clickMotorComplaint();
        Assert.assertTrue(supportPage.isComplaintVisible(), "Complaint bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickMotorPolicyCancellation();
        Assert.assertTrue(supportPage.isPolicyCancellationVisible(), "Policy Cancellation bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.scrollToBottom();
        ReportStep.infoWithScreenshot("Motor tab scrolled to bottom", "HelpAndSupportMotorBottom");

        supportPage.clickMotorNoClaimLetter();
        Assert.assertTrue(supportPage.isNoClaimLetterVisible(), "No Claim Letter bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickMotorGarageDetails();
        Assert.assertTrue(supportPage.isGarageDetailsVisible(), "Garage Details bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickMotorWebsite();
        Assert.assertTrue(supportPage.isCorporateWebsiteVisible(), "Corporate Website bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickMotorGlossary();
        Assert.assertTrue(supportPage.isGlossaryVisible(), "FAQS bottom sheet is not displayed");
        supportPage.closeBottomSheet();
                

        ReportStep.infoWithScreenshot("Motor tab validation completed", "HelpAndSupportMotor");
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
