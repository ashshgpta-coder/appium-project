package framework.utils;

import framework.config.VisualConfig;
import framework.model.BaselineType;

import javax.imageio.ImageIO;

import java.awt.image.BufferedImage;

import java.io.File;

public class ImageCropUtil {

        // =====================================
        // ACTUAL CROP
        // =====================================

        public static String cropActual(
                        String sourcePath,
                        String targetPath,
                        String platform) throws Exception {

                return crop(
                                sourcePath,
                                targetPath,
                                platform,
                                true,
                                BaselineType.FIGMA);
        }

        // =====================================
        // BASELINE CROP
        // =====================================

        public static String cropBaseline(
                        String sourcePath,
                        String targetPath,
                        String platform,
                        BaselineType baselineType) throws Exception {

                return crop(
                                sourcePath,
                                targetPath,
                                platform,
                                false,
                                baselineType);
        }

        // =====================================
        // INTERNAL CROP ENGINE
        // =====================================

        private static String crop(
                        String sourcePath,
                        String targetPath,
                        String platform,
                        boolean actual,
                        BaselineType baselineType) throws Exception {

                FileUtil.ensureParentDirectory(targetPath);

                BufferedImage source = ImageIO.read(
                                new File(sourcePath));

                int width = source.getWidth();

                int height = source.getHeight();

                int topCrop;

                int bottomCrop;

                // =====================================
                // ACTUAL CROP
                // =====================================

                if (actual) {

                        if (platform.equalsIgnoreCase("ios")) {

                                topCrop = VisualConfig.ACTUAL_TOP_CROP_IOS;

                                bottomCrop = VisualConfig.ACTUAL_BOTTOM_CROP_IOS;

                        } else {

                                topCrop = VisualConfig.ACTUAL_TOP_CROP_ANDROID;

                                bottomCrop = VisualConfig.ACTUAL_BOTTOM_CROP_ANDROID;
                        }
                }

                // =====================================
                // REAL BASELINE USES ACTUAL CROPS
                // =====================================

                else if (baselineType == BaselineType.REAL) {

                        if (platform.equalsIgnoreCase("ios")) {

                                topCrop = VisualConfig.ACTUAL_TOP_CROP_IOS;

                                bottomCrop = VisualConfig.ACTUAL_BOTTOM_CROP_IOS;

                        } else {

                                topCrop = VisualConfig.ACTUAL_TOP_CROP_ANDROID;

                                bottomCrop = VisualConfig.ACTUAL_BOTTOM_CROP_ANDROID;
                        }
                }

                // =====================================
                // FIGMA BASELINE CROP
                // =====================================

                else {

                        if (platform.equalsIgnoreCase("ios")) {

                                topCrop = VisualConfig.BASELINE_TOP_CROP_IOS;

                                bottomCrop = VisualConfig.BASELINE_BOTTOM_CROP_IOS;

                        } else {

                                topCrop = VisualConfig.BASELINE_TOP_CROP_ANDROID;

                                bottomCrop = VisualConfig.BASELINE_BOTTOM_CROP_ANDROID;
                        }
                }

                int croppedHeight = height - topCrop - bottomCrop;

                BufferedImage cropped = source.getSubimage(
                                0,
                                topCrop,
                                width,
                                croppedHeight);

                ImageIO.write(
                                cropped,
                                "png",
                                new File(targetPath));

                return targetPath;
        }

        
        private ImageCropUtil() {
        }
}
