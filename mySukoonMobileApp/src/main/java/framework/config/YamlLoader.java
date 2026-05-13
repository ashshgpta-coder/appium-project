package framework.config;
import org.yaml.snakeyaml.Yaml;
import java.io.InputStream;
import java.util.Map;

public class YamlLoader {

    private static Map<String, Object> yamlData;
    
    private YamlLoader() {
    }

    public static Map<String, Object> getYamlData() {

        if (yamlData == null) {
            loadYaml();
        }

        return yamlData;
    }

    public static Map<String, Object> loadYamlFile(String fileName) {
        try {
            Yaml yaml = new Yaml();
            
            InputStream inputStream = YamlLoader.class
                    .getClassLoader()
                    .getResourceAsStream(fileName);

            if (inputStream == null) {
                throw new RuntimeException(fileName + " not found in resources");
            }

            return yaml.load(inputStream);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load YAML: " + fileName, e);
        }
    }

    private static void loadYaml() {

        try {
            Yaml yaml = new Yaml();

            InputStream inputStream = YamlLoader.class
                    .getClassLoader()
                    .getResourceAsStream("config/bsdevices.yaml");

            if (inputStream == null) {
                throw new RuntimeException("bsdevices.yaml not found in resources/config");
            }

            yamlData = yaml.load(inputStream);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load YAML", e);
        }
    }
}