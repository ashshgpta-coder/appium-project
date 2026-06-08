package framework.utils;
 
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
 
import java.io.InputStream;
 
public final class DataReader {
 
    private static final String BASE_PATH =
            "testData/";
 
    private static final ObjectMapper OBJECT_MAPPER =
            new ObjectMapper();
 
    private DataReader() {
    }
 
    public static String get(
            String fileName,
            String path
    ) {
 
        return getNode(
                fileName,
                path
        ).asText();
    }
 
    public static int getInt(
            String fileName,
            String path
    ) {
 
        return getNode(
                fileName,
                path
        ).asInt();
    }
 
    public static boolean getBoolean(
            String fileName,
            String path
    ) {
 
        return getNode(
                fileName,
                path
        ).asBoolean();
    }
 
    private static JsonNode getNode(
            String fileName,
            String path
    ) {
 
        try {
 
            InputStream inputStream =
                    DataReader.class
                            .getClassLoader()
                            .getResourceAsStream(
                                    BASE_PATH + fileName
                            );
 
            if (inputStream == null) {
 
                throw new RuntimeException(
                        "Test data file not found: "
                                + BASE_PATH
                                + fileName
                );
            }
 
            JsonNode currentNode =
                    OBJECT_MAPPER.readTree(
                            inputStream
                    );
 
            String[] pathParts =
                    path.split("\\.");
 
            for (String part : pathParts) {
 
                currentNode =
                        currentNode.get(part);
 
                if (currentNode == null) {
 
                    throw new RuntimeException(
                            "Path not found: "
                                    + path
                                    + " in file: "
                                    + fileName
                    );
                }
            }
 
            return currentNode;
 
        } catch (Exception e) {
 
            throw new RuntimeException(
                    "Unable to read test data from file: "
                            + fileName,
                    e
            );
        }
    }
}