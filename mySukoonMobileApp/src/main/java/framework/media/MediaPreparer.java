package framework.media;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MediaPreparer {

    private static final Logger logger =
            LoggerFactory.getLogger(MediaPreparer.class);

    private MediaPreparer() {
        // Utility class
    }

    // ==========================================================
    // Upload one or more media files to BrowserStack
    // ==========================================================

    public static void upload(String... relativeFilePaths) {

        if (relativeFilePaths == null || relativeFilePaths.length == 0) {

            logger.info("No media supplied for upload");

            MediaContext.clear();
            return;
        }

        logger.info("Preparing {} media file(s)",
                relativeFilePaths.length);

        MediaUploadResult result =
                BrowserStackMediaUploader.upload(relativeFilePaths);

        MediaContext.setUploadedMedia(
                result.getMediaUrls());

        MediaContext.setDisplayNames(
                result.getDisplayNames());

        logger.info("{} media file(s) prepared successfully",
                result.getMediaUrls().size());
    }
}