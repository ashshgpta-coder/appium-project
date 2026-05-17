package framework.service;

import framework.config.ConfigManager;
import framework.config.VisualConfig;
import framework.model.BaselineType;

import java.io.File;

public class VisualBaselineResolver {

    public static String resolve(
            BaselineType baselineType,
            String... baselineNames) {

        validateArguments(baselineNames);

        String platform = ConfigManager
                .getPlatform()
                .toLowerCase();

        String baselineName;

        // Single file mode

        if (baselineNames.length == 1) {

            baselineName = baselineNames[0];

        }

        // Two file mode

        else {

            baselineName = platform.equals("android")
                    ? baselineNames[0]
                    : baselineNames[1];
        }

        if (baselineName == null
                || baselineName.isBlank()) {

            throw new RuntimeException(
                    "Baseline name cannot be empty");
        }

        String modeFolder = baselineType == BaselineType.REAL
                ? "real"
                : "figma";

        return VisualConfig.BASELINE_DIR
                + "/"
                + platform
                + "/"
                + modeFolder
                + "/"
                + baselineName
                + ".png";
    }

    public static String resolveBaselineName(
            String... baselineNames) {

        validateArguments(baselineNames);

        String platform = ConfigManager
                .getPlatform()
                .toLowerCase();

        if (baselineNames.length == 1) {

            return baselineNames[0];
        }

        return platform.equals("android")
                ? baselineNames[0]
                : baselineNames[1];
    }

    private static void validateArguments(
            String... baselineNames) {

        if (baselineNames == null
                || baselineNames.length == 0) {

            throw new RuntimeException(
                    "At least one baseline name is required");
        }

        if (baselineNames.length > 2) {

            throw new RuntimeException(
                    "Maximum two baseline names supported");
        }
    }

    public static void validateBaselineExists(
            String baselinePath) {

        File file = new File(baselinePath);

        if (!file.exists()) {

            throw new RuntimeException(
                    "Baseline image not found : "
                            + baselinePath);
        }
    }

    private VisualBaselineResolver() {
    }
}
