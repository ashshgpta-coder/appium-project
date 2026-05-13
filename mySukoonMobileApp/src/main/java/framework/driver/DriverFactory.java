package framework.driver;

import framework.config.ConfigManager;
import framework.resolver.DeviceConfigResolver;
import framework.resolver.ResolvedConfig;
import framework.utils.LoggerUtils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;

import org.apache.logging.log4j.Logger;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {

    // Logger
    private static final Logger logger =
            LoggerUtils.getLogger(DriverFactory.class);

    // ONE build per run
    private static final String BUILD_NAME =
            "build-" + ConfigManager.getEnv()
                    + "-" + System.currentTimeMillis();

    public static AppiumDriver createDriver(String testName) {

        ResolvedConfig config = DeviceConfigResolver.resolve();

        validateConfig(config);

        String execution = ConfigManager.getExecution();

        boolean debug =
                Boolean.parseBoolean(
                        System.getProperty("debug", "true")
                );

        boolean video =
                Boolean.parseBoolean(
                        System.getProperty("video", "true")
                );

        boolean networkLogs =
                Boolean.parseBoolean(
                        System.getProperty("networkLogs", "true")
                );

        try {

            logger.info(
                    "Execution type: " + execution
            );

            logger.info(
                    "Platform: " + config.getPlatformName()
            );

            logger.info(
                    "Device: " + config.getDeviceName()
            );

            // ================================
            // ANDROID
            // ================================

            if (config.getPlatformName()
                    .equalsIgnoreCase("Android")) {

                logger.info("Creating Android driver");

                UiAutomator2Options options =
                        new UiAutomator2Options();

                // Core caps
                options.setPlatformName("Android");

                options.setDeviceName(
                        config.getDeviceName()
                );

                options.setPlatformVersion(
                        config.getPlatformVersion()
                );

                options.setAutomationName(
                        "UiAutomator2"
                );

                options.setApp(config.getApp());

                // Reset & common
                options.setCapability(
                        "noReset",
                        false
                );

                options.setCapability(
                        "fullReset",
                        false
                );

                options.setNewCommandTimeout(
                        Duration.ofSeconds(300)
                );

                options.setCapability(
                        "autoGrantPermissions",
                        true
                );

                String udid =
                        ConfigManager.getUdid();

                if (udid != null
                        && !udid.isEmpty()) {

                    options.setCapability(
                            "udid",
                            udid
                    );
                }

                // ---------- BrowserStack ----------

                if ("browserstack".equals(execution)) {

                    logger.info(
                            "Connecting to BrowserStack Android session"
                    );

                    Map<String, Object> bstackOptions =
                            new HashMap<>();

                    bstackOptions.put(
                            "projectName",
                            config.getProjectName()
                    );

                    bstackOptions.put(
                            "buildName",
                            BUILD_NAME
                    );

                    bstackOptions.put(
                            "sessionName",
                            testName
                    );

                    bstackOptions.put(
                            "debug",
                            debug
                    );

                    bstackOptions.put(
                            "video",
                            video
                    );

                    bstackOptions.put(
                            "networkLogs",
                            networkLogs
                    );

                    options.setCapability(
                            "bstack:options",
                            bstackOptions
                    );

                    String user =
                            ConfigManager.getBrowserStackUser();

                    String key =
                            ConfigManager.getBrowserStackKey();

                    AppiumDriver driver =
                            new AppiumDriver(
                                    new URL(
                                            "https://"
                                                    + user
                                                    + ":"
                                                    + key
                                                    + "@hub.browserstack.com/wd/hub"
                                    ),
                                    options
                            );

                    logger.info(
                            "BrowserStack Android driver created successfully"
                    );

                    return driver;

                } else {

                    // ---------- Local ----------

                    logger.info(
                            "Connecting to local Android Appium server"
                    );

                     // Apply additional capabilities from device config if available
                if (config.getDeviceConfig() != null) {
                    applyDeviceCapabilities(options, config.getDeviceConfig());
                }

                    AppiumDriver driver =
                            new AppiumDriver(
                                    new URL(
                                            "http://127.0.0.1:4723"
                                    ),
                                    options
                            );

                    logger.info(
                            "Local Android driver created successfully"
                    );

                    return driver;
                }

            }

            // ================================
            // IOS
            // ================================

            else {

                logger.info("Creating iOS driver");

                XCUITestOptions options =
                        new XCUITestOptions();

                // Core caps
                options.setPlatformName("iOS");

                options.setDeviceName(
                        config.getDeviceName()
                );

                options.setPlatformVersion(
                        config.getPlatformVersion()
                );

                options.setAutomationName(
                        "XCUITest"
                );

                // options.setApp(config.getApp());

                options.setAutomationName(
                        "XCUITest");

                // ================================
                // IOS LOCAL REAL DEVICE SUPPORT
                // ================================

                String executionType = ConfigManager.getExecution();

                if ("local".equalsIgnoreCase(executionType)) {

                        logger.info(
                                        "Using installed iOS app via bundleId");

                        options.setBundleId(
                                        "ae.tameen.myoic.stg");

                        options.setUdid(
                                        ConfigManager.getUdid());

                        options.setDeviceName(
                                        config.getDeviceName());

                        options.setPlatformVersion(
                                        config.getPlatformVersion());

                        options.setCapability(
                                        "xcodeSigningId",
                                        "iPhone Developer");

                        options.setCapability(
                                        "autoAcceptAlerts",
                                        true);

                } else {

                        // BrowserStack / uploaded app
                        options.setApp(config.getApp());
                }        

                // Reset & common
                options.setCapability(
                        "noReset",
                        false
                );

                options.setCapability(
                        "fullReset",
                        false
                );

                options.setNewCommandTimeout(
                        Duration.ofSeconds(300)
                );

                String udid =
                        ConfigManager.getUdid();

                if (udid != null
                        && !udid.isEmpty()) {

                    options.setCapability(
                            "udid",
                            udid
                    );
                }

                // ---------- BrowserStack ----------

                if ("browserstack".equals(execution)) {

                    logger.info(
                            "Connecting to BrowserStack iOS session"
                    );

                    Map<String, Object> bstackOptions =
                            new HashMap<>();

                    bstackOptions.put(
                            "projectName",
                            config.getProjectName()
                    );

                    bstackOptions.put(
                            "buildName",
                            BUILD_NAME
                    );

                    bstackOptions.put(
                            "sessionName",
                            testName
                    );

                    bstackOptions.put(
                            "debug",
                            debug
                    );

                    bstackOptions.put(
                            "video",
                            video
                    );

                    bstackOptions.put(
                            "networkLogs",
                            networkLogs
                    );

                    options.setCapability(
                            "bstack:options",
                            bstackOptions
                    );

                    String user =
                            ConfigManager.getBrowserStackUser();

                    String key =
                            ConfigManager.getBrowserStackKey();

                    AppiumDriver driver =
                            new AppiumDriver(
                                    new URL(
                                            "https://"
                                                    + user
                                                    + ":"
                                                    + key
                                                    + "@hub.browserstack.com/wd/hub"
                                    ),
                                    options
                            );

                    logger.info(
                            "BrowserStack iOS driver created successfully"
                    );

                    return driver;

                } else {

                    // ---------- Local ----------

                    logger.info(
                            "Connecting to local iOS Appium server"
                    );

                    // Apply additional capabilities from device config if available
                    if (config.getDeviceConfig() != null) {
                        applyDeviceCapabilities(options, config.getDeviceConfig());
                    }

                    AppiumDriver driver =
                            new AppiumDriver(
                                    new URL(
                                            "http://127.0.0.1:4723"
                                    ),
                                    options
                            );

                    logger.info(
                            "Local iOS driver created successfully"
                    );

                    return driver;
                }
            }

        } catch (Exception e) {

            logger.error(
                    "Driver creation failed: "
                            + e.getMessage()
            );

            throw new RuntimeException(
                    "Driver creation failed",
                    e
            );
        }
    }

    private static void validateConfig(
            ResolvedConfig config
    ) {

        if (config.getPlatformName() == null
                || config.getPlatformName().isEmpty()) {

            throw new RuntimeException(
                    "platformName missing"
            );
        }

        if (config.getDeviceName() == null
                || config.getDeviceName().isEmpty()) {

            throw new RuntimeException(
                    "deviceName missing"
            );
        }

        if (config.getApp() == null
                || config.getApp().isEmpty()) {

            throw new RuntimeException(
                    "app missing"
            );
        }

        String execution =
                ConfigManager.getExecution();

        if ("browserstack".equals(execution)) {

            String user =
                    ConfigManager.getBrowserStackUser();

            String key =
                    ConfigManager.getBrowserStackKey();

            if (user == null || user.isEmpty()) {

                throw new RuntimeException(
                        "BrowserStack username missing"
                );
            }

            if (key == null || key.isEmpty()) {

                throw new RuntimeException(
                        "BrowserStack accessKey missing"
                );
            }
        }

        if (!config.getApp().startsWith("bs://")) {

            File file =
                    new File(config.getApp());

            if (!file.exists()) {

                throw new RuntimeException(
                        "App file not found: "
                                + config.getApp()
                );
            }
        }
    }

    /**
     * Apply additional device capabilities from emulator/real device configuration
     */
//     @SuppressWarnings("unchecked")
    private static void applyDeviceCapabilities(Object options, Map<String, Object> deviceConfig) {
        
        logger.info("Applying additional device capabilities from configuration");
        
        for (Map.Entry<String, Object> entry : deviceConfig.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            
            // Skip standard capabilities that are already set
            if (key.equals("deviceName") || key.equals("platformName") || 
                key.equals("platformVersion") || key.equals("automationName")) {
                continue;
            }
            
            try {
                if (options instanceof UiAutomator2Options) {
                    UiAutomator2Options androidOptions = (UiAutomator2Options) options;
                    
                    // Handle specific Android capabilities
                    switch (key) {
                        case "appPackage":
                            androidOptions.setAppPackage((String) value);
                            break;
                        case "appActivity":
                            androidOptions.setAppActivity((String) value);
                            break;
                        case "autoGrantPermissions":
                            androidOptions.setCapability("autoGrantPermissions", value);
                            break;
                        case "noReset":
                            androidOptions.setCapability("noReset", value);
                            break;
                        case "fullReset":
                            androidOptions.setCapability("fullReset", value);
                            break;
                        case "newCommandTimeout":
                            androidOptions.setNewCommandTimeout(Duration.ofSeconds(((Number) value).longValue()));
                            break;
                        case "adbExecTimeout":
                            androidOptions.setCapability("adbExecTimeout", value);
                            break;
                        case "uiautomator2ServerInstallTimeout":
                            androidOptions.setCapability("uiautomator2ServerInstallTimeout", value);
                            break;
                        case "uiautomator2ServerLaunchTimeout":
                            androidOptions.setCapability("uiautomator2ServerLaunchTimeout", value);
                            break;
                        case "ignoreHiddenApiPolicyError":
                            androidOptions.setCapability("ignoreHiddenApiPolicyError", value);
                            break;
                        case "disableWindowAnimation":
                            androidOptions.setCapability("disableWindowAnimation", value);
                            break;
                        case "ensureWebviewsHavePages":
                            androidOptions.setCapability("ensureWebviewsHavePages", value);
                            break;
                        case "nativeWebScreenshot":
                            androidOptions.setCapability("nativeWebScreenshot", value);
                            break;
                        case "connectHardwareKeyboard":
                            androidOptions.setCapability("connectHardwareKeyboard", value);
                            break;
                        case "udid":
                            androidOptions.setCapability("udid", value);
                            break;
                        default:
                            androidOptions.setCapability(key, value);
                            break;
                    }
                    
                } else if (options instanceof XCUITestOptions) {
                    XCUITestOptions iosOptions = (XCUITestOptions) options;
                    
                    // Handle specific iOS capabilities
                    switch (key) {
                        case "bundleId":
                            iosOptions.setBundleId((String) value);
                            break;
                        case "autoAcceptAlerts":
                            iosOptions.setCapability("autoAcceptAlerts", value);
                            break;
                        case "autoDismissAlerts":
                            iosOptions.setCapability("autoDismissAlerts", value);
                            break;
                        case "noReset":
                            iosOptions.setCapability("noReset", value);
                            break;
                        case "fullReset":
                            iosOptions.setCapability("fullReset", value);
                            break;
                        case "newCommandTimeout":
                            iosOptions.setNewCommandTimeout(Duration.ofSeconds(((Number) value).longValue()));
                            break;
                        case "wdaLaunchTimeout":
                            iosOptions.setCapability("wdaLaunchTimeout", value);
                            break;
                        case "wdaConnectionTimeout":
                            iosOptions.setCapability("wdaConnectionTimeout", value);
                            break;
                        case "iosInstallPause":
                            iosOptions.setCapability("iosInstallPause", value);
                            break;
                        case "shouldUseSingletonTestManager":
                            iosOptions.setCapability("shouldUseSingletonTestManager", value);
                            break;
                        case "shouldUseTestManagerForVisibilityDetection":
                            iosOptions.setCapability("shouldUseTestManagerForVisibilityDetection", value);
                            break;
                        case "udid":
                            iosOptions.setCapability("udid", value);
                            break;
                        default:
                            iosOptions.setCapability(key, value);
                            break;
                    }
                }
                
                logger.info("Applied capability: " + key + " = " + value);
                
            } catch (Exception e) {
                logger.warn("Failed to apply capability: " + key + " = " + value + ". Error: " + e.getMessage());
            }
        }
    }
}

/*package framework.driver;

import framework.config.ConfigManager;
import framework.resolver.DeviceConfigResolver;
import framework.resolver.ResolvedConfig;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {

    // ONE build per run
    private static final String BUILD_NAME =
            "build-" + ConfigManager.getEnv() + "-" + System.currentTimeMillis();

    public static AppiumDriver createDriver(String testName) {

        ResolvedConfig config = DeviceConfigResolver.resolve();
        validateConfig(config);

        String execution = ConfigManager.getExecution();

        boolean debug = Boolean.parseBoolean(System.getProperty("debug", "true"));
        boolean video = Boolean.parseBoolean(System.getProperty("video", "true"));
        boolean networkLogs = Boolean.parseBoolean(System.getProperty("networkLogs", "true"));

        try {

            if (config.getPlatformName().equalsIgnoreCase("Android")) {

                UiAutomator2Options options = new UiAutomator2Options();

                // Core caps
                options.setPlatformName("Android");
                options.setDeviceName(config.getDeviceName());
                options.setPlatformVersion(config.getPlatformVersion());
                options.setAutomationName("UiAutomator2");
                options.setApp(config.getApp());

                // Reset & common
                options.setCapability("noReset", false);
                options.setCapability("fullReset", false);
                options.setNewCommandTimeout(Duration.ofSeconds(300));
                options.setCapability("autoGrantPermissions", true);

                String udid = ConfigManager.getUdid();
                if (udid != null && !udid.isEmpty()) {
                    options.setCapability("udid", udid);
                }

                if (execution.equals("browserstack")) {

                    // ALL BrowserStack caps inside bstack:options
                    Map<String, Object> bstackOptions = new HashMap<>();
                    bstackOptions.put("projectName", config.getProjectName());
                    bstackOptions.put("buildName", BUILD_NAME);
                    bstackOptions.put("sessionName", testName);

                    bstackOptions.put("debug", debug);
                    bstackOptions.put("video", video);
                    bstackOptions.put("networkLogs", networkLogs);

                    options.setCapability("bstack:options", bstackOptions);

                    String user = ConfigManager.getBrowserStackUser();
                    String key = ConfigManager.getBrowserStackKey();

                    return new AppiumDriver(
                            new URL("https://" + user + ":" + key + "@hub.browserstack.com/wd/hub"),
                            options
                    );

                } else {

                    return new AppiumDriver(
                            new URL("http://127.0.0.1:4723"),
                            options
                    );
                }

            } else {

                XCUITestOptions options = new XCUITestOptions();

                // Core caps
                options.setPlatformName("iOS");
                options.setDeviceName(config.getDeviceName());
                options.setPlatformVersion(config.getPlatformVersion());
                options.setAutomationName("XCUITest");
                options.setApp(config.getApp());

                // Reset & common
                options.setCapability("noReset", false);
                options.setCapability("fullReset", false);
                options.setNewCommandTimeout(Duration.ofSeconds(300));

                String udid = ConfigManager.getUdid();
                if (udid != null && !udid.isEmpty()) {
                    options.setCapability("udid", udid);
                }

                if (execution.equals("browserstack")) {

                    // ALL BrowserStack caps inside bstack:options
                    Map<String, Object> bstackOptions = new HashMap<>();
                    bstackOptions.put("projectName", config.getProjectName());
                    bstackOptions.put("buildName", BUILD_NAME);
                    bstackOptions.put("sessionName", testName);

                    bstackOptions.put("debug", debug);
                    bstackOptions.put("video", video);
                    bstackOptions.put("networkLogs", networkLogs);

                    options.setCapability("bstack:options", bstackOptions);

                    String user = ConfigManager.getBrowserStackUser();
                    String key = ConfigManager.getBrowserStackKey();

                    return new AppiumDriver(
                            new URL("https://" + user + ":" + key + "@hub.browserstack.com/wd/hub"),
                            options
                    );

                } else {

                    return new AppiumDriver(
                            new URL("http://127.0.0.1:4723"),
                            options
                    );
                }
            }

        } //catch (Exception e) {
            //throw new RuntimeException("Driver creation failed", e);
        //}
       catch (Exception e) {
 
    System.out.println("===== DRIVER CREATION ERROR =====");
    throw new RuntimeException(
            "Driver creation failed",
            e
    );
}
    }

    private static void validateConfig(ResolvedConfig config) {

        if (config.getPlatformName() == null || config.getPlatformName().isEmpty()) {
            throw new RuntimeException("platformName missing");
        }

        if (config.getDeviceName() == null || config.getDeviceName().isEmpty()) {
            throw new RuntimeException("deviceName missing");
        }

        if (config.getApp() == null || config.getApp().isEmpty()) {
            throw new RuntimeException("app missing");
        }

        String execution = ConfigManager.getExecution();

        if (execution.equals("browserstack")) {

            String user = ConfigManager.getBrowserStackUser();
            String key = ConfigManager.getBrowserStackKey();

            if (user == null || user.isEmpty()) {
                throw new RuntimeException("BrowserStack username missing");
            }

            if (key == null || key.isEmpty()) {
                throw new RuntimeException("BrowserStack accessKey missing");
            }
        }

        if (!config.getApp().startsWith("bs://")) {

            File file = new File(config.getApp());

            if (!file.exists()) {
                throw new RuntimeException("App file not found: " + config.getApp());
            }
        }
    }
}*/
