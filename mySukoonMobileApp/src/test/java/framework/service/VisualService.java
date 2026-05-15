package framework.service;

import framework.config.VisualConfig;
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
                        String... baselineNames) throws Exception {

                String platform = String.valueOf(

                                driver.getCapabilities()
                                                .getPlatformName())

                                .toLowerCase();

                String baselinePath = VisualBaselineResolver.resolve(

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
                                + "_baseline_resized.png";

                String diffPath = VisualConfig.DIFF_DIR
                                + "/"
                                + platform
                                + "/"
                                + baselineName
                                + "_diff.png";

                // =====================================
                // Capture Actual Screenshot
                // =====================================

                ScreenshotUtil.capture(

                                (TakesScreenshot) driver,
                                actualPath);

                // =====================================
                // Crop Actual Screenshot
                // =====================================

                ImageCropUtil.cropMobileViewport(

                                actualPath,
                                croppedActualPath,
                                platform);

                // =====================================
                // Crop Baseline Screenshot
                // =====================================

                ImageCropUtil.cropMobileViewport(

                                baselinePath,
                                croppedBaselinePath,
                                platform);

                // =====================================
                // Read Cropped Actual Dimensions
                // =====================================

                BufferedImage actualImage = ImageResizeUtil.read(

                                croppedActualPath);

                int width = actualImage.getWidth();

                int height = actualImage.getHeight();

                // =====================================
                // Resize Cropped Baseline
                // =====================================

                ImageResizeUtil.resizeToExact(

                                croppedBaselinePath,
                                normalizedBaselinePath,
                                width,
                                height);

                // =====================================
                // Compare Images
                // =====================================

                double mismatchPercentage = VisualComparisonUtil.compare(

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
