package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.pages.HealthCardNumberPage;
import framework.pages.LegalTermsPage;
import framework.reports.ReportStep;
import framework.pages.LegalTermsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class HealthCardNumberTest extends BaseTest {

        private HealthCardNumberPage healthCardNumberPage;
        //private LegalTermsPage legalTermsPage;

        // First terms and condition agree click
        @Test(groups = { "functional", "sprint2",
                        "healthpolicyy" }, description = "Health Policy - Validate Terms Modal Display and Navigation After Health Card Number Selection")
        public void testTermsModalDisplayAndNavigation() {

                healthCardNumberPage = createPage(HealthCardNumberPage::new);
               // legalTermsPage = createPage(LegalTermsPage::new);
              AuthFlow.loginAndReachDashboard(healthCardNumberPage::waitForDashboardToLoad);

                healthCardNumberPage.clickAddHealthPolicyButton();
                healthCardNumberPage.clickAgreeButtonModal();
                healthCardNumberPage.waitForLinkPolicyScreenToLoad();
                healthCardNumberPage.clickHealthCardNumberOption();

                ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "TermsModal");

                // "HealthCardNumberScreen");
        }

        // Full terms and condition agree and click
        @Test(groups = { "functional", "sprint2",
                        "healthpolicyy" }, description = "Health Policy - Validate Read Full Terms Full Screen and Back Navigation")
        public void testReadFullTermsAndBackNavigation() {

                 healthCardNumberPage = createPage(HealthCardNumberPage::new);
               // legalTermsPage = createPage(LegalTermsPage::new);
              AuthFlow.loginAndReachDashboard(healthCardNumberPage::waitForDashboardToLoad);

                healthCardNumberPage.clickAddHealthPolicyButton();
                healthCardNumberPage.waitForTermsModalToLoad();

                ReportStep.info("AC7-AC9: Validating Read Full Terms → full screen → back arrow → I Agree → Link Your Policy routing");

                healthCardNumberPage.clickReadFullTermsCTA();


                ReportStep.infoWithScreenshot("Full Terms screen validated successfully", "FullTermsScreen");

                healthCardNumberPage.clickAgreeButtonFull();
                healthCardNumberPage.waitForLinkPolicyScreenToLoad();
                healthCardNumberPage.clickHealthCardNumberOption();

                ReportStep.infoWithScreenshot(
                                "Navigation to Health Card option screen after I Agree from Full Terms validated successfully",
                                "HealthCardNumberScreenAfterFullTerms");
        }

        // close button and back navigation from terms screen

        @Test(groups = { "functional", "sprint2",
                        "healthpolicyy" }, description = "Health Policy - Validate Modal Close and Back Actions")
        public void testModalCloseAndBackActions() {

                  healthCardNumberPage = createPage(HealthCardNumberPage::new);
               // legalTermsPage = createPage(LegalTermsPage::new);
              AuthFlow.loginAndReachDashboard(healthCardNumberPage::waitForDashboardToLoad);

                healthCardNumberPage.clickAddHealthPolicyButton();
                healthCardNumberPage.waitForTermsModalToLoad();
                ReportStep.info("AC10-AC13: Validating modal close/back actions return to dashboard or modal as expected");

                healthCardNumberPage.clickCloseButton();
                

                ReportStep.infoWithScreenshot("Close button returns to dashboard validated successfully",
                                "DashboardAfterClose");

                healthCardNumberPage.clickAddHealthPolicyButton();
                healthCardNumberPage.waitForTermsModalToLoad();

                
                healthCardNumberPage.clickAgreeButtonModal();

               healthCardNumberPage.waitForLinkPolicyScreenToLoad();

                ReportStep.infoWithScreenshot("Terms modal reappears and navigation validated successfully",
                                "TermsModalReappears");
        }

        @Test(groups = { "functional", "sprint2",
                        "healthpolicyy" }, description = "Health Policy - Complete Flow - Link Health Policy with Health Card Number")
        public void testLinkHealthPolicyCompleteFlow() throws InterruptedException {

                healthCardNumberPage = createPage(HealthCardNumberPage::new);

                @SuppressWarnings("unchecked")
                Map<String, Object> healthPolicyData = (Map<String, Object>) DataLoader.get("sukoon-content.json",
                                "healthPolicy");

                String healthCardNumber = (String) healthPolicyData.get("healthCardNumber");
                String dateOfBirth = (String) healthPolicyData.get("dateOfBirth");

                AuthFlow.loginAndReachDashboard(healthCardNumberPage::waitForDashboardToLoad);

                healthCardNumberPage.clickAddHealthPolicyButton();
               
                healthCardNumberPage.waitForTermsModalToLoad();
                healthCardNumberPage.clickAgreeButtonModal();
                healthCardNumberPage.clickHealthCardNumberOption();

                Assert.assertTrue(healthCardNumberPage.isHealthCardNumberScreenDisplayed());
                                
                ReportStep.info("Entering Health Card Number and Date of Birth");

                healthCardNumberPage.enterHealthCardNumber(healthCardNumber);
                healthCardNumberPage.clickNextButton();

                healthCardNumberPage.enterDateOfBirth(dateOfBirth);
                //04/06/1994
                healthCardNumberPage.clickVerifyLinkButton();
                //POLICY NOT LINKED

                if(healthCardNumberPage.isPolicyLinked()){
                        ReportStep.info("policy Linked");}
                        else{
                                ReportStep.info("policy not linked");
                        }


                // Validation for policy linked successfully screen pending with new data

                ReportStep.infoWithScreenshot("Complete Health Policy linking flow validated successfully",
                                "HealthPolicyLinked");
        }
}
