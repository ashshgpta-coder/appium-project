package framework.utils;
 
public final class DebugUtil {
 
    private static final boolean DEBUG =
            Boolean.parseBoolean(System.getProperty("debug", "false"));
 
    private static final int DEBUG_SECONDS =
            Integer.parseInt(System.getProperty("debugSeconds", "90"));
 
    private DebugUtil() {
    }
 
    public static void pause() {
 
        if (!DEBUG) {
            return;
        }
 
        System.out.println(
                "=====================================");
        System.out.println(
                "DEBUG PAUSE : "
                        + DEBUG_SECONDS
                        + " seconds");
        System.out.println(
                "=====================================");
 
        try {
 
            Thread.sleep(DEBUG_SECONDS * 1000L);
 
        } catch (InterruptedException e) {
 
            Thread.currentThread().interrupt();
        }
    }
}