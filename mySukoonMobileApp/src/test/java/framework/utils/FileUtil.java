package framework.utils;
 
import java.nio.file.Files;
import java.nio.file.Path;
 
public class FileUtil {
 
    public static void ensureParentDirectory(
            String filePath
    ) throws Exception {
 
        Path path = Path.of(filePath);
 
        if (path.getParent() != null) {
 
            Files.createDirectories(
                    path.getParent()
            );
        }
    }
 
    private FileUtil() {
    }
}