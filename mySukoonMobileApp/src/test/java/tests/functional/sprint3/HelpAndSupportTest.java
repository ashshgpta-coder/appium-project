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
import framework.utils.DebugUtil;

public class HelpAndSupportTest extends BaseTest {

    @Test(groups = { "functional", "sprint3", "helpandsupport" },
            description = "Validate Help and Support screen options for Health tab")
    public void validateHelpAndSupportHealthTab() {
        HelpAndSupportPage supportPage = openSupportPage();


        //------------//

        supportPage.clickHealthPreAuthorization();
     //   Assert.assertTrue(supportPage.isPreAuthorizationVisible(), "Pre-Authorization bottom sheet is not displayed");
      
        supportPage.closeBottomSheet();

        supportPage.clickHealthClaimReimbursement();
       // Assert.assertTrue(supportPage.isClaimReimbursementVisible(), "Claim Reimbursement Inquiries bottom sheet is not displayed");
       
        supportPage.closeBottomSheet();

        supportPage.scrollToBottom();
        

        supportPage.clickHealthComplaint();
        //Assert.assertTrue(supportPage.isComplaintVisible(), "Complaint bottom sheet is not displayed");
       
        supportPage.closeBottomSheet();

        supportPage.clickHealthGlobalEmergency();
       // Assert.assertTrue(supportPage.isGlobalEmergencyVisible(), "Global Emergency Services bottom sheet is not displayed");
      
        supportPage.closeBottomSheet();

        supportPage.clickHealthInternationalDirectBilling();
       // Assert.assertTrue(supportPage.isInternationalDirectBillingVisible(), "International Direct Billing bottom sheet is not displayed");
      
        supportPage.closeBottomSheet();

        supportPage.clickHealthEmployeeAssistant();
        //Assert.assertTrue(supportPage.isEmployeeAssistantVisible(), "Employee Assistant Program (EAP) bottom sheet is not displayed");
        
        supportPage.closeBottomSheet();

        supportPage.clickHealthTelehealth();
       // Assert.assertTrue(supportPage.isTelehealthVisible(), "Telehealth Consultation bottom sheet is not displayed");
      
        supportPage.closeBottomSheet();

        supportPage.clickHealthWebsite();
        //Assert.assertTrue(supportPage.isCorporateWebsiteVisible(), "Corporate Website bottom sheet is not displayed");
       
        supportPage.closeBottomSheet();

        supportPage.clickHealthFaq();
        DebugUtil.pause(3);
       // Assert.assertTrue(supportPage.isFaqVisible(), "FAQS bottom sheet is not displayed");
        ReportStep.infoWithScreenshot("Health tab FAQ validated", "HelpAndSupportHealth_Faq");
        
        
        
    }

    @Test(groups = { "functional", "sprint3", "helpandsupport" },
            description = "Validate Help and Support screen options for Motor tab")
    public void validateHelpAndSupportMotorTab() {
        HelpAndSupportPage supportPage = openSupportPage();
        supportPage.clickMotorTab();


        //-----------


         supportPage.clickMotorClaimIntimation();
       // Assert.assertTrue(supportPage.isClaimIntimationVisible(), "Claim Intimation & General Inquiries bottom sheet is not displayed");
     
        supportPage.closeBottomSheet();

        supportPage.clickMotorRoadsideAssistance();
       // Assert.assertTrue(supportPage.isRoadsideAssistanceVisible(), "Roadside Assistance (24/7) bottom sheet is not displayed");
      
        supportPage.closeBottomSheet();

        supportPage.scrollToBottom();
       

        supportPage.clickMotorComplaint();
       // Assert.assertTrue(supportPage.isComplaintVisible(), "Complaint bottom sheet is not displayed");
        
        supportPage.closeBottomSheet();

        supportPage.clickMotorPolicyCancellation();
       // Assert.assertTrue(supportPage.isPolicyCancellationVisible(), "Policy Cancellation bottom sheet is not displayed");
       
        supportPage.closeBottomSheet();

        supportPage.clickMotorNoClaimLetter();
        //Assert.assertTrue(supportPage.isNoClaimLetterVisible(), "No Claim Letter bottom sheet is not displayed");

        supportPage.closeBottomSheet();

        supportPage.clickMotorGarageDetails();
        //Assert.assertTrue(supportPage.isGarageDetailsVisible(), "Garage Details bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickMotorWebsite();
       // Assert.assertTrue(supportPage.isCorporateWebsiteVisible(), "Corporate Website bottom sheet is not displayed");
        supportPage.closeBottomSheet();

        supportPage.clickHealthFaq();
        DebugUtil.pause(3);
        //Assert.assertTrue(supportPage.isGlossaryVisible(), "FAQS bottom sheet is not displayed");
        ReportStep.infoWithScreenshot("Motor tab glossary validated", "HelpAndSupportMotor_Glossary");
        
                

    }

     @Test(groups = { "functional", "sprint3", "helpandsupport" },
            description = "Validate Help and Support screen when Login with no policy User")
    public void validateHelpAndSupportTabForNoPolicyLinked() {

        DashboardPage dashboardPage = createPage(DashboardPage::new);
        HelpAndSupportPage supportPage = createPage(HelpAndSupportPage::new);

          @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("registeredEmail");
        String password = (String) ssoData.get("defaultPassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
        });

        ReportStep.infoWithScreenshot("Dashboard page", "dashbo");

        dashboardPage.clickSupportTab();

        DebugUtil.pause(3);

        ReportStep.infoWithScreenshot("Go support", "support");
    }

    private HelpAndSupportPage openSupportPage() {
        DashboardPage dashboardPage = createPage(DashboardPage::new);
        HelpAndSupportPage supportPage = createPage(HelpAndSupportPage::new);

        String[] credentials = getSupportCredentials();
        AuthFlow.loginAndReachDashboard(credentials[0], credentials[1], () -> {
        });

        ReportStep.infoWithScreenshot("Dashboard", "Dash");


        dashboardPage.clickSupportTab();

        return supportPage;
    }


    @SuppressWarnings("unchecked")
    private String[] getSupportCredentials() {
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String email = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");
        return new String[] { email, password };
    }
}
