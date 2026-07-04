package framework.media;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class MediaContext {

    private static final ThreadLocal<List<String>> UPLOADED_MEDIA =
            ThreadLocal.withInitial(ArrayList::new);

    private static final ThreadLocal<List<String>> DISPLAY_NAMES =
            ThreadLocal.withInitial(ArrayList::new);

    private MediaContext() {
    }

    // ============================================================
    // Uploaded BrowserStack media:// URLs
    // ============================================================

    public static void setUploadedMedia(List<String> mediaUrls) {

        UPLOADED_MEDIA.get().clear();

        if (mediaUrls != null) {
            UPLOADED_MEDIA.get().addAll(mediaUrls);
        }
    }

    public static List<String> getUploadedMedia() {

        return Collections.unmodifiableList(
                UPLOADED_MEDIA.get());
    }

    // ============================================================
    // Original file names (for logging/reporting)
    // ============================================================

    public static void setDisplayFileName(String displayName) {

    DISPLAY_NAMES.get().clear();

    if (displayName != null) {
        DISPLAY_NAMES.get().add(displayName);
    }
}

    public static void setDisplayNames(List<String> displayNames) {

        DISPLAY_NAMES.get().clear();

        if (displayNames != null) {
            DISPLAY_NAMES.get().addAll(displayNames);
        }
    }

    public static String getDisplayFileName() {

    List<String> names = DISPLAY_NAMES.get();

    if (names == null || names.isEmpty()) {
        return null;
    }

    return names.get(0);
}

    public static List<String> getDisplayNames() {

        return Collections.unmodifiableList(
                DISPLAY_NAMES.get());
    }

    // ============================================================
    // Clear after every test
    // ============================================================

    public static void clear() {

        UPLOADED_MEDIA.remove();

        DISPLAY_NAMES.remove();
    }
}