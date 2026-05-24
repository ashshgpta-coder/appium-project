package framework.utils;
 
import java.lang.reflect.Method;
 
import org.testng.ITestResult;
import org.testng.annotations.Test;
 
import framework.config.ConfigManager;
 
public class TestNameBuilder {
 
    // =========================================
    // BUILD FROM METHOD
    // =========================================
 
    public static String build(Method method) {
 
        String packageInfo =
                buildPackageInfo(method);
 
        String readableName =
                buildReadableName(method);
 
        return buildFinalName(
                packageInfo,
                readableName);
    }
 
    // =========================================
    // BUILD FROM TESTNG RESULT
    // =========================================
 
    public static String build(ITestResult result) {
 
        Method method =
                result.getMethod()
                        .getConstructorOrMethod()
                        .getMethod();
 
        return build(method);
    }
 
    // =========================================
    // BUILD PACKAGE INFO
    // =========================================
 
    private static String buildPackageInfo(
            Method method) {
 
        String fullPackage =
                method.getDeclaringClass()
                        .getPackage()
                        .getName();
 
        // Remove leading "tests."
 
        if (fullPackage.startsWith("tests.")) {
 
            fullPackage =
                    fullPackage.replaceFirst(
                            "tests\\.",
                            "");
        }
 
        // No package hierarchy
 
        if (fullPackage.equals("tests")
                || fullPackage.isBlank()) {
 
            return "";
        }
 
        String[] parts =
                fullPackage.split("\\.");
 
        StringBuilder builder =
                new StringBuilder();
 
        for (String part : parts) {
 
            builder.append("[")
                    .append(part)
                    .append("]");
        }
 
        return builder.toString();
    }
 
    // =========================================
    // BUILD READABLE NAME
    // =========================================
 
    private static String buildReadableName(
            Method method) {
 
        Test testAnnotation =
                method.getAnnotation(Test.class);
 
        String description =
                testAnnotation != null
                        ? testAnnotation.description()
                        : "";
 
        // Fallback to method name
 
        if (description == null
                || description.isBlank()) {
 
            return method.getName();
        }
 
        return description;
    }
 
    // =========================================
    // BUILD FINAL NAME
    // =========================================
 
    private static String buildFinalName(
 
            String packageInfo,
            String readableName) {
 
        String device =
                ConfigManager.getDevice();
 
        String platform =
                ConfigManager.getPlatform();
 
        String env =
                ConfigManager.getEnv();
 
        StringBuilder finalName =
                new StringBuilder();
 
        // Add package info if present
 
        if (!packageInfo.isBlank()) {
 
            finalName.append(packageInfo)
                    .append(" ");
        }
 
        finalName.append(readableName)
                .append(" - ")
                .append(device)
                .append(" - ")
                .append(platform)
                .append(" - ")
                .append(env);
 
        return finalName.toString();
    }
}