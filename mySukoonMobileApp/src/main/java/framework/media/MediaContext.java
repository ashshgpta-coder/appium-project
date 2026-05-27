package framework.media;
 
public class MediaContext {
 
    private static final ThreadLocal<String>
            uploadedMedia =
            new ThreadLocal<>();
 
    private static final ThreadLocal<String>
            displayFileName =
            new ThreadLocal<>();
 
    private static final ThreadLocal<UploadType>
            uploadType =
            new ThreadLocal<>();
 
    private MediaContext() {
        // Utility class
    }
 
    // ==========================================
    // Uploaded Media
    // ==========================================
 
    public static void setUploadedMedia(
            String mediaUrl) {
 
        uploadedMedia.set(mediaUrl);
    }
 
    public static String getUploadedMedia() {
 
        return uploadedMedia.get();
    }
 
    // ==========================================
    // Display File Name
    // ==========================================
 
    public static void setDisplayFileName(
            String fileName) {
 
        displayFileName.set(fileName);
    }
 
    public static String getDisplayFileName() {
 
        return displayFileName.get();
    }
 
    // ==========================================
    // Upload Type
    // ==========================================
 
    public static void setUploadType(
            UploadType type) {
 
        uploadType.set(type);
    }
 
    public static UploadType getUploadType() {
 
        return uploadType.get();
    }
 
    // ==========================================
    // Cleanup
    // ==========================================
 
    public static void clear() {
 
        uploadedMedia.remove();
        displayFileName.remove();
        uploadType.remove();
    }
}