package framework.config;

public class ConfigManager {

    private ConfigManager() {
    }

    // -------- BASIC EXECUTION --------

    /*
     * public static String getExecution() {
     * return getNormalized("execution", "local");
     * }
     * 
     * public static String getPlatform() {
     * return getNormalized("platform", "android");
     * }
     * 
     * public static String getEnv() {
     * return getNormalized("env", "sit");
     * }
     */

    public static String getExecution() {
        return getNormalized("execution", null);
    }

    public static String getPlatform() {
        return getNormalized("platform", null);
    }

    public static String getEnv() {
        return getNormalized("env", null);
    }

    // -------- DEVICE / PLATFORM --------

    public static String getDevice() {
        return getRaw("device", null);
    }

    public static String getOsVersion() {
        return getRaw("osVersion", null);
    }

    public static String getUdid() {
        return getRaw("udid", null);
    }

    public static String getPlatformVersion() {
        return getRaw("platformVersion", null);
    }

    // -------- BROWSERSTACK --------

    public static String getBrowserStackUser() {
        return getRawOrEnv("bs.user", "BROWSERSTACK_USERNAME");
    }

    public static String getBrowserStackKey() {
        return getRawOrEnv("bs.key", "BROWSERSTACK_ACCESS_KEY");
    }

    public static String getBrowserStackLocalIdentifier() {
        return getRaw("browserstack.localIdentifier", null);
    }

    // -------- CORE HELPERS --------

    private static String getRaw(String key, String defaultValue) {
        return System.getProperty(key, defaultValue);
    }

    private static String getNormalized(String key, String defaultValue) {
        String value = System.getProperty(key, defaultValue);
        return value == null ? null : value.trim().toLowerCase();
    }

    private static String getRawOrEnv(String sysKey, String envKey) {
        String value = System.getProperty(sysKey);

        if (value == null || value.isEmpty()) {
            value = System.getenv(envKey);
        }

        if (value == null || value.isEmpty()) {
            throw new RuntimeException(
                    "Missing required config: " + sysKey + " or " + envKey);
        }

        return value;
    }

    public static boolean isBrowserStackLocal() {

        return Boolean.parseBoolean(
                System.getProperty("local", "false"));
    }

    public static String getYopmailSubject() {

        return getNormalized(
                "yopmail.subject",
                "Sukoon Email Verification");
    }

    public static String getYopmailSender() {

        return getNormalized(
                "yopmail.sender",
                "no-reply-pilot1@sukoon.com");
    }

    public static String getOtpRegex() {

        return getNormalized(
                "yopmail.otp.regex",
                "\\d{6}");
    }

    public static int getYopmailTimeoutSeconds() {

        return Integer.parseInt(
                getNormalized(
                        "yopmail.timeout.seconds",
                        "60"));
    }

    public static int getYopmailPollIntervalSeconds() {

        return Integer.parseInt(
                getNormalized(
                        "yopmail.poll.interval.seconds",
                        "5"));
    }

    public static String getYopmailEmailPrefix() {

        return getNormalized(
                "yopmail.email.prefix",
                "testsuk");
    }

}