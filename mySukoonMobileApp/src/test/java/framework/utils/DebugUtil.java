package framework.utils;
 
public final class DebugUtil {
 
    private static final int DEBUG_SECONDS =
            Integer.parseInt(System.getProperty("debugSeconds", "90"));
 
    private DebugUtil() {
    }
 
    public static void pause() {
        pause(DEBUG_SECONDS);
    }

    public static void pause(int seconds) {
        if (seconds <= 0) {
            return;
        }

        System.out.println("=====================================");
        System.out.println("DEBUG PAUSE : " + seconds + " seconds");
        System.out.println("=====================================");

        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
