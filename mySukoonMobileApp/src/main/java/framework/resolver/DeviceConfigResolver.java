package framework.resolver;

import framework.config.ConfigManager;
import framework.config.YamlLoader;

import java.util.Map;

public class DeviceConfigResolver {

    public static ResolvedConfig resolve() {

        String execution = ConfigManager.getExecution();

        if (execution.equals("browserstack")) {
            return resolveBrowserStack();
        } else if (execution.equals("emulator") || execution.equals("real_device")) {
            return resolveEmulatorOrRealDevice();   
        } else {
            return resolveLocal();
        }
    }

    @SuppressWarnings("unchecked")
    private static ResolvedConfig resolveBrowserStack() {

        Map<String, Object> root = YamlLoader.getYamlData();

        Map<String, Object> bs = (Map<String, Object>) root.get("browserstack");
        Map<String, Object> projectMap = (Map<String, Object>) bs.get("project");

        if (projectMap == null) {
            throw new RuntimeException("Project config missing in YAML");
        }

        String projectName = (String) projectMap.get("projectName");

        if (projectName == null || projectName.isEmpty()) {
            throw new RuntimeException("projectName missing in YAML");
        }

        Map<String, Object> devices = (Map<String, Object>) bs.get("devices");

        String deviceKey = ConfigManager.getDevice();
        String osVersion = ConfigManager.getOsVersion();
        String env = ConfigManager.getEnv();

        Map<String, Object> platformMap = null;
        String platform = null;

        for (String key : devices.keySet()) {
            Map<String, Object> temp = (Map<String, Object>) devices.get(key);
            if (temp.containsKey(deviceKey)) {
                platform = key;
                platformMap = temp;
                break;
            }
        }

        if (platformMap == null) {
            throw new RuntimeException("Device not found in YAML: " + deviceKey);
        }

        Map<String, Object> device = (Map<String, Object>) platformMap.get(deviceKey);

        String deviceName = (String) device.get("deviceName");
        String platformName = platform.equals("ios") ? "iOS" : "Android";

        Map<String, Object> appMap = (Map<String, Object>) bs.get("app");
        Map<String, Object> envMap = (Map<String, Object>) appMap.get(env);

        if (envMap == null) {
            throw new RuntimeException("No app config for env: " + env);
        }

        String app = (String) envMap.get(platform);

        if (app == null || app.isEmpty()) {
            throw new RuntimeException("App not configured for " + platform + " in " + env);
        }

        ResolvedConfig config = new ResolvedConfig();
        config.setDeviceName(deviceName);
        config.setPlatformName(platformName);
        config.setPlatformVersion(osVersion);
        config.setApp(app);
        config.setProjectName(projectName);

        return config;
    }

     @SuppressWarnings("unchecked")
    private static ResolvedConfig resolveEmulatorOrRealDevice() {

        String execution = ConfigManager.getExecution();
        String deviceKey = ConfigManager.getDevice();
        String osVersion = ConfigManager.getOsVersion();
        String env = ConfigManager.getEnv();
        String platform = ConfigManager.getPlatform();

        // Load emulator-devices.yaml
        Map<String, Object> root = YamlLoader.loadYamlFile("config/emulator-devices.yaml");
        
        Map<String, Object> executionConfig = (Map<String, Object>) root.get(execution);
        if (executionConfig == null) {
            throw new RuntimeException("Execution type not found in emulator-devices.yaml: " + execution);
        }

        Map<String, Object> projectMap = (Map<String, Object>) executionConfig.get("project");
        if (projectMap == null) {
            throw new RuntimeException("Project config missing in emulator-devices.yaml");
        }

        String projectName = (String) projectMap.get("projectName");
        if (projectName == null || projectName.isEmpty()) {
            throw new RuntimeException("projectName missing in emulator-devices.yaml");
        }

        Map<String, Object> devices = (Map<String, Object>) executionConfig.get("devices");
        Map<String, Object> platformMap = (Map<String, Object>) devices.get(platform);
        
        if (platformMap == null) {
            throw new RuntimeException("Platform not found in emulator-devices.yaml: " + platform);
        }

        Map<String, Object> device = (Map<String, Object>) platformMap.get(deviceKey);
        if (device == null) {
            throw new RuntimeException("Device not found in emulator-devices.yaml: " + deviceKey);
        }

        String deviceName = (String) device.get("deviceName");
        String platformName = platform.equals("ios") ? "iOS" : "Android";
        String platformVersion = osVersion != null ? osVersion : (String) device.get("platformVersion");

        // Get app package/bundle from config
        Map<String, Object> appMap = (Map<String, Object>) executionConfig.get("app");
        Map<String, Object> envMap = (Map<String, Object>) appMap.get(env);
        
        if (envMap == null) {
            throw new RuntimeException("No app config for env: " + env);
        }

        String app = (String) envMap.get(platform);
        if (app == null || app.isEmpty()) {
            throw new RuntimeException("App not configured for " + platform + " in " + env);
        }

        ResolvedConfig config = new ResolvedConfig();
        config.setDeviceName(deviceName);
        config.setPlatformName(platformName);
        config.setPlatformVersion(platformVersion);
        config.setApp(app);
        config.setProjectName(projectName);
        
        // Set additional capabilities from device config
        config.setDeviceConfig(device);

        return config;
    }

    private static ResolvedConfig resolveLocal() {

        String platform = ConfigManager.getPlatform();
        String env = ConfigManager.getEnv();
        String platformVersion = ConfigManager.getPlatformVersion();
        String device = ConfigManager.getDevice();

        ResolvedConfig config = new ResolvedConfig();

        config.setPlatformName(platform.equals("ios") ? "iOS" : "Android");
        config.setPlatformVersion(platformVersion);

        if (device != null && !device.isEmpty()) {
            config.setDeviceName(device);
        }

        String basePath = "src/test/resources/apps/" + env + "/";

        String appPath = platform.equals("android")
                ? basePath + "android/app.apk"
                : basePath + "ios/app.app";

        // config.setApp(appPath);
        config.setApp(
                new java.io.File(appPath)
                        .getAbsolutePath());

        return config;
    }
}