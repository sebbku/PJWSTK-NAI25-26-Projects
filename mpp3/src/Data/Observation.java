package Data;

public class Observation {
    private final double[] frequencies;
    private final String languageLabel;
    private final String fileName;

    public Observation(double[] frequencies, String languageLabel, String fileName) {
        this.frequencies = frequencies;
        this.languageLabel = languageLabel;
        this.fileName = fileName;
    }

    public double[] getFrequencies() {
        return frequencies;
    }
    public String getLanguageLabel() {
        return languageLabel;
    }
    public String getFileName()
    { return fileName;
    }
}