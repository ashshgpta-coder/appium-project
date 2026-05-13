package framework.utils;
 
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
 
public class LoggerUtils {
 
    private LoggerUtils() {
    }
 
    // ================================
    // GET LOGGER
    // ================================
 
    public static Logger getLogger(Class<?> className) {
 
        return LogManager.getLogger(className);
    }
}