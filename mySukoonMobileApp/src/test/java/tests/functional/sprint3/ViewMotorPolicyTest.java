package tests.functional.sprint3;

import framework.base.BaseTest;
import framework.flows.AuthFlow;
import framework.pages.ViewMotorPolicyPage;
import framework.pages.RoadsideAssistancePage;
import framework.pages.GetOrangeCardPage;
import framework.pages.DownloadClaimsGuidePage;
import framework.pages.DashboardPage;
import framework.pages.FindBranchPage;
import framework.reports.ReportStep;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import data.DataLoader;

public class ViewMotorPolicyTest extends BaseTest {

    private ViewMotorPolicyPage motorPolicyPage;
    private DashboardPage dashboardPage;

   @Test(groups = {"functional", "sprint3", "viewmotor"},
        description = "Validate View Motor Policy - Core Functional Flow")
    public void validateViewMotorPolicyFlow() {

        motorPolicyPage = createPage(ViewMotorPolicyPage::new);
        dashboardPage = createPage(DashboardPage::new);

        @SuppressWarnings("unchecked")
        Map<String, Object> ssoData = (Map<String, Object>) DataLoader.get("sukoon-content.json", "sso");
        String registeredEmail = (String) ssoData.get("fullpolicy");
        String password = (String) ssoData.get("newpassword");

        AuthFlow.loginAndReachDashboard(registeredEmail, password, () -> {
          
        });

        ReportStep.info("Validate Dashboard page load and motor policy is linked");
        Assert.assertTrue(dashboardPage.isMotorLinkedDashboardDisplayed());
        ReportStep.infoWithScreenshot("Motor Linked Dashboard page", "MotorLinked");

        dashboardPage.clickMotorLinkedDashboard();
        ReportStep.info("View Motor policy screen visible");
        ReportStep.infoWithScreenshot("Motor Policy card page", "MotorPolicy");


        ReportStep.info("Validate policy card");
        Assert.assertTrue(motorPolicyPage.isPolicyCardDisplayed());
        Assert.assertTrue(motorPolicyPage.isVehicleNameDisplayed());

        ReportStep.info("Validate policy details");
        Assert.assertTrue(motorPolicyPage.isPolicyNumberDisplayed());
        Assert.assertTrue(motorPolicyPage.isPolicyDetailsDisplayed());
        Assert.assertTrue(motorPolicyPage.isPolicyPlanDisplayed());
        Assert.assertTrue(motorPolicyPage.isPolicyStartDateDisplayed());
        Assert.assertTrue(motorPolicyPage.isPolicyExcessDisplayed());

    

        Assert.assertTrue(motorPolicyPage.isClaimsSectionDisplayed());

            ReportStep.info("Scroll to claims and quick links sections");
        motorPolicyPage.scrollDownToClaimsAndQuickLinksSection();

        Assert.assertTrue(motorPolicyPage.isQuickLinksSectionDisplayed());
        ReportStep.info(" quick links section displayed");
        ReportStep.infoWithScreenshot("Quick link sections for Motor", "MotorQuickLinks");

        

        Assert.assertTrue(motorPolicyPage.isRoadsideAssistanceQuickLinkDisplayed());
        ReportStep.info(" road side links section displayed");
        Assert.assertTrue(motorPolicyPage.isOrangeCardQuickLinkDisplayed());
        ReportStep.info(" orange card links section displayed");
        Assert.assertTrue(motorPolicyPage.isDownloadClaimsGuideQuickLinkDisplayed());
        Assert.assertTrue(motorPolicyPage.isFindBranchQuickLinkDisplayed());


        ReportStep.info("Click Roadside Assistance");
        motorPolicyPage.clickRoadsideAssistance();

        RoadsideAssistancePage roadside = createPage(RoadsideAssistancePage::new);
        Assert.assertTrue(roadside.isRoadsideAssistanceTitleDisplayed());
        ReportStep.infoWithScreenshot("Motor road side page", "MotorRoadAssistnce");

        ReportStep.info("Navigate back");
        roadside.clickCloseButton();

        ReportStep.info("Click Get Orange Card");
        motorPolicyPage.clickOrangeCard();
        ReportStep.infoWithScreenshot("Motor Orange card page", "MotorOrangeCard");

        // GetOrangeCardPage orangeCardPage = createPage(GetOrangeCardPage::new);
        // Assert.assertTrue(orangeCardPage.isOrangeCardScreenDisplayed());

        // ReportStep.info("Navigate back from Orange Card");
        // orangeCardPage.navigateBack();

        // ReportStep.info("Click Download Claims Guide");
        // motorPolicyPage.clickDownloadGuide();

        // DownloadClaimsGuidePage downloadClaimsGuidePage = createPage(DownloadClaimsGuidePage::new);
        // Assert.assertTrue(downloadClaimsGuidePage.isDownloadClaimsGuideScreenDisplayed());

        // ReportStep.info("Navigate back from Download Claims Guide");
        // downloadClaimsGuidePage.navigateBack();

        // ReportStep.info("Click Find Branch");
        // motorPolicyPage.clickFindBranch();

        // FindBranchPage branchPage = createPage(FindBranchPage::new);
        // Assert.assertTrue(branchPage.isBranchTitleDisplayed());

        // ReportStep.info("Back to policy");
        // branchPage.clickBackArrow();
    }
}
