package framework.base;

import framework.config.ConfigManager;
import framework.driver.DriverFactory;
import framework.driver.DriverManager;

import io.appium.java_client.AppiumDriver;
import framework.validator.ConfigValidator;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;

import org.apache.logging.log4j.Logger;
import framework.utils.LoggerUtils;

public class BaseTest {

    private static final Logger logger = LoggerUtils.getLogger(BaseTest.class);

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        logger.info("Starting test setup");
        ConfigValidator.validate();

        String className = this.getClass().getSimpleName();
        String methodName = method.getName();
        String env = ConfigManager.getEnv();
        String device = ConfigManager.getDevice();

        String testName = env + "_" + className + "." + methodName + "_" + device;
        logger.info(
                "Creating driver session for platform: "
                        + ConfigManager.getPlatform()
                        + ", execution: "
                        + ConfigManager.getExecution());
        DriverManager.setDriver(DriverFactory.createDriver(testName));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        AppiumDriver driver = DriverManager.getDriver();

        if (driver != null && ConfigManager.getExecution().equals("browserstack")) {
            try {
                String status = result.isSuccess() ? "passed" : "failed";
                String reason = result.isSuccess()
                        ? "Test passed"
                        : result.getThrowable() != null
                                ? result.getThrowable().getMessage()
                                : "Test failed";

                driver.executeScript(
                        "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\":\""
                                + status + "\", \"reason\": \"" + reason + "\"}}");

            } catch (Exception e) {
                System.out.println("Failed to update BrowserStack status: " + e.getMessage());
            }
        }
        logger.info("Closing driver session");
        DriverManager.quitDriver();
    }
    // ================================
    // GET DRIVER
    // ================================

    public static AppiumDriver getDriver() {

        return DriverManager.getDriver();
    }
}