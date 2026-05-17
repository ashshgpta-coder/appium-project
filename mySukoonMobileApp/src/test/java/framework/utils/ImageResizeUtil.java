package framework.utils;

import javax.imageio.ImageIO;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

import java.io.File;

public class ImageResizeUtil {

    public static BufferedImage read(
            String path) throws Exception {

        return ImageIO.read(
                new File(path));
    }

    // =====================================
    // WIDTH ONLY RESIZE
    // =====================================

    public static String resizeByWidthPreservingAspectRatio(
            String sourcePath,
            String targetPath,
            int targetWidth) throws Exception {

        FileUtil.ensureParentDirectory(targetPath);

        BufferedImage source = ImageIO.read(
                new File(sourcePath));

        int sourceWidth = source.getWidth();

        int sourceHeight = source.getHeight();

        // =====================================
        // NO RESIZE REQUIRED
        // =====================================

        if (sourceWidth == targetWidth) {

            ImageIO.write(
                    source,
                    "png",
                    new File(targetPath));

            return targetPath;
        }

        // =====================================
        // WIDTH SCALE ONLY
        // =====================================

        double scaleFactor =
                (double) targetWidth / sourceWidth;

        int scaledHeight =
                (int) Math.round(
                        sourceHeight * scaleFactor);

        BufferedImage resized =
                new BufferedImage(
                        targetWidth,
                        scaledHeight,
                        BufferedImage.TYPE_INT_ARGB);

        Graphics2D graphics =
                resized.createGraphics();

        graphics.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BICUBIC);

        graphics.setRenderingHint(
                RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY);

        graphics.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        graphics.drawImage(
                source,
                0,
                0,
                targetWidth,
                scaledHeight,
                null);

        graphics.dispose();

        ImageIO.write(
                resized,
                "png",
                new File(targetPath));

        return targetPath;
    }

    // =====================================
    // EXACT DIMENSION NORMALIZATION
    // =====================================

    public static String resizeToExact(
            String sourcePath,
            String targetPath,
            int targetWidth,
            int targetHeight) throws Exception {

        FileUtil.ensureParentDirectory(targetPath);

        BufferedImage source = ImageIO.read(
                new File(sourcePath));

        BufferedImage resized =
                new BufferedImage(
                        targetWidth,
                        targetHeight,
                        BufferedImage.TYPE_INT_ARGB);

        Graphics2D graphics =
                resized.createGraphics();

        graphics.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BICUBIC);

        graphics.setRenderingHint(
                RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY);

        graphics.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        graphics.drawImage(
                source,
                0,
                0,
                targetWidth,
                targetHeight,
                null);

        graphics.dispose();

        ImageIO.write(
                resized,
                "png",
                new File(targetPath));

        return targetPath;
    }

    private ImageResizeUtil() {
    }
}
