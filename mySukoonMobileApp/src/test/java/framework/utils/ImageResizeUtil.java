package framework.utils;
 
import javax.imageio.ImageIO;
 
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
 
import java.io.File;
 
public class ImageResizeUtil {
 
    public static BufferedImage read(
            String path
    ) throws Exception {
 
        return ImageIO.read(
                new File(path)
        );
    }
 
    public static String resizeToExact(
            String sourcePath,
            String targetPath,
            int targetWidth,
            int targetHeight
    ) throws Exception {
 
        FileUtil.ensureParentDirectory(targetPath);
 
        BufferedImage source =
                ImageIO.read(
                        new File(sourcePath)
                );
 
        int sourceWidth =
                source.getWidth();
 
        int sourceHeight =
                source.getHeight();
 
        double widthRatio =
                (double) targetWidth / sourceWidth;
 
        double heightRatio =
                (double) targetHeight / sourceHeight;
 
        // COVER FIT
        double scale =
                Math.max(widthRatio, heightRatio);
 
        int scaledWidth =
                (int) (sourceWidth * scale);
 
        int scaledHeight =
                (int) (sourceHeight * scale);
 
        BufferedImage resized =
                new BufferedImage(
                        targetWidth,
                        targetHeight,
                        BufferedImage.TYPE_INT_ARGB
                );
 
        Graphics2D graphics =
                resized.createGraphics();
 
        graphics.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BICUBIC
        );
 
        graphics.setRenderingHint(
                RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY
        );
 
        graphics.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );
 
        // CENTER CROP POSITION
        int x =
                (targetWidth - scaledWidth) / 2;
 
        int y =
                (targetHeight - scaledHeight) / 2;
 
        graphics.drawImage(
                source,
                x,
                y,
                scaledWidth,
                scaledHeight,
                null
        );
 
        graphics.dispose();
 
        ImageIO.write(
                resized,
                "png",
                new File(targetPath)
        );
 
        return targetPath;
    }
 
    private ImageResizeUtil() {
    }
}