package framework.browserstack;
import com.browserstack.local.Local;
import framework.config.ConfigManager;
import framework.utils.LoggerUtils;
import org.apache.logging.log4j.Logger;
import java.util.HashMap;
import java.util.Map;
public class BrowserStackLocalManager {
 
    private static final Logger logger =
            LoggerUtils.getLogger(
                    BrowserStackLocalManager.class);
 
    private static Local browserStackLocal;
 
    // ============================================
    // START LOCAL
    // ============================================
 
    public static void startLocal() {
 
        try {
 
            if (!ConfigManager.isBrowserStackLocal()) {
 
                logger.info(
                        "BrowserStack Local not enabled. Skipping local tunnel startup.");
 
                return;
            }
 
            if (browserStackLocal != null
                    && browserStackLocal.isRunning()) {
 
                logger.info(
                        "BrowserStack Local already running.");
 
                return;
            }
 
            logger.info(
                    "Starting BrowserStack Local tunnel...");
 
            browserStackLocal = new Local();
 
            Map<String, String> options =
                    new HashMap<>();
 
            options.put(
                    "key",
                    ConfigManager.getBrowserStackKey());
 
            options.put(
                    "forceLocal",
                    "true");
 
            options.put(
                    "verbose",
                    "true");
 
            // Optional
            // Helps stability in enterprise/VPN networks
 
            options.put(
                    "forcelocal",
                    "true");

            String localIdentifier = System.getProperty("browserstack.localIdentifier");
            if (localIdentifier != null
                            && !localIdentifier.isEmpty()) {
                    options.put(
                                    "localIdentifier",
                                    localIdentifier);
            }
            browserStackLocal.start(options);
 
            // ============================================
            // WAIT UNTIL LOCAL IS FULLY RUNNING
            // ============================================
 
            int retry = 0;
 
            while (!browserStackLocal.isRunning()
                    && retry < 30) {
 
                logger.info(
                        "Waiting for BrowserStack Local to become ready... Attempt : {}",
                        retry + 1);
 
                Thread.sleep(1000);
 
                retry++;
            }
 
            if (!browserStackLocal.isRunning()) {
 
                throw new RuntimeException(
                        "BrowserStack Local failed to start within timeout.");
            }
 
            // ============================================
            // EXTRA STABILIZATION WAIT
            // VERY IMPORTANT FOR VPN / INTERNAL APPS
            // ============================================
 
            logger.info(
                    "BrowserStack Local is running. Waiting for tunnel stabilization...");
 
            Thread.sleep(5000);
 
            logger.info(
                    "BrowserStack Local started successfully.");
 
        } catch (Exception e) {
 
            logger.error(
                    "Failed to start BrowserStack Local",
                    e);
 
            throw new RuntimeException(
                    "Failed to start BrowserStack Local",
                    e);
        }
    }
 
    // ============================================
    // STOP LOCAL
    // ============================================
 
    public static void stopLocal() {
 
        try {
 
            if (browserStackLocal != null
                    && browserStackLocal.isRunning()) {
 
                logger.info(
                        "Stopping BrowserStack Local tunnel...");
 
                browserStackLocal.stop();
 
                logger.info(
                        "BrowserStack Local stopped successfully.");
            }
 
        } catch (Exception e) {
 
            logger.error(
                    "Failed to stop BrowserStack Local",
                    e);
        }
    }
}