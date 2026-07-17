package framework.browserstack;

import com.browserstack.local.Local;
import framework.config.ConfigManager;
import framework.utils.LoggerUtils;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class BrowserStackLocalManager {

    private static final Logger logger = LoggerUtils.getLogger(BrowserStackLocalManager.class);

    private static Local browserStackLocal;

    // ============================================
    // START LOCAL
    // ============================================

    public static void startLocal() {

        try {

            if (!ConfigManager.isBrowserStackLocal()) {

                logger.info("BrowserStack Local not enabled. Skipping local tunnel startup.");

                return;
            }

            if (browserStackLocal != null && browserStackLocal.isRunning()) {

                logger.info("BrowserStack Local already running.");

                return;
            }

            logger.info("Starting BrowserStack Local tunnel...");

            browserStackLocal = new Local();

            ensureLocalBinaryIsExecutable();

            Map<String, String> options = new HashMap<>();

            options.put("key", ConfigManager.getBrowserStackKey());

            //options.put("forceLocal", "true");

            options.put("verbose", "true");

            // Optional
            // Helps stability in enterprise/VPN networks

            options.put("forcelocal", "true");

            String localIdentifier = System.getProperty("browserstack.localIdentifier");
            logger.info("BrowserStack Local Identifier : {}", localIdentifier);
            if (localIdentifier != null && !localIdentifier.isEmpty()) {
                options.put("localIdentifier", localIdentifier);
            }
            logger.info("BrowserStack Local options : {}", options);
            browserStackLocal.start(options);
            logger.info("BrowserStack Local tunnel started.");

            // ============================================
            // WAIT UNTIL LOCAL IS FULLY RUNNING
            // ============================================

            int retry = 0;

            while (!browserStackLocal.isRunning() && retry < 30) {

                logger.info("Waiting for BrowserStack Local to become ready... Attempt : {}", retry + 1);

                Thread.sleep(1000);

                retry++;
            }

            if (!browserStackLocal.isRunning()) {

                throw new RuntimeException("BrowserStack Local failed to start within timeout.");
            }

            // ============================================
            // EXTRA STABILIZATION WAIT
            // VERY IMPORTANT FOR VPN / INTERNAL APPS
            // ============================================

            logger.info("BrowserStack Local is running. Waiting for tunnel stabilization...");

            Thread.sleep(5000);

            logger.info("BrowserStack Local started successfully.");

        } catch (Exception e) {

            logger.error("Failed to start BrowserStack Local", e);

            throw new RuntimeException("Failed to start BrowserStack Local", e);
        }
    }

    private static void ensureLocalBinaryIsExecutable() {
        File binary = new File(System.getProperty("user.home"), ".browserstack/BrowserStackLocal");

        if (!binary.exists()) {
            logger.info("BrowserStack Local binary not found at {}. The SDK will try its own default resolution.", binary.getAbsolutePath());
            return;
        }

        if (binary.canExecute()) {
            return;
        }

        logger.info("BrowserStack Local binary is not executable. Attempting to enable execute permission at {}.", binary.getAbsolutePath());

        boolean updated = binary.setExecutable(true, false);

        if (!updated && !binary.canExecute()) {
            throw new RuntimeException(
                    "BrowserStack Local binary is not executable: " + binary.getAbsolutePath()
                            + ". Please run chmod +x on the file or reinstall BrowserStack Local.");
        }

        logger.info("BrowserStack Local binary is now executable.");
    }

    // ============================================
    // STOP LOCAL
    // ============================================

    public static void stopLocal() {

        try {

            if (browserStackLocal != null && browserStackLocal.isRunning()) {

                logger.info("Stopping BrowserStack Local tunnel...");

                browserStackLocal.stop();

                logger.info("BrowserStack Local stopped successfully.");
            }

        } catch (Exception e) {

            logger.error("Failed to stop BrowserStack Local", e);
        }
    }
}
