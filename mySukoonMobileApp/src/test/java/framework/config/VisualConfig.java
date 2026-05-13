package framework.config;

public class VisualConfig {

        public static final String VISUAL_ROOT = "src/test/resources/visual";

        public static final String BASELINE_DIR = VISUAL_ROOT + "/baseline";

        public static final String ACTUAL_DIR = VISUAL_ROOT + "/actual";

        public static final String CROPPED_DIR = VISUAL_ROOT + "/cropped";

        public static final String NORMALIZED_DIR = VISUAL_ROOT + "/normalized";

        public static final String DIFF_DIR = VISUAL_ROOT + "/diff";

        public static final String NODE_SCRIPT_PATH = "visual/scripts/compare.js";

        // figma | runtime
        public static final String VISUAL_MODE = "figma";

        // Default framework thresholds
        public static final double REVIEW_THRESHOLD = 2.5;

        public static final double FAIL_THRESHOLD = 7.5;

        // Android
        public static final int TOP_CROP_ANDROID = 85;

        public static final int BOTTOM_CROP_ANDROID = 40;

        // iOS
        public static final int TOP_CROP_IOS = 100;

        public static final int BOTTOM_CROP_IOS = 10;

        private VisualConfig() {
        }
}
