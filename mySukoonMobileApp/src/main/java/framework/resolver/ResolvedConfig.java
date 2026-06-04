package framework.resolver;

import java.util.Map;

public class ResolvedConfig {

    private String platformName;
    private String deviceName;
    private String platformVersion;
    private String app;
    private String projectName;
    private Map<String, Object> deviceConfig;

    public String getPlatformName() {
        return platformName;
    }

    public void setPlatformName(String platformName) {
        this.platformName = platformName;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getPlatformVersion() {
        return platformVersion;
    }

    public void setPlatformVersion(String platformVersion) {
        this.platformVersion = platformVersion;
    }

    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Map<String, Object> getDeviceConfig() {
        return deviceConfig;
    }

    public void setDeviceConfig(Map<String, Object> deviceConfig) {
        this.deviceConfig = deviceConfig;
    }
}