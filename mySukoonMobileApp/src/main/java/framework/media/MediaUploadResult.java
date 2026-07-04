package framework.media;

import java.util.Collections;
import java.util.List;

public final class MediaUploadResult {

    private final List<String> mediaUrls;
    private final List<String> displayNames;

    public MediaUploadResult(
            List<String> mediaUrls,
            List<String> displayNames) {

        this.mediaUrls = List.copyOf(mediaUrls);
        this.displayNames = List.copyOf(displayNames);
    }

    public List<String> getMediaUrls() {
        return Collections.unmodifiableList(mediaUrls);
    }

    public List<String> getDisplayNames() {
        return Collections.unmodifiableList(displayNames);
    }
}