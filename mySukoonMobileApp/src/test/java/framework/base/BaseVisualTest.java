package framework.base;

import framework.driver.DriverManager;
import framework.model.VisualResult;
import framework.reports.ExtentTestManager;
import framework.service.ExtentAttachmentUtil;
import framework.service.VisualService;

import org.testng.Assert;

public class BaseVisualTest extends BaseTest {

    protected void assertVisualMatch(
            String... baselineNames) throws Exception {

        executeVisualValidation(
                7.5,
                false,
                null,
                baselineNames);
    }

    protected void assertVisualMatch(
            boolean approved,
            String comment,
            String... baselineNames) throws Exception {

        executeVisualValidation(
                7.5,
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
                customThreshold,
                approved,
                comment,
                baselineNames);
    }

    private void executeVisualValidation(
            double failThreshold,
            boolean approved,
            String comment,
            String... baselineNames) throws Exception {

        VisualService visualService = new VisualService();

        VisualResult result = visualService.compareFullScreen(
                DriverManager.getDriver(),
                baselineNames);

        double mismatch = result.getMismatchPercentage();

        // Always attach

        ExtentAttachmentUtil.attachImage(
                ExtentTestManager.getTest(),
                result.getBaselinePath(),
                "Original Baseline");

        ExtentAttachmentUtil.attachImage(
                ExtentTestManager.getTest(),
                result.getActualPath(),
                "Actual Screenshot");

        ExtentAttachmentUtil.attachImage(
                ExtentTestManager.getTest(),
                result.getDiffPath(),
                "Diff Screenshot");

        // Debug attachments

        if (mismatch > 2.5) {

            ExtentAttachmentUtil.attachImage(
                    ExtentTestManager.getTest(),
                    result.getCroppedPath(),
                    "Cropped Actual");

            ExtentAttachmentUtil.attachImage(
                    ExtentTestManager.getTest(),
                    result.getNormalizedPath(),
                    "Resized Baseline");
        }

        ExtentTestManager.getTest().info(
                "Mismatch Percentage : "
                        + mismatch
                        + "%");

        // Approved override

        if (approved) {

            ExtentTestManager.getTest().pass(
                    "Design Team Approved : "
                            + comment);

            return;
        }

        // PASS

        if (mismatch <= 2.5) {

            ExtentTestManager.getTest().pass(
                    "PASS : Visual match within acceptable range");

            return;
        }

        // REVIEW FAIL

        if (mismatch <= failThreshold) {

            ExtentTestManager.getTest().info(
                    "Manual design team review needed");

            Assert.fail(
                    "Visual mismatch requires design review : "
                            + mismatch
                            + "%");
        }

        // HARD FAIL

        ExtentTestManager.getTest().fail(
                "FAIL : Visual mismatch exceeded threshold");

        Assert.fail(
                "Visual mismatch too high : "
                        + mismatch
                        + "%");
    }
}