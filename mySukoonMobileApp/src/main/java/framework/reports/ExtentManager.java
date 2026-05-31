package framework.reports;
 
import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
 
public class ExtentManager {
 
    // Shared report object
    private static ExtentReports extent;
 
    // ================================
    // GET REPORT INSTANCE
    // ================================
 
    public static ExtentReports getInstance() {
 
        // Create report only once
        if (extent == null) {
 
            createReport();
        }
 
        return extent;
    }
 
    // ================================
    // CREATE REPORT
    // ================================
 
    private static void createReport() {
 
        try {
 
            // Report output path
            //String reportPath =
              //      System.getProperty("user.dir")
                //            + "/reports/ExtentReport.html";
            String platform = System.getProperty("platform", "android").toLowerCase();

            String reportDir = System.getProperty("user.dir") + "/reports/" + platform;

            new File(reportDir).mkdirs();

            String reportPath = reportDir + "/ExtentReport.html";
 
            // Spark reporter
            ExtentSparkReporter spark =
                    new ExtentSparkReporter(reportPath);
 
            // Load custom extent config XML
            spark.loadXMLConfig(
                    System.getProperty("user.dir")
                            + "/src/test/resources/extent-config.xml"
            );
 
            // Main Extent object
            extent = new ExtentReports();
 
            // Attach reporter
            extent.attachReporter(spark);
 
            // System/environment info
            extent.setSystemInfo(
                    "Framework",
                    "Appium Mobile Framework"
            );
 
            extent.setSystemInfo(
                    "Platform",
                    System.getProperty("platform")
            );
 
            extent.setSystemInfo(
                    "Execution",
                    System.getProperty("execution")
            );
 
            extent.setSystemInfo(
                    "Environment",
                    System.getProperty("env")
            );
 
        } catch (Exception e) {
 
            throw new RuntimeException(
                    "Failed to initialize Extent Report",
                    e
            );
        }
    }
}