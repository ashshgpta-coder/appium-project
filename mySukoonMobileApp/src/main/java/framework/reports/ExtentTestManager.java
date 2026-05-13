package framework.reports;
 
import com.aventstack.extentreports.ExtentTest;
 
public class ExtentTestManager {
 
    // Thread-safe test storage
    private static final ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();
 
    // ================================
    // SET TEST
    // ================================
 
    public static void setTest(ExtentTest test) {
 
        extentTest.set(test);
    }
 
    // ================================
    // GET TEST
    // ================================
 
    public static ExtentTest getTest() {
 
        return extentTest.get();
    }
 
    // ================================
    // REMOVE TEST
    // ================================
 
    public static void unload() {
 
        extentTest.remove();
    }
}