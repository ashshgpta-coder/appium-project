package framework.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ContentUtils {

    private static JsonNode contentData;
    private static final String CONTENT_FILE = "data/sukoon-content.json";
    private static final ObjectMapper objectMapper = new ObjectMapper();

    static {
        loadContent();
    }

    private static void loadContent() {
        try {
            InputStream inputStream = ContentUtils.class
                    .getClassLoader()
                    .getResourceAsStream(CONTENT_FILE);
            
            if (inputStream != null) {
                contentData = objectMapper.readTree(inputStream);
            } else {
                throw new RuntimeException("Content file not found: " + CONTENT_FILE);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to load content data", e);
        }
    }

    public static String getContent(String path) {
        try {
            String[] pathParts = path.split("\\.");
            JsonNode node = contentData;
            
            for (String part : pathParts) {
                node = node.get(part);
                if (node == null) {
                    throw new RuntimeException("Content not found for path: " + path);
                }
            }
            
            return node.asText();
        } catch (Exception e) {
            throw new RuntimeException("Failed to get content for path: " + path, e);
        }
    }

    public static int getContentAsInt(String path) {
        try {
            String[] pathParts = path.split("\\.");
            JsonNode node = contentData;
            
            for (String part : pathParts) {
                node = node.get(part);
                if (node == null) {
                    throw new RuntimeException("Content not found for path: " + path);
                }
            }
            
            return node.asInt();
        } catch (Exception e) {
            throw new RuntimeException("Failed to get content as int for path: " + path, e);
        }
    }

    public static List<String> getContentAsList(String path) {
        try {
            String[] pathParts = path.split("\\.");
            JsonNode node = contentData;
            
            for (String part : pathParts) {
                node = node.get(part);
                if (node == null) {
                    throw new RuntimeException("Content not found for path: " + path);
                }
            }
            
            List<String> result = new ArrayList<>();
            if (node.isArray()) {
                for (JsonNode item : node) {
                    result.add(item.asText());
                }
            }
            
            return result;
        } catch (Exception e) {
            throw new RuntimeException("Failed to get content as list for path: " + path, e);
        }
    }

    // Convenience methods for common content paths
    public static String getWelcomeContent(String key) {
        return getContent("welcome." + key);
    }

    public static String getHomeContent(String key) {
        return getContent("home." + key);
    }

    public static String getInsuranceContent(String key) {
        return getContent("insurance." + key);
    }

    public static String getValidationMessage(String key) {
        return getContent("validation.messages." + key);
    }

    public static List<String> getInsuranceTilesList() {
        return getContentAsList("insurance.tilesList");
    }

    public static int getExpectedQuickLinksCount() {
        return getContentAsInt("home.expectedQuickLinksCount");
    }

    public static int getExpectedTilesCount() {
        return getContentAsInt("insurance.expectedTilesCount");
    }
}