// package framework.utils;

// import java.io.IOException;
// import java.io.InputStream;
// import java.util.Properties;

// public class LocatorUtils {

//     private static Properties locatorProperties;
//     private static final String LOCATOR_FILE = "locators/sukoon-locators.properties";

//     static {
//         loadLocators();
//     }

//     private static void loadLocators() {
//         try {
//             locatorProperties = new Properties();
//             InputStream inputStream = LocatorUtils.class.getClassLoader().getResourceAsStream(LOCATOR_FILE);

//             if (inputStream != null) {
//                 locatorProperties.load(inputStream);
//             } else {
//                 throw new RuntimeException("Locator file not found: " + LOCATOR_FILE);
//             }
//         } catch (IOException e) {
//             throw new RuntimeException("Failed to load locator properties", e);
//         }
//     }

//     public static String getLocator(String key, String platform) {
//         String locatorKey = key + "." + platform.toLowerCase();
//         String locator = locatorProperties.getProperty(locatorKey);

//         if (locator == null || locator.isEmpty()) {
//             throw new RuntimeException("Locator not found for key: " + locatorKey);
//         }

//         return locator;
//     }

//     public static String getAndroidLocator(String key) {
//         return getLocator(key, "android");
//     }

//     public static String getIosLocator(String key) {
//         return getLocator(key, "ios");
//     }
// }