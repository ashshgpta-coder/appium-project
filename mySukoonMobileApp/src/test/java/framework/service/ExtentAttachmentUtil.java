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

                        test.info(
                                        title + " not found : " + imagePath);

                        return;
                }

                //String absolutePath = imageFile.getAbsolutePath();
                //test.info(title, MediaEntityBuilder.createScreenCaptureFromPath(absolutePath, title).build());
                String relativePath = "screenshots/" + new File(imagePath).getName();
                test.info(title, MediaEntityBuilder.createScreenCaptureFromPath(relativePath, title).build());

        }

        private ExtentAttachmentUtil() {
        }
}
