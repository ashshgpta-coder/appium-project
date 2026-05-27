package framework.media;

import framework.config.ConfigManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BrowserStackMediaUploader {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    BrowserStackMediaUploader.class);

    private static final String UPLOAD_URL =
            "https://api-cloud.browserstack.com/app-automate/upload-media";

    private BrowserStackMediaUploader() {
        // Utility class
    }

    public static String uploadMedia(
            String relativeFilePath) {

        try {

            logger.info(
                    "Starting BrowserStack media upload");

            File file = new File(
                    "src/test/resources/testdata/"
                            + relativeFilePath);

            if (!file.exists()) {

                throw new RuntimeException(
                        "Media file not found : "
                                + file.getAbsolutePath());
            }

            logger.info(
                    "Uploading media file : {}",
                    file.getAbsolutePath());

            String boundary =
                    "Boundary-"
                            + UUID.randomUUID();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(UPLOAD_URL))
                    .header(
                            "Authorization",
                            buildBasicAuth())
                    .header(
                            "Content-Type",
                            "multipart/form-data; boundary="
                                    + boundary)
                    .POST(HttpRequest.BodyPublishers.ofByteArrays(
                            buildMultipartBody(
                                    file,
                                    boundary)))
                    .build();

            HttpClient client =
                    HttpClient.newHttpClient();

            HttpResponse<String> response =
                    client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString());

            logger.info(
                    "BrowserStack upload response status : {}",
                    response.statusCode());

            logger.debug(
                    "BrowserStack upload response body : {}",
                    response.body());

            if (response.statusCode() != 200) {

                throw new RuntimeException(
                        "BrowserStack media upload failed : "
                                + response.body());
            }

            String mediaUrl =
                    extractMediaUrl(response.body());

            logger.info(
                    "BrowserStack media uploaded successfully");

            logger.info(
                    "Media URL : {}",
                    mediaUrl);

            return mediaUrl;

        } catch (Exception e) {

            logger.error(
                    "Failed to upload media to BrowserStack",
                    e);

            throw new RuntimeException(
                    "Failed to upload media to BrowserStack",
                    e);
        }
    }

    private static String buildBasicAuth() {

        String credentials =
                ConfigManager.getBrowserStackUser()
                        + ":"
                        + ConfigManager.getBrowserStackKey();

        return "Basic "
                + java.util.Base64
                .getEncoder()
                .encodeToString(credentials.getBytes());
    }

    private static java.util.List<byte[]> buildMultipartBody(
            File file,
            String boundary)
            throws IOException {

        String lineSeparator = "\r\n";

        String filePartHeader =
                "--"
                        + boundary
                        + lineSeparator
                        + "Content-Disposition: form-data; "
                        + "name=\"file\"; "
                        + "filename=\""
                        + file.getName()
                        + "\""
                        + lineSeparator
                        + "Content-Type: application/octet-stream"
                        + lineSeparator
                        + lineSeparator;

        String customIdPart =
                lineSeparator
                        + "--"
                        + boundary
                        + lineSeparator
                        + "Content-Disposition: form-data; "
                        + "name=\"custom_id\""
                        + lineSeparator
                        + lineSeparator
                        + file.getName()
                        + lineSeparator;

        String endBoundary =
                "--"
                        + boundary
                        + "--"
                        + lineSeparator;

        return java.util.List.of(
                filePartHeader.getBytes(),
                Files.readAllBytes(file.toPath()),
                customIdPart.getBytes(),
                endBoundary.getBytes());
    }

    private static String extractMediaUrl(
            String responseBody) {

        Pattern pattern =
                Pattern.compile(
                        "\"media_url\"\\s*:\\s*\"(.*?)\"");

        Matcher matcher =
                pattern.matcher(responseBody);

        if (matcher.find()) {

            return matcher.group(1);
        }

        throw new RuntimeException(
                "Unable to extract media_url from BrowserStack response");
    }
}
