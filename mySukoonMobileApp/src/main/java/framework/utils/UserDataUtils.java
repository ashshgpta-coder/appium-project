package framework.utils;
 
import framework.config.ConfigManager;
 
import org.json.JSONArray;
import org.json.JSONObject;
 
import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
 
public class UserDataUtils {
 
    private UserDataUtils() {
 
    }
 
    // ============================================
    // SAVE USER
    // ============================================
 
    public static void saveUser(
            String email) {
 
        try {
 
            String environment =
                    ConfigManager.getEnv();
 
            String filePath =
                    "src/test/resources/test-data/"
                    + environment
                    + "/users/users.json";
 
            File file =
                    new File(filePath);
 
            // ============================================
            // CREATE FILE IF NOT EXISTS
            // ============================================
 
            if (!file.exists()) {
 
                file.getParentFile().mkdirs();
 
                FileWriter writer =
                        new FileWriter(file);
 
                writer.write("[]");
 
                writer.close();
            }
 
            // ============================================
            // READ EXISTING JSON
            // ============================================
 
            String content = new String(

                            Files.readAllBytes(

                                            Paths.get(filePath)));

            JSONArray users;

            if (content.trim().isEmpty()) {

                    users = new JSONArray();

            } else {

                    users = new JSONArray(content);
            }
 
            // ============================================
            // CHECK DUPLICATE
            // ============================================
 
            for (int i = 0;
                 i < users.length();
                 i++) {
 
                JSONObject existingUser =
                        users.getJSONObject(i);
 
                if (existingUser.getString("email")
                        .equalsIgnoreCase(email)) {
 
                    System.out.println(
                            "User already exists : "
                            + email);
 
                    return;
                }
            }
 
            // ============================================
            // ADD NEW USER
            // ============================================
 
            JSONObject user = new JSONObject();
 
            user.put(
                    "email",
                    email);
 
            users.put(user);
 
            // ============================================
            // WRITE BACK
            // ============================================
 
            FileWriter writer =
                    new FileWriter(file);
 
            writer.write(
                    users.toString(4));
 
            writer.close();
 
            System.out.println(
                    "User saved successfully : "
                    + email);
 
        } catch (Exception e) {
 
            throw new RuntimeException(
                    "Failed to save user",
                    e);
        }
    }
}