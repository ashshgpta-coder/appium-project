package framework.driver;
import framework.media.MediaContext;
import framework.config.ConfigManager;
import framework.resolver.DeviceConfigResolver;
import framework.resolver.ResolvedConfig;
import framework.utils.LoggerUtils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import org.apache.logging.log4j.Logger;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {

        // ============================================
        // LOGGER
        // ============================================

        private static final Logger logger = LoggerUtils.getLogger(DriverFactory.class);

        // ============================================
        // ONE BUILD PER RUN
        // ============================================

        private static final String BUILD_NAME = "build-"
                        + ConfigManager.getEnv()
                        + "-"
                        + System.currentTimeMillis();

        // ============================================
        // CREATE DRIVER
        // ============================================

        public static AppiumDriver createDriver(String testName) {

                ResolvedConfig config = DeviceConfigResolver.resolve();

                validateConfig(config);

                String execution = ConfigManager.getExecution();

                boolean debug = Boolean.parseBoolean(
                                System.getProperty(
                                                "debug",
                                                "true"));

                boolean video = Boolean.parseBoolean(
                                System.getProperty(
                                                "video",
                                                "true"));

                boolean networkLogs = Boolean.parseBoolean(
                                System.getProperty(
                                                "networkLogs",
                                                "true"));

                try {

                        logger.info(
                                        "Execution type: {}",
                                        execution);

                        logger.info(
                                        "Platform: {}",
                                        config.getPlatformName());

                        logger.info(
                                        "Device: {}",
                                        config.getDeviceName());

                        // ============================================
                        // ANDROID
                        // ============================================

                        if (config.getPlatformName()
                                        .equalsIgnoreCase("Android")) {

                                logger.info(
                                                "Creating Android driver");

                                UiAutomator2Options options = new UiAutomator2Options();

                                // --------------------------------------------
                                // CORE CAPS
                                // --------------------------------------------

                                options.setPlatformName(
                                                "Android");

                                options.setDeviceName(
                                                config.getDeviceName());

                                options.setPlatformVersion(
                                                config.getPlatformVersion());

                                options.setAutomationName(
                                                "UiAutomator2");

                                // IMPORTANT
                                // App should ONLY be set for BrowserStack uploaded app
                                // OR local execution using apk path

                                options.setApp(
                                                config.getApp());

                                // --------------------------------------------
                                // COMMON CAPS
                                // --------------------------------------------

                                options.setCapability(
                                                "noReset",
                                                false);

                                options.setCapability(
                                                "fullReset",
                                                false);

                                options.setCapability(
                                                "autoGrantPermissions",
                                                true);

                                options.setNewCommandTimeout(
                                                Duration.ofSeconds(300));

                                // --------------------------------------------
                                // WEBVIEW SUPPORT
                                // --------------------------------------------

                                options.setCapability(
                                                "fullContextList",
                                                true);

                                options.setCapability(
                                                "nativeWebScreenshot",
                                                true);

                                // ============================================
                                // LOCAL EXECUTION ONLY
                                // ============================================

                                if ("local".equalsIgnoreCase(
                                                execution)) {

                                        String udid = ConfigManager.getUdid();

                                        if (udid != null
                                                        && !udid.isEmpty()) {

                                                options.setCapability(
                                                                "udid",
                                                                udid);
                                        }

                                        // Apply additional local caps

                                        if (config.getDeviceConfig() != null) {

                                                applyDeviceCapabilities(
                                                                options,
                                                                config.getDeviceConfig());
                                        }

                                        logger.info(
                                                        "Connecting to local Android Appium server");

                                        AndroidDriver driver = new AndroidDriver(

                                                        new URL(
                                                                        "http://127.0.0.1:4723"),

                                                        options);

                                        logger.info(
                                                        "Local Android driver created successfully");

                                        return driver;
                                }
                                // ============================================
                                // BROWSERSTACK EXECUTION
                                // ============================================

                                logger.info(
                                                "Connecting to BrowserStack Android session");

                                logger.info(
                                                "Build Name : {}",
                                                BUILD_NAME);

                                logger.info(
                                                "Session Name : {}",
                                                testName);

                                // --------------------------------------------
                                // BROWSERSTACK OPTIONS
                                // --------------------------------------------

                                Map<String, Object> bstackOptions = new HashMap<>();

                                bstackOptions.put(
                                                "projectName",
                                                config.getProjectName());

                                bstackOptions.put(
                                                "buildName",
                                                BUILD_NAME);

                                bstackOptions.put(
                                                "sessionName",
                                                testName);

                                bstackOptions.put(
                                                "debug",
                                                debug);

                                bstackOptions.put(
                                                "video",
                                                video);

                                bstackOptions.put(
                                                "networkLogs",
                                                networkLogs);

                                // ============================================
                                // BROWSERSTACK LOCAL
                                // ============================================

                                if (ConfigManager.isBrowserStackLocal()) {

                                        bstackOptions.put(
                                                        "local",
                                                        true);

                                        String localIdentifier = System.getProperty(
                                                        "browserstack.localIdentifier");

                                        if (localIdentifier != null
                                                        && !localIdentifier.isEmpty()) {

                                                bstackOptions.put(
                                                                "localIdentifier",
                                                                localIdentifier);
                                        }

                                        logger.info(
                                                        "BrowserStack Local enabled");
                                }

                                // ============================================
                                // RESIGN APP
                                // ============================================

                                /*bstackOptions.put(
                                                "resignApp",
                                                true);

                                logger.info("BrowserStack resignApp enabled");*/


                                // --------------------------------------------
                                // ATTACH BSTACK OPTIONS
                                // --------------------------------------------

                                options.setCapability(
                                                "bstack:options",
                                                bstackOptions);

                                // IMPORTANT
                                // DO NOT SET:
                                // browserstack.local
                                // browserstack.resignApp
                                // udid
                                // bundleId
                                // bundleID
                                // for BrowserStack Android cloud sessions

                                String user = ConfigManager.getBrowserStackUser();

                                String key = ConfigManager.getBrowserStackKey();

                                String uploadedMedia = MediaContext.getUploadedMedia();

                                if (uploadedMedia != null) {

                                        logger.info(
                                                        "Injecting uploaded media into BrowserStack session");

                                        logger.info(
                                                        "Uploaded media : {}",
                                                        uploadedMedia);

                                        options.setCapability(
                                                        "browserstack.uploadMedia",
                                                        java.util.Arrays.asList(
                                                                        uploadedMedia));

                                        options.setCapability("browserstack.mediaInjection", "true");
                                }

                                AndroidDriver driver = new AndroidDriver(

                                                new URL(
                                                                "https://"
                                                                                + user
                                                                                + ":"
                                                                                + key
                                                                                + "@hub.browserstack.com/wd/hub"),

                                                options);

                                logger.info(
                                                "BrowserStack Android driver created successfully");

                                return driver;
                        }

                        // ============================================
                        // IOS
                        // ============================================

                        else {

                                logger.info(
                                                "Creating iOS driver");

                                XCUITestOptions options = new XCUITestOptions();

                                // --------------------------------------------
                                // CORE CAPS
                                // --------------------------------------------

                                options.setPlatformName(
                                                "iOS");

                                options.setDeviceName(
                                                config.getDeviceName());

                                options.setPlatformVersion(
                                                config.getPlatformVersion());

                                options.setAutomationName(
                                                "XCUITest");

                                // --------------------------------------------
                                // WEBVIEW SUPPORT
                                // --------------------------------------------

                                options.setCapability(
                                                "includeSafariInWebviews",
                                                true);

                                options.setCapability(
                                                "fullContextList",
                                                true);

                                options.setCapability(
                                                "webkitResponseTimeout",
                                                20000);

                                options.setCapability(
                                                "nativeWebTap",
                                                true);

                                // ============================================
                                // LOCAL IOS
                                // ============================================

                                if ("local".equalsIgnoreCase(
                                                execution)) {

                                        logger.info(
                                                        "Using installed iOS app via bundleId");

                                        options.setBundleId(
                                                        "ae.tameen.myoic.stg");

                                        options.setUdid(
                                                        ConfigManager.getUdid());

                                        options.setCapability(
                                                        "xcodeSigningId",
                                                        "iPhone Developer");

                                        options.setCapability(
                                                        "autoAcceptAlerts",
                                                        true);

                                        options.setCapability(
                                                        "noReset",
                                                        false);

                                        options.setCapability(
                                                        "fullReset",
                                                        false);

                                        options.setNewCommandTimeout(
                                                        Duration.ofSeconds(300));

                                        if (config.getDeviceConfig() != null) {

                                                applyDeviceCapabilities(
                                                                options,
                                                                config.getDeviceConfig());
                                        }

                                        logger.info(
                                                        "Connecting to local iOS Appium server");

                                        IOSDriver driver = new IOSDriver(

                                                        new URL(
                                                                        "http://127.0.0.1:4723"),

                                                        options);

                                        logger.info(
                                                        "Local iOS driver created successfully");

                                        return driver;
                                }

                                // ============================================
                                // BROWSERSTACK IOS
                                // ============================================

                                options.setApp(
                                                config.getApp());

                                options.setCapability(
                                                "noReset",
                                                false);

                                options.setCapability(
                                                "fullReset",
                                                false);

                                options.setNewCommandTimeout(
                                                Duration.ofSeconds(300));

                                logger.info(
                                                "Connecting to BrowserStack iOS session");

                                logger.info(
                                                "Build Name : {}",
                                                BUILD_NAME);

                                logger.info(
                                                "Session Name : {}",
                                                testName);

                                Map<String, Object> bstackOptions = new HashMap<>();

                                bstackOptions.put(
                                                "projectName",
                                                config.getProjectName());

                                bstackOptions.put(
                                                "buildName",
                                                BUILD_NAME);

                                bstackOptions.put(
                                                "sessionName",
                                                testName);

                                bstackOptions.put(
                                                "debug",
                                                debug);

                                bstackOptions.put(
                                                "video",
                                                video);

                                bstackOptions.put(
                                                "networkLogs",
                                                networkLogs);

                                if (ConfigManager.isBrowserStackLocal()) {

                                        bstackOptions.put(
                                                        "local",
                                                        true);

                                        String localIdentifier = System.getProperty(
                                                        "browserstack.localIdentifier");

                                        if (localIdentifier != null
                                                        && !localIdentifier.isEmpty()) {

                                                bstackOptions.put(
                                                                "localIdentifier",
                                                                localIdentifier);
                                        }

                                        logger.info(
                                                        "BrowserStack Local enabled");
                                }

                                //bstackOptions.put(
                                                //"resignApp",
                                                //false);
                                

                                options.setCapability(
                                                "bstack:options",
                                                bstackOptions);

                                String user = ConfigManager.getBrowserStackUser();

                                String key = ConfigManager.getBrowserStackKey();

                                String uploadedMedia = MediaContext.getUploadedMedia();

                                if (uploadedMedia != null) {

                                        logger.info(
                                                        "Injecting uploaded media into BrowserStack session");

                                        logger.info(
                                                        "Uploaded media : {}",
                                                        uploadedMedia);

                                        options.setCapability(
                                                        "browserstack.uploadMedia",
                                                        java.util.Arrays.asList(
                                                                        uploadedMedia));

                                        options.setCapability("browserstack.mediaInjection", "true");
                                }

                                IOSDriver driver = new IOSDriver(

                                                new URL(
                                                                "https://"
                                                                                + user
                                                                                + ":"
                                                                                + key
                                                                                + "@hub.browserstack.com/wd/hub"),

                                                options);

                                logger.info(
                                                "BrowserStack iOS driver created successfully");

                                return driver;
                        }

                } catch (Exception e) {

                        logger.error(
                                        "Driver creation failed",
                                        e);

                        throw new RuntimeException(
                                        "Driver creation failed",
                                        e);
                }
        }

        // ============================================
        // VALIDATE CONFIG
        // ============================================

        private static void validateConfig(
                        ResolvedConfig config) {

                if (config.getPlatformName() == null
                                || config.getPlatformName().isEmpty()) {

                        throw new RuntimeException(
                                        "platformName missing");
                }

                if (config.getDeviceName() == null
                                || config.getDeviceName().isEmpty()) {

                        throw new RuntimeException(
                                        "deviceName missing");
                }

                if (config.getApp() == null
                                || config.getApp().isEmpty()) {

                        throw new RuntimeException(
                                        "app missing");
                }

                String execution = ConfigManager.getExecution();

                if ("browserstack".equalsIgnoreCase(
                                execution)) {

                        String user = ConfigManager.getBrowserStackUser();

                        String key = ConfigManager.getBrowserStackKey();

                        if (user == null
                                        || user.isEmpty()) {

                                throw new RuntimeException(
                                                "BrowserStack username missing");
                        }

                        if (key == null
                                        || key.isEmpty()) {

                                throw new RuntimeException(
                                                "BrowserStack accessKey missing");
                        }
                }

                if (!config.getApp()
                                .startsWith("bs://")) {

                        File file = new File(config.getApp());

                        if (!file.exists()) {

                                throw new RuntimeException(
                                                "App file not found: "
                                                                + config.getApp());
                        }
                }
        }

        // ============================================
        // APPLY DEVICE CAPS
        // ============================================

        private static void applyDeviceCapabilities(

                        Object options,

                        Map<String, Object> deviceConfig) {

                logger.info(
                                "Applying additional device capabilities from configuration");

                for (Map.Entry<String, Object> entry : deviceConfig.entrySet()) {

                        String key = entry.getKey();

                        Object value = entry.getValue();

                        if (key.equals("deviceName")
                                        || key.equals("platformName")
                                        || key.equals("platformVersion")
                                        || key.equals("automationName")) {

                                continue;
                        }

                        if ("browserstack".equalsIgnoreCase(
                                        ConfigManager.getExecution())) {

                                if (key.equals("udid")
                                                || key.equals("bundleId")
                                                || key.equals("bundleID")
                                                || key.equals("appPackage")
                                                || key.equals("appActivity")
                                                || key.equals("skipServerInstallation")
                                                || key.equals("systemPort")
                                                || key.equals("chromedriverPorts")) {

                                        logger.info(
                                                        "Skipping local-only capability for BrowserStack: {}",
                                                        key);

                                        continue;
                                }
                        }

                        try {

                                if (options instanceof UiAutomator2Options) {

                                        UiAutomator2Options androidOptions = (UiAutomator2Options) options;

                                        androidOptions.setCapability(
                                                        key,
                                                        value);

                                } else if (options instanceof XCUITestOptions) {

                                        XCUITestOptions iosOptions = (XCUITestOptions) options;

                                        iosOptions.setCapability(
                                                        key,
                                                        value);
                                }

                                logger.info(
                                                "Applied capability: {} = {}",
                                                key,
                                                value);

                        } catch (Exception e) {

                                logger.warn(
                                                "Failed to apply capability: {} = {}",
                                                key,
                                                value,
                                                e);
                        }
                }
        }
}
