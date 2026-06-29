package tests.functional.sprint3;

import framework.base.BaseTest;
import framework.pages.ViewMotorPolicyPage;
import framework.pages.RoadsideAssistancePage;
import framework.pages.FindBranchPage;
import framework.reports.ReportStep;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ViewMotorPolicyTest extends BaseTest {

    private ViewMotorPolicyPage policyPage;

    @Test(description = "Validate View Motor Policy - Core Functional Flow")
    public void validateViewMotorPolicyFlow() {

        policyPage = createPage(ViewMotorPolicyPage::new);

        ReportStep.info("Validate screen load");
        Assert.assertTrue(policyPage.isScreenLoaded());

        ReportStep.info("Validate policy card");
        Assert.assertTrue(policyPage.isPolicyCardDisplayed());

        ReportStep.info("Validate policy details");
        Assert.assertTrue(policyPage.isVehicleNameDisplayed());
        Assert.assertTrue(policyPage.isPolicyNumberDisplayed());

        ReportStep.info("Swipe carousel");
        policyPage.swipeCarousel();

        ReportStep.info("Validate claims");
        if (policyPage.isClaimDisplayed()) {
            ReportStep.info("Claim present");
        } else {
            Assert.assertTrue(policyPage.isNoClaimsDisplayed());
        }

        ReportStep.info("Click Roadside Assistance");
        policyPage.clickRoadsideAssistance();

        RoadsideAssistancePage roadside = createPage(RoadsideAssistancePage::new);
        Assert.assertTrue(roadside.isRoadsideAssistanceTitleDisplayed());

        ReportStep.info("Navigate back");
        roadside.clickUaeButton(); // sample action

        ReportStep.info("Click Find Branch");
        policyPage.clickFindBranch();

        FindBranchPage branchPage = createPage(FindBranchPage::new);
        Assert.assertTrue(branchPage.isBranchTitleDisplayed());

        ReportStep.info("Back to policy");
        branchPage.navigateBack();

        ReportStep.info("Click Get Quote Banner");
        policyPage.clickQuoteBanner();
    }
}