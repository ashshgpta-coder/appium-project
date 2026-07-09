package framework.config;

public class VisualConfig {

    // =====================================
    // ROOT DIRECTORIES
    // =====================================

    private static final String PLATFORM =
            System.getProperty("platform", "android").toLowerCase();

    private static final String REPORT_ROOT =
            System.getProperty("user.dir")
                    + "/reports/"
                    + PLATFORM;

    // =====================================
    // GENERATED VISUAL ARTIFACTS
    // =====================================

    public static final String VISUAL_ROOT =
            REPORT_ROOT + "/visual";

    public static final String ACTUAL_DIR =
            VISUAL_ROOT + "/actual";

    public static final String CROPPED_DIR =
            VISUAL_ROOT + "/cropped";

    public static final String NORMALIZED_DIR =
            VISUAL_ROOT + "/normalized";

    public static final String DIFF_DIR =
            VISUAL_ROOT + "/diff";

    // =====================================
    // APPROVED BASELINES
    // =====================================

    public static final String BASELINE_DIR =
            "src/test/resources/visual/baseline";

    // =====================================
    // NODE COMPARISON SCRIPT
    // =====================================

    public static final String NODE_SCRIPT_PATH =
            "visual/scripts/compare.js";

    // =====================================
    // DEFAULT VISUAL MODE
    // =====================================

    public static final String VISUAL_MODE = "figma";

    // =====================================
    // THRESHOLDS
    // =====================================

    public static final double FIGMA_REVIEW_THRESHOLD = 20.0;

    public static final double REAL_FAIL_THRESHOLD = 0.1;

    // =====================================
    // ACTUAL CROPS
    // =====================================

    // Android

    public static final int ACTUAL_TOP_CROP_ANDROID = 85;

    public static final int ACTUAL_BOTTOM_CROP_ANDROID = 135;

    // iOS

    public static final int ACTUAL_TOP_CROP_IOS = 177;

    public static final int ACTUAL_BOTTOM_CROP_IOS = 28;

    // =====================================
    // BASELINE CROPS
    // =====================================

    // Android

    public static final int BASELINE_TOP_CROP_ANDROID = 72;

    public static final int BASELINE_BOTTOM_CROP_ANDROID = 68;

    // iOS

    public static final int BASELINE_TOP_CROP_IOS = 100;

    public static final int BASELINE_BOTTOM_CROP_IOS = 0;

    private VisualConfig() {
    }
}