package framework.media;
 
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
public class MediaPreparer {
 
    private static final Logger logger =
            LoggerFactory.getLogger(
                    MediaPreparer.class);
 
    private MediaPreparer() {
        // Utility class
    }
 
    // ==========================================
    // Prepare File
    // ==========================================
 
    public static void prepareFile(
            String relativeFilePath) {
 
        logger.info(
                "Preparing FILE upload : {}",
                relativeFilePath);
 
        String uploadedMedia =
                BrowserStackMediaUploader
                        .uploadMedia(
                                relativeFilePath);
 
        MediaContext.setUploadedMedia(
                uploadedMedia);
 
        MediaContext.setDisplayFileName(
                extractFileName(
                        relativeFilePath));
 
        MediaContext.setUploadType(
                UploadType.FILE);
 
        logger.info(
                "FILE upload prepared successfully");
    }
 
    // ==========================================
    // Prepare Image
    // ==========================================
 
    public static void prepareImage(
            String relativeFilePath) {
 
        logger.info(
                "Preparing IMAGE upload : {}",
                relativeFilePath);
 
        String uploadedMedia =
                BrowserStackMediaUploader
                        .uploadMedia(
                                relativeFilePath);
 
        MediaContext.setUploadedMedia(
                uploadedMedia);
 
        MediaContext.setDisplayFileName(
                extractFileName(
                        relativeFilePath));
 
        MediaContext.setUploadType(
                UploadType.IMAGE);
 
        logger.info(
                "IMAGE upload prepared successfully");
    }
 
    // ==========================================
    // Extract File Name
    // ==========================================
 
    private static String extractFileName(
            String relativeFilePath) {
 
        return relativeFilePath.substring(
                relativeFilePath.lastIndexOf("/")
                        + 1);
    }
}