package framework.service;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import java.io.File;

public class ExtentAttachmentUtil {

    public static void attachImage(

            ExtentTest test,
            String imagePath,
            String title) throws Exception {

        File imageFile = new File(imagePath);

        if (!imageFile.exists()) {

            test.info(title + " not found : " + imagePath);
            return;
        }

        test.info(

                title,
                MediaEntityBuilder
                        .createScreenCaptureFromPath(
                                getRelativeReportPath(imageFile))
                        .build());
    }

    // =====================================
    // CONVERT ABSOLUTE PATH TO REPORT PATH
    // =====================================

    private static String getRelativeReportPath(File imageFile) {

        String platform =
                System.getProperty("platform", "android").toLowerCase();

        String reportRoot =
                new File(
                        System.getProperty("user.dir")
                                + "/reports/"
                                + platform)
                        .getAbsolutePath();

        String absolutePath =
                imageFile.getAbsolutePath();

        if (absolutePath.startsWith(reportRoot)) {

            return absolutePath
                    .substring(reportRoot.length() + 1)
                    .replace("\\", "/");
        }

        // fallback
        return imageFile.getName();
    }

    private ExtentAttachmentUtil() {
    }
}