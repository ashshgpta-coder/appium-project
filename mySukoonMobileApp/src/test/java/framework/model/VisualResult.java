package framework.model;

public class VisualResult {

    private final String baselinePath;

    private final String actualPath;

    private final String croppedPath;

    private final String normalizedPath;

    private final String diffPath;

    private final double mismatchPercentage;

    public VisualResult(
            String baselinePath,
            String actualPath,
            String croppedPath,
            String normalizedPath,
            String diffPath,
            double mismatchPercentage) {

        this.baselinePath = baselinePath;

        this.actualPath = actualPath;

        this.croppedPath = croppedPath;

        this.normalizedPath = normalizedPath;

        this.diffPath = diffPath;

        this.mismatchPercentage = mismatchPercentage;
    }

    public String getBaselinePath() {
        return baselinePath;
    }

    public String getActualPath() {
        return actualPath;
    }

    public String getCroppedPath() {
        return croppedPath;
    }

    public String getNormalizedPath() {
        return normalizedPath;
    }

    public String getDiffPath() {
        return diffPath;
    }

    public double getMismatchPercentage() {
        return mismatchPercentage;
    }
}