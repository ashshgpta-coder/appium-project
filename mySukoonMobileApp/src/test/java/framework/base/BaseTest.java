package framework.base;

import framework.config.ConfigManager;
import framework.driver.DriverFactory;
import framework.driver.DriverManager;
import framework.reports.ExtentTestManager;
import framework.utils.LoggerUtils;
import framework.utils.TestNameBuilder;
import framework.validator.ConfigValidator;
import framework.browserstack.BrowserStackLocalManager;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

import io.appium.java_client.AppiumDriver;

import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class BaseTest {

    private static final Logger logger =
            LoggerUtils.getLogger(BaseTest.class);

    // ============================================
    // TEST SETUP
    // ============================================

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {

            if ("browserstack".equalsIgnoreCase(
                            ConfigManager.getExecution())) {

                    BrowserStackLocalManager.startLocal();
            }
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {

        logger.info("==========================================");
        logger.info("Starting test setup");
        logger.info("==========================================");

        // --------------------------------------------
        // Validate runtime configuration
        // --------------------------------------------

        ConfigValidator.validate();

        // --------------------------------------------
        // Fetch execution details
        // --------------------------------------------

        String className = this.getClass().getSimpleName();

        String methodName = method.getName();

        String env = ConfigManager.getEnv();
        String device = ConfigManager.getDevice();
        String platform = ConfigManager.getPlatform();
        String execution = ConfigManager.getExecution();



        // --------------------------------------------
        // Fetch TestNG description
        // Fallback to method name if empty
        // --------------------------------------------

        

        Test testAnnotation = method.getAnnotation(Test.class);

        String description =
                testAnnotation != null
                        ? testAnnotation.description()
                        : "";

        String readableName =
                (description != null
                        && !description.trim().isEmpty())
                        ? description
                        : methodName;

        // --------------------------------------------
        // Build readable session name
        // --------------------------------------------

        /*String testName =
                env + "_"
                        + className
                        + "."
                        + readableName
                        + "_"
                        + device;*/
        
        String testName = TestNameBuilder.build(method);

        logger.info("Test Name : {}", testName);
        logger.info("Environment : {}", env);
        logger.info("Platform : {}", platform);
        logger.info("Execution : {}", execution);
        logger.info("Device : {}", device);

        // --------------------------------------------
        // Create driver session
        // --------------------------------------------

        prepareTestMedia();

        logger.info("Creating driver session...");

        DriverManager.setDriver(
                DriverFactory.createDriver(testName));

        logger.info("Driver session created successfully");
    }

         protected void prepareTestMedia() {
 
    // Default empty implementation
   }


    // ============================================
    // TEST TEARDOWN
    // ============================================

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        AppiumDriver driver = DriverManager.getDriver();

        try {

            // --------------------------------------------
            // Update BrowserStack session status
            // --------------------------------------------

            if (driver != null
                    && "browserstack".equalsIgnoreCase(
                    ConfigManager.getExecution())) {

                String status =
                        result.isSuccess() ? "passed" : "failed";

                String rawReason = buildReason(result);

                String safeReason =
                        sanitizeForBrowserStack(rawReason);

                logger.info(
                        "Updating BrowserStack session status");

                logger.info("Status : {}", status);
                logger.info("Reason : {}", safeReason);

                String executorCommand = String.format(
                        "browserstack_executor: " +
                                "{\"action\":\"setSessionStatus\"," +
                                "\"arguments\":{" +
                                "\"status\":\"%s\"," +
                                "\"reason\":\"%s\"" +
                                "}}",
                        status,
                        safeReason);

                logger.debug(
                        "BrowserStack Executor Command : {}",
                        executorCommand);

                driver.executeScript(executorCommand);

                logger.info(
                        "BrowserStack session status updated successfully");
            }

        } catch (Exception e) {

            logger.error(
                    "Failed to update BrowserStack session status",
                    e);

        } finally {

            // --------------------------------------------
            // Always cleanup driver
            // --------------------------------------------

            logger.info("Closing driver session");

            DriverManager.quitDriver();

            logger.info("Driver session closed");

            logger.info("==========================================");
            logger.info("Test execution completed");
            logger.info("==========================================");
        }

}

@AfterSuite(alwaysRun = true)
public void afterSuite() {

        if ("browserstack".equalsIgnoreCase(
                        ConfigManager.getExecution())) {

                BrowserStackLocalManager.stopLocal();
        }
}

    // ============================================
    // BUILD FAILURE REASON
    // ============================================

    private String buildReason(ITestResult result) {

        if (result.isSuccess()) {
            return "Test passed";
        }

        // --------------------------------------------
        // Prefer throwable message
        // --------------------------------------------

        if (result.getThrowable() != null) {

            String message =
                    result.getThrowable().getMessage();

            if (message != null
                    && !message.trim().isEmpty()) {

                return message;
            }

            return result.getThrowable()
                    .getClass()
                    .getSimpleName();
        }

        return "Test failed";
    }

    // ============================================
    // SANITIZE BROWSERSTACK MESSAGE
    // ============================================

    private String sanitizeForBrowserStack(String reason) {

        if (reason == null) {
            return "No reason provided";
        }

        reason = reason
                .replace("\\", "\\\\")
                .replace("\"", "'")
                .replace("\n", " ")
                .replace("\r", " ")
                .trim();

        // --------------------------------------------
        // Prevent huge BrowserStack payloads
        // --------------------------------------------

        if (reason.length() > 200) {

            reason = reason.substring(0, 200);
        }

        return reason;
    }

    // ============================================
    // GET DRIVER
    // ============================================

    public static AppiumDriver getDriver() {

        return DriverManager.getDriver();
    }

// ============================================
// PLATFORM SKIP HELPERS
// ============================================
 
protected void skipOnIos() {

        if ("ios".equalsIgnoreCase(ConfigManager.getPlatform())) {
                logger.info("Skipping test execution on iOS platform");
                ExtentTestManager.getTest().info("Skipping test execution on iOS platform");
                throw new SkipException("Skipping on iOS");
        }
}

protected void skipOnAndroid() {

        if ("android".equalsIgnoreCase(ConfigManager.getPlatform())) {
                logger.info("Skipping test execution on Android platform");
                ExtentTestManager.getTest().info("Skipping test execution on Android platform");
                throw new SkipException("Skipping on Android");
        }

 
       
}

}
