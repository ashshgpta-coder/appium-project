package framework.utils;
 
import framework.config.VisualConfig;
 
import java.io.BufferedReader;
import java.io.InputStreamReader;
 
public class VisualComparisonUtil {
 
    public static double compare(
            String baselinePath,
            String actualPath,
            String diffPath
    ) throws Exception {
 
        FileUtil.ensureParentDirectory(diffPath);
 
        ProcessBuilder builder =
                new ProcessBuilder(
                        "node",
                        VisualConfig.NODE_SCRIPT_PATH,
                        baselinePath,
                        actualPath,
                        diffPath
                );
 
        builder.redirectErrorStream(true);
 
        Process process =
                builder.start();
 
        StringBuilder outputBuilder =
                new StringBuilder();
 
        try (
                BufferedReader reader =
                        new BufferedReader(
                                new InputStreamReader(
                                        process.getInputStream()
                                )
                        )
        ) {
 
            String line;
 
            while ((line = reader.readLine()) != null) {
 
                outputBuilder
                        .append(line)
                        .append("\n");
            }
        }
 
        int exitCode =
                process.waitFor();
 
        String output =
                outputBuilder
                        .toString()
                        .trim();
 
        if (
                exitCode != 0
                        || output.isBlank()
        ) {
 
            throw new RuntimeException(
                    "Visual comparison failed. Output: "
                            + output
                            + ", Exit code: "
                            + exitCode
            );
        }
 
        try {
 
            return Double.parseDouble(output);
 
        } catch (Exception e) {
 
            throw new RuntimeException(
                    "Unable to parse mismatch percentage. Output: "
                            + output
            );
        }
    }
 
    private VisualComparisonUtil() {
    }
}