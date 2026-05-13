package framework.validator;
 
import framework.config.ConfigManager;
 
public class ConfigValidator {
 
    private ConfigValidator() {
    }
 
    public static void validate() {
 
        String execution = ConfigManager.getExecution();
        String platform = ConfigManager.getPlatform();
        String env = ConfigManager.getEnv();
 
        // ================================
        // COMMON VALIDATIONS
        // ================================
 
        if (execution == null || execution.isEmpty()) {
 
            throw new RuntimeException(
                    "execution is required (local | browserstack)"
            );
        }
 
        if (env == null || env.isEmpty()) {
 
            throw new RuntimeException(
                    "env is required (sit | uat | preprod)"
            );
        }
 
        // ================================
        // LOCAL EXECUTION
        // ================================
 
        if ("local".equals(execution)) {
 
            if (platform == null || platform.isEmpty()) {
 
                throw new RuntimeException(
                        "platform is required for local execution"
                );
            }
 
            // ---------- Android Local ----------
 
            if ("android".equals(platform)) {
 
                String udid = ConfigManager.getUdid();
                String device = ConfigManager.getDevice();
 
                if ((udid == null || udid.isEmpty())
                        && (device == null || device.isEmpty())) {
 
                    throw new RuntimeException(
                            "Either udid or device must be provided for Android local"
                    );
                }
            }
 
            // ---------- iOS Local ----------
 
            if ("ios".equals(platform)) {
 
                String platformVersion =
                        ConfigManager.getPlatformVersion();
 
                String udid = ConfigManager.getUdid();
 
                String device = ConfigManager.getDevice();
 
                if (platformVersion == null
                        || platformVersion.isEmpty()) {
 
                    throw new RuntimeException(
                            "platformVersion is required for iOS local"
                    );
                }
 
                if ((udid == null || udid.isEmpty())
                        && (device == null || device.isEmpty())) {
 
                    throw new RuntimeException(
                            "Either udid or device must be provided for iOS local"
                    );
                }
            }
        }
 
        // ================================
        // BROWSERSTACK EXECUTION
        // ================================
 
        if ("browserstack".equals(execution)) {
 
            if (platform == null || platform.isEmpty()) {
 
                throw new RuntimeException(
                        "platform is required for BrowserStack"
                );
            }
 
            String device = ConfigManager.getDevice();
 
            String osVersion =
                    ConfigManager.getOsVersion();
 
            String bsUser =
                    System.getProperty("bs.user");
 
            String bsKey =
                    System.getProperty("bs.key");
 
            if (device == null || device.isEmpty()) {
 
                throw new RuntimeException(
                        "device is required for BrowserStack"
                );
            }
 
            if (osVersion == null || osVersion.isEmpty()) {
 
                throw new RuntimeException(
                        "osVersion is required for BrowserStack"
                );
            }
 
            if (bsUser == null || bsUser.isEmpty()) {
 
                throw new RuntimeException(
                        "bs.user is required for BrowserStack"
                );
            }
 
            if (bsKey == null || bsKey.isEmpty()) {
 
                throw new RuntimeException(
                        "bs.key is required for BrowserStack"
                );
            }
        }
 
        // ================================
        // INVALID EXECUTION TYPE
        // ================================
 
        if (!"local".equals(execution)
                && !"browserstack".equals(execution)) {
 
            throw new RuntimeException(
                    "Invalid execution type: " + execution
            );
        }
    }
}





/*package framework.validator;

import framework.config.ConfigManager;

public class ConfigValidator {

    private ConfigValidator() {
    }

    public static void validate() {

        String execution = ConfigManager.getExecution();
        String platform = ConfigManager.getPlatform();
        String env = ConfigManager.getEnv();

        // --- Common ---
        if (execution == null || execution.isEmpty()) {
            throw new RuntimeException("execution is required (local | browserstack)");
        }

        if (env == null || env.isEmpty()) {
            throw new RuntimeException("env is required (sit | uat | preprod)");
        }

        // --- Local Execution ---
        if (execution.equals("local")) {

            if (platform == null || platform.isEmpty()) {
                throw new RuntimeException("platform is required for local execution");
            }

            if (platform.equals("ios")) {

                String platformVersion = ConfigManager.getPlatformVersion();
                String udid = ConfigManager.getUdid();
                String device = ConfigManager.getDevice();

                if (platformVersion == null || platformVersion.isEmpty()) {
                    throw new RuntimeException("platformVersion is required for iOS local");
                }

                if ((udid == null || udid.isEmpty()) &&
                        (device == null || device.isEmpty())) {

                    throw new RuntimeException(
                            "Either udid or deviceName must be provided for iOS local");
                }
            }
        }

        // --- BrowserStack Execution ---
        if (execution.equals("browserstack")) {

            String device = ConfigManager.getDevice();
            String osVersion = ConfigManager.getOsVersion();

            if (device == null || device.isEmpty()) {
                throw new RuntimeException("device is required for BrowserStack");
            }

            if (osVersion == null || osVersion.isEmpty()) {
                throw new RuntimeException("osVersion is required for BrowserStack");
            }
        }

        // --- Invalid execution ---
        if (!execution.equals("local") && !execution.equals("browserstack")) {
            throw new RuntimeException("Invalid execution type: " + execution);
        }
    }
}*/