package framework.model;

public class VisualResult {

    private final String baselinePath;

    private final String actualPath;

    private final String croppedActualPath;

    private final String comparisonBaselinePath;

    private final String diffPath;

    private final double mismatchPercentage;

    public VisualResult(
            String baselinePath,
            String actualPath,
            String croppedActualPath,
            String comparisonBaselinePath,
            String diffPath,
            double mismatchPercentage) {

        this.baselinePath = baselinePath;

        this.actualPath = actualPath;

        this.croppedActualPath = croppedActualPath;

        this.comparisonBaselinePath = comparisonBaselinePath;

        this.diffPath = diffPath;

        this.mismatchPercentage = mismatchPercentage;
    }

    public String getBaselinePath() {
        return baselinePath;
    }

    public String getActualPath() {
        return actualPath;
    }

    public String getCroppedActualPath() {
        return croppedActualPath;
    }

    public String getComparisonBaselinePath() {

        return comparisonBaselinePath;
    }

    public String getDiffPath() {
        return diffPath;
    }

    public double getMismatchPercentage() {
        return mismatchPercentage;
    }
}
