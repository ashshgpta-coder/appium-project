package framework.service;

import framework.config.VisualConfig;
import framework.model.BaselineType;
import framework.model.VisualResult;
import framework.utils.ImageCropUtil;
import framework.utils.ImageResizeUtil;
import framework.utils.ScreenshotUtil;
import framework.utils.VisualComparisonUtil;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.awt.image.BufferedImage;

public class VisualService {

    public VisualResult compareFullScreen(

            RemoteWebDriver driver,
            BaselineType baselineType,
            String... baselineNames) throws Exception {

        String platform =
                String.valueOf(driver.getCapabilities().getPlatformName())
                        .toLowerCase();

        // =====================================
        // RESOLVE BASELINE
        // =====================================

        String baselinePath =
                VisualBaselineResolver.resolve(
                        baselineType,
                        baselineNames);

        VisualBaselineResolver.validateBaselineExists(
                baselinePath);

        String baselineName =
                VisualBaselineResolver.resolveBaselineName(
                        baselineNames);

        // =====================================
        // GENERATED ARTIFACT PATHS
        // =====================================

        String actualPath =
                VisualConfig.ACTUAL_DIR
                        + "/"
                        + platform
                        + "/"
                        + baselineName
                        + "_actual.png";

        String croppedActualPath =
                VisualConfig.CROPPED_DIR
                        + "/"
                        + platform
                        + "/"
                        + baselineName
                        + "_actual_cropped.png";

        String croppedBaselinePath =
                VisualConfig.CROPPED_DIR
                        + "/"
                        + platform
                        + "/"
                        + baselineName
                        + "_baseline_cropped.png";

        String normalizedBaselinePath =
                VisualConfig.NORMALIZED_DIR
                        + "/"
                        + platform
                        + "/"
                        + baselineName
                        + "_baseline_normalized.png";

        String diffPath =
                VisualConfig.DIFF_DIR
                        + "/"
                        + platform
                        + "/"
                        + baselineName
                        + "_diff.png";

        // =====================================
        // CAPTURE ACTUAL
        // =====================================

        ScreenshotUtil.capture(

                (TakesScreenshot) driver,
                actualPath);

        // =====================================
        // CROP ACTUAL
        // =====================================

        ImageCropUtil.cropActual(

                actualPath,
                croppedActualPath,
                platform);

        // =====================================
        // CROP BASELINE
        // =====================================

        ImageCropUtil.cropBaseline(

                baselinePath,
                croppedBaselinePath,
                platform,
                baselineType);

        // =====================================
        // NORMALIZE FIGMA ONLY
        // =====================================

        String comparisonBaselinePath;

        if (baselineType == BaselineType.FIGMA) {

            BufferedImage croppedActual =
                    ImageResizeUtil.read(
                            croppedActualPath);

            ImageResizeUtil.resizeToExact(

                    croppedBaselinePath,
                    normalizedBaselinePath,
                    croppedActual.getWidth(),
                    croppedActual.getHeight());

            comparisonBaselinePath =
                    normalizedBaselinePath;

        } else {

            comparisonBaselinePath =
                    croppedBaselinePath;
        }

        // =====================================
        // COMPARE
        // =====================================

        double mismatchPercentage =
                VisualComparisonUtil.compare(

                        comparisonBaselinePath,
                        croppedActualPath,
                        diffPath);

        // =====================================
        // RETURN RESULT
        // =====================================

        return new VisualResult(

                baselinePath,
                actualPath,
                croppedActualPath,
                comparisonBaselinePath,
                diffPath,
                mismatchPercentage);
    }
}