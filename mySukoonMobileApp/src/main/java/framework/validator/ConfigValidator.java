package framework.validator;

import framework.config.ConfigManager;

public class ConfigValidator {

    private ConfigValidator() {
    }

    public static void validate() {
        String execution = ConfigManager.getExecution();
        String platform = ConfigManager.getPlatform();
        String env = ConfigManager.getEnv();

        if (execution == null || execution.isEmpty()) {
            throw new RuntimeException("execution is required (local | browserstack)");
        }

        if (env == null || env.isEmpty()) {
            throw new RuntimeException("env is required (sit | uat | preprod)");
        }

        switch (execution) {
            case "local":
                validateLocal(platform);
                break;
            case "browserstack":
                validateBrowserStack(platform);
                break;
            default:
                throw new RuntimeException("Invalid execution type: " + execution);
        }
    }

    private static void validateLocal(String platform) {
        if (platform == null || platform.isEmpty()) {
            throw new RuntimeException("platform is required for local execution");
        }

        if ("android".equals(platform) || "ios".equals(platform)) {
            validateDeviceSelection(platform);
        }

        if ("ios".equals(platform)) {
            String platformVersion = ConfigManager.getPlatformVersion();
            if (platformVersion == null || platformVersion.isEmpty()) {
                throw new RuntimeException("platformVersion is required for iOS local");
            }
        }
    }

    private static void validateBrowserStack(String platform) {
        if (platform == null || platform.isEmpty()) {
            throw new RuntimeException("platform is required for BrowserStack");
        }

        String device = ConfigManager.getDevice();
        String osVersion = ConfigManager.getOsVersion();
        String bsUser = System.getProperty("bs.user");
        String bsKey = System.getProperty("bs.key");

        if (device == null || device.isEmpty()) {
            throw new RuntimeException("device is required for BrowserStack");
        }

        if (osVersion == null || osVersion.isEmpty()) {
            throw new RuntimeException("osVersion is required for BrowserStack");
        }

        if (bsUser == null || bsUser.isEmpty()) {
            throw new RuntimeException("bs.user is required for BrowserStack");
        }

        if (bsKey == null || bsKey.isEmpty()) {
            throw new RuntimeException("bs.key is required for BrowserStack");
        }
    }

    private static void validateDeviceSelection(String platformLabel) {
        String udid = ConfigManager.getUdid();
        String device = ConfigManager.getDevice();

        if ((udid == null || udid.isEmpty()) && (device == null || device.isEmpty())) {
            throw new RuntimeException(
                    "Either udid or device must be provided for " + platformLabel + " local");
        }
    }
}
