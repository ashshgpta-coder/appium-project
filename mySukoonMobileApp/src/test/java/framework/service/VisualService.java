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

        String platform = String.valueOf(
                driver.getCapabilities()
                        .getPlatformName())
                .toLowerCase();

        String baselinePath = VisualBaselineResolver.resolve(
                baselineType,
                baselineNames);

        VisualBaselineResolver.validateBaselineExists(
                baselinePath);

        String baselineName = VisualBaselineResolver.resolveBaselineName(
                baselineNames);

        String actualPath = VisualConfig.ACTUAL_DIR
                + "/"
                + platform
                + "/"
                + baselineName
                + "_actual.png";

        String croppedActualPath = VisualConfig.CROPPED_DIR
                + "/"
                + platform
                + "/"
                + baselineName
                + "_actual_cropped.png";

        String croppedBaselinePath = VisualConfig.CROPPED_DIR
                + "/"
                + platform
                + "/"
                + baselineName
                + "_baseline_cropped.png";

        String normalizedBaselinePath = VisualConfig.NORMALIZED_DIR
                + "/"
                + platform
                + "/"
                + baselineName
                + "_baseline_normalized.png";

        String diffPath = VisualConfig.DIFF_DIR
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
        // NORMALIZE CROPPED BASELINE
        // =====================================

        if (baselineType == BaselineType.FIGMA) {

            BufferedImage croppedActual =
                    ImageResizeUtil.read(
                            croppedActualPath);

            int targetWidth =
                    croppedActual.getWidth();

            int targetHeight =
                    croppedActual.getHeight();

            ImageResizeUtil.resizeToExact(
                    croppedBaselinePath,
                    normalizedBaselinePath,
                    targetWidth,
                    targetHeight
            );

        } else {

            normalizedBaselinePath =
                    croppedBaselinePath;
        }

        // =====================================
        // COMPARE
        // =====================================

        double mismatchPercentage =
                VisualComparisonUtil.compare(
                        normalizedBaselinePath,
                        croppedActualPath,
                        diffPath);

        return new VisualResult(
                baselinePath,
                actualPath,
                croppedActualPath,
                normalizedBaselinePath,
                diffPath,
                mismatchPercentage);
    }
}
