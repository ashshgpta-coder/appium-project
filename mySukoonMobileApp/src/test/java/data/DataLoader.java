package data;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Map;

public class DataLoader {

    @SuppressWarnings("unchecked")
    public static Object get(String fileName, String key) {
        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream is = DataLoader.class
                    .getClassLoader()
                    .getResourceAsStream("data/" + fileName);

            Map<String, Object> data = mapper.readValue(is, Map.class);

            return data.get(key);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load data from " + fileName, e);
        }
    }
}