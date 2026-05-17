package framework.base;

import framework.config.VisualConfig;
import framework.driver.DriverManager;
import framework.model.BaselineType;
import framework.model.VisualResult;
import framework.reports.ExtentTestManager;
import framework.service.ExtentAttachmentUtil;
import framework.service.VisualService;

import org.testng.Assert;

public class BaseVisualTest extends BaseTest {

        // =========================================
        // DEFAULT FIGMA MODE
        // =========================================

        protected void assertVisualMatch(
                        String... baselineNames) throws Exception {

                executeVisualValidation(
                                BaselineType.FIGMA,
                                false,
                                null,
                                baselineNames);
        }

        // =========================================
        // REAL MODE
        // =========================================

        protected void assertVisualMatch(
                        BaselineType baselineType,
                        String... baselineNames) throws Exception {

                executeVisualValidation(
                                baselineType,
                                false,
                                null,
                                baselineNames);
        }

        // =========================================
        // APPROVED OVERRIDE
        // =========================================

        protected void assertVisualMatch(
                        boolean approved,
                        String comment,
                        String... baselineNames) throws Exception {

                executeVisualValidation(
                                BaselineType.FIGMA,
                                approved,
                                comment,
                                baselineNames);
        }

        protected void assertVisualMatch(
                        double customThreshold,
                        boolean approved,
                        String comment,
                        String... baselineNames) throws Exception {

                executeVisualValidation(
                                BaselineType.FIGMA,
                                approved,
                                comment,
                                baselineNames);
        }

        // =========================================
        // INTERNAL EXECUTION
        // =========================================

        private void executeVisualValidation(

                        BaselineType baselineType,
                        boolean approved,
                        String comment,
                        String... baselineNames) throws Exception {

                VisualService visualService = new VisualService();

                VisualResult result = visualService.compareFullScreen(

                                DriverManager.getDriver(),
                                baselineType,
                                baselineNames);

                double mismatch = result.getMismatchPercentage();

                // =====================================
                // ALWAYS ATTACH
                // =====================================

                ExtentAttachmentUtil.attachImage(

                                ExtentTestManager.getTest(),
                                result.getCroppedActualPath(),
                                "Cropped Actual");

                ExtentAttachmentUtil.attachImage(

                                ExtentTestManager.getTest(),
                                result.getComparisonBaselinePath(),

                                baselineType == BaselineType.FIGMA
                                                ? "Normalized Baseline"
                                                : "Cropped Real Baseline");

                ExtentAttachmentUtil.attachImage(

                                ExtentTestManager.getTest(),
                                result.getDiffPath(),
                                "Diff Screenshot");

                ExtentTestManager.getTest().info(

                                "Mismatch Percentage : "
                                                + mismatch
                                                + "%");

                // =====================================
                // APPROVED OVERRIDE
                // =====================================

                if (approved) {

                        ExtentTestManager.getTest().pass(

                                        "Design Team Approved : "
                                                        + comment);

                        return;
                }

                // =====================================
                // FIGMA MODE
                // =====================================

                if (baselineType == BaselineType.FIGMA) {

                        if (mismatch <= VisualConfig.FIGMA_REVIEW_THRESHOLD) {

                                ExtentTestManager.getTest().info("Review required for design team");

                                return;
                        }

                        ExtentTestManager.getTest().fail(

                                        "Review required for test and design team");

                        Assert.fail(

                                        "Visual mismatch exceeded FIGMA threshold : "
                                                        + mismatch
                                                        + "%");

                }

                // =====================================
                // REAL MODE
                // =====================================

                if (mismatch <= VisualConfig.REAL_FAIL_THRESHOLD) {

                        ExtentTestManager.getTest().pass(

                                        "PASS : Real baseline validation successful");

                        return;
                }

                ExtentTestManager.getTest().fail(

                                "FAIL : Real baseline mismatch detected");

                Assert.fail(

                                "Real baseline mismatch : "
                                                + mismatch
                                                + "%");
        }
}
