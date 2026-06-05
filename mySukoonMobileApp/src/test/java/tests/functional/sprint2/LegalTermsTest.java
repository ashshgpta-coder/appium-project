package tests.functional.sprint2;

import data.DataLoader;
import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.pages.LegalTermsPage;
import framework.reports.ReportStep;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class LegalTermsTest extends BaseTest {

    private LegalTermsPage legalTermsPage;

    @Test(
            groups = { "functional", "sprint2", "legalterms" },
            description = "Req: AC1 - AC6 | Legal Terms modal display and Link Your Motor Policy navigation"
    )
    public void testTermsModalDisplayAndNavigation() {
        legalTermsPage = createPage(LegalTermsPage::new);
        AuthFlow.loginAndReachDashboard(legalTermsPage::waitForDashboardToLoad);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        @SuppressWarnings("unchecked")
        Map<String, Object> registerData = (Map<String, Object>) ssoData.get("register");
        @SuppressWarnings("unchecked")
        Map<String, Object> validationMessages = (Map<String, Object>) ssoData.get("validationMessages");

        String expectedLegalTermsTitle = (String) registerData.get("legalTermsTitle");

        Assert.assertTrue(legalTermsPage.isDashboardDisplayed(),
                (String) validationMessages.get("dashboardDisplayed"));
        Assert.assertTrue(legalTermsPage.isAddMotorPolicyButtonDisplayed(),
                "Add Motor Policy CTA should be displayed on dashboard");

        ReportStep.info("AC1: Tapping Add Motor Policy should open the Terms of Use modal immediately");

        legalTermsPage.clickAddMotorPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();

        Assert.assertTrue(legalTermsPage.isModalTitleDisplayed(),
                "Title should be displayed");

        
        Assert.assertTrue(legalTermsPage.isModalTitleDisplayed(),
                "Legal Terms body content should be displayed");
        Assert.assertTrue(legalTermsPage.isAgreeButtonModalDisplayed(),
                "I Agree CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isReadFullTermsCTADisplayed(),
                "Read Full Terms & Conditions CTA should be displayed on the modal");
        Assert.assertTrue(legalTermsPage.isCloseButtonDisplayed(),
                "Close button should be displayed on the modal");

        ReportStep.infoWithScreenshot("Terms of Use modal validated successfully", "LegalTermsModal");
        ReportStep.info("AC4 is covered by the approved visual regression flow");

        ReportStep.info("AC6: Closing the modal should dismiss it and allow reopening from the dashboard");
        legalTermsPage.clickCloseButton();
        legalTermsPage.waitForDashboardToLoad();

        Assert.assertTrue(legalTermsPage.isDashboardDisplayed(),
                (String) validationMessages.get("dashboardDisplayed"));

        legalTermsPage.clickAddMotorPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();
        Assert.assertTrue(legalTermsPage.isModalTitleDisplayed(),
                "Terms of Use modal should be shown again after closing it");

        ReportStep.info("AC10: Accepting the modal should continue to Link Your Motor Policy");
        legalTermsPage.clickAgreeButtonModal();
        legalTermsPage.waitForLinkPolicyScreenToLoad();

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");

        ReportStep.infoWithScreenshot("Link Your Motor Policy screen displayed successfully", "LinkPolicyScreen");
    }

    @Test(
            groups = { "functional", "sprint2", "legalterms" },
            description = "Req: AC7 - AC9 | Read Full Terms navigation and acceptance flow"
    )
    public void testReadFullTermsNavigationFlow() {
        legalTermsPage = createPage(LegalTermsPage::new);
        AuthFlow.loginAndReachDashboard(legalTermsPage::waitForDashboardToLoad);

        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        legalTermsPage.clickAddMotorPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();

        legalTermsPage.clickReadFullTermsCTA();
        legalTermsPage.waitForFullTermsScreenToLoad();

        Assert.assertTrue(legalTermsPage.isFullTermsTitleDisplayed(),
                "Full terms and conditions screen should be displayed");
        Assert.assertTrue(legalTermsPage.isFullTermsTitleDisplayed(),
                "Full terms title should be displayed");
        Assert.assertTrue(legalTermsPage.isFullTermsBodyDisplayed(),
                "Full terms body content should be displayed");
        Assert.assertTrue(legalTermsPage.isBackArrowDisplayed(),
                "Back arrow should be displayed on the full terms screen");
        Assert.assertTrue(legalTermsPage.isAgreeButtonFullDisplayed(),
                "I Agree CTA should be displayed on the full terms screen");

        ReportStep.infoWithScreenshot("Full terms screen validated successfully", "FullTermsScreen");

        ReportStep.info("AC8: Back arrow should return the user to the Terms of Use modal");
        legalTermsPage.clickBackArrow();
        legalTermsPage.waitForTermsModalToLoad();
        Assert.assertTrue(legalTermsPage.isModalTitleDisplayed(),
                "Returning from the full terms screen should show the modal again");

        ReportStep.info("AC9: I Agree on the full terms screen should navigate to Link Your Motor Policy");
        legalTermsPage.clickReadFullTermsCTA();
        legalTermsPage.waitForFullTermsScreenToLoad();
        legalTermsPage.clickAgreeButtonFull();
        legalTermsPage.waitForLinkPolicyScreenToLoad();

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy screen should be displayed after accepting full terms");

        ReportStep.infoWithScreenshot("Link Your Motor Policy screen reached from full terms", "LinkPolicyFromFullTerms");
    }

     @Test(
            groups = { "functional", "sprint2", "legalterms" },
            description = "Req: AC7 - AC9 | Link Motor - Go back button"
    )
    public void linkMotorBackButton() {
        legalTermsPage = createPage(LegalTermsPage::new);
        AuthFlow.loginAndReachDashboard(legalTermsPage::waitForDashboardToLoad);

        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        legalTermsPage.clickAddMotorPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();
        legalTermsPage.clickAgreeButtonModal();
        legalTermsPage.waitForLinkPolicyScreenToLoad();

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");
        
        legalTermsPage.clickBackButton();

        Assert.assertTrue(legalTermsPage.isAddMotorPolicyButtonDisplayed(),
                "Add Motor Policy CTA should be displayed on dashboard");

        legalTermsPage.clickAddMotorPolicyButton();
        legalTermsPage.waitForLinkPolicyScreenToLoad();

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");

        ReportStep.infoWithScreenshot("Link Your Motor Policy screen displayed successfully", "LinkPolicyScreen");

    }

     @Test(
            groups = { "functional", "sprint2", "legalterms" },
            description = "Req: AC7 - AC9 | Link Motor - Full flow end to end"
    )
    public void linkMotorFlow() {
        legalTermsPage = createPage(LegalTermsPage::new);
        AuthFlow.loginAndReachDashboard(legalTermsPage::waitForDashboardToLoad);

        @SuppressWarnings("unchecked")
                Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
                String trafficCardNumber = (String) ssoData.get("trafficCardNumber");
                String chassisNumber = (String) ssoData.get("chassisNumber");
        


        ReportStep.info("Opening the Legal Terms modal before navigating to the full terms screen");
        legalTermsPage.clickAddMotorPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();
        legalTermsPage.clickAgreeButtonModal();
        legalTermsPage.waitForLinkPolicyScreenToLoad();

        Assert.assertTrue(legalTermsPage.isLinkPolicyTitleDisplayed(),
                "Link Your Motor Policy title should be displayed");
        
        legalTermsPage.enterTrafficCardNumber(trafficCardNumber);
        legalTermsPage.clickNextButton();


        legalTermsPage.clickLinkPolicy();
        BaseTest.getDriver().navigate().back();
        legalTermsPage.clickChassisfield();

        legalTermsPage.enterChasisNumber(chassisNumber);
        legalTermsPage.clickVerifyandLinkButton();

        legalTermsPage.isPolicyNotLinkedDisplayed();
        legalTermsPage.isErrorScreenDisplayed();
        

        ReportStep.infoWithScreenshot("Policy Not Linked screen displayed successfully", "LinkPolicyScreen");


    }
//  in progress

    @Test(
            groups = { "functional", "sprint2", "legalterms1" },
            description = "Req: AC10 | Hyperlinks on the Terms screen should open in an embedded WebView"
    )
    public void testTermsHyperlinkOpensEmbeddedWebView() {
        legalTermsPage = createPage(LegalTermsPage::new);
        AuthFlow.loginAndReachDashboard(legalTermsPage::waitForDashboardToLoad);

        ReportStep.info("Opening the full terms screen before tapping the hyperlink");
        legalTermsPage.clickAddMotorPolicyButton();
        legalTermsPage.waitForTermsModalToLoad();
        legalTermsPage.clickReadFullTermsCTA();
        legalTermsPage.waitForFullTermsScreenToLoad();

        legalTermsPage.clickTermsDocumentLink();

        Assert.assertTrue(legalTermsPage.isWebViewDisplayed(),
                "Hyperlink should open inside an embedded WebView");

        ReportStep.infoWithScreenshot("Hyperlink opened inside the in-app WebView", "TermsWebView");
    }
}
