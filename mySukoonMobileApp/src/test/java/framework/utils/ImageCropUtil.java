package framework.utils;
 
import framework.config.VisualConfig;
 
import javax.imageio.ImageIO;
 
import java.awt.image.BufferedImage;
 
import java.io.File;
 
public class ImageCropUtil {
 
    public static String cropMobileViewport(
            String sourcePath,
            String targetPath,
            String platform
    ) throws Exception {
 
        FileUtil.ensureParentDirectory(targetPath);
 
        BufferedImage source =
                ImageIO.read(
                        new File(sourcePath)
                );
 
        int width = source.getWidth();
 
        int height = source.getHeight();
 
        int topCrop;
 
        int bottomCrop;
 
        if (platform.equalsIgnoreCase("ios")) {
 
            topCrop =
                    VisualConfig.TOP_CROP_IOS;
 
            bottomCrop =
                    VisualConfig.BOTTOM_CROP_IOS;
 
        } else {
 
            topCrop =
                    VisualConfig.TOP_CROP_ANDROID;
 
            bottomCrop =
                    VisualConfig.BOTTOM_CROP_ANDROID;
        }
 
        int croppedHeight =
                height - topCrop - bottomCrop;
 
        BufferedImage cropped =
                source.getSubimage(
                        0,
                        topCrop,
                        width,
                        croppedHeight
                );
 
        ImageIO.write(
                cropped,
                "png",
                new File(targetPath)
        );
 
        return targetPath;
    }
 
    private ImageCropUtil() {
    }
}