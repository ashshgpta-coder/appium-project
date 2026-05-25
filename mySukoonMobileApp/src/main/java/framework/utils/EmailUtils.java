package framework.utils;
import framework.config.ConfigManager;
import java.util.Random;
import java.io.BufferedReader;
import java.io.InputStreamReader;


public class EmailUtils {
 
    private static final String CHARACTERS =
            "abcdefghijklmnopqrstuvwxyz";
 
    private static final Random RANDOM =
            new Random();
 
    private EmailUtils() {
 
    }
 
    // ============================================
    // GENERATE RANDOM EMAIL
    // ============================================
 
    public static String generateRandomEmail() {
 
        String prefix =
                ConfigManager.getYopmailEmailPrefix();
 
        String randomLetters =
                generateRandomLetters(2);
 
        String randomNumbers =
                generateRandomNumbers(3);
 
        String email =
                prefix
                + randomLetters
                + randomNumbers
                + "@yopmail.com";
 
        System.out.println(
                "Generated Email : "
                + email);
 
        return email;
    }
 
    // ============================================
    // RANDOM LETTERS
    // ============================================
 
    private static String generateRandomLetters(
            int length) {
 
        StringBuilder builder =
                new StringBuilder();
 
        for (int i = 0;
             i < length;
             i++) {
 
            builder.append(
 
                    CHARACTERS.charAt(
 
                            RANDOM.nextInt(
                                    CHARACTERS.length())));
        }
 
        return builder.toString();
    }
 
    // ============================================
    // RANDOM NUMBERS
    // ============================================
 
    private static String generateRandomNumbers(
            int length) {
 
        StringBuilder builder =
                new StringBuilder();
 
        for (int i = 0;
             i < length;
             i++) {
 
            builder.append(
                    RANDOM.nextInt(10));
        }
 
        return builder.toString();
    }

    public static String fetchOtp(
            String email) {

        try {

            ProcessBuilder processBuilder = new ProcessBuilder(

                    "node",

                    "visual/scripts/yopmail/yopmail-reader.js",

                    email);

            processBuilder.redirectErrorStream(
                    true);

            Process process = processBuilder.start();

            BufferedReader reader = new BufferedReader(

                    new InputStreamReader(
                            process.getInputStream()));

            String line;

            String otp = null;

            while ((line = reader.readLine()) != null) {

                System.out.println(line);

                if (line.matches("\\d{6}")) {

                    otp = line.trim();
                }
            }

            process.waitFor();

            return otp;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to fetch OTP",
                    e);
        }
    }
}