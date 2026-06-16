package Data;

public class Observation {
    private double[] features;
    private String label;
    private int clusterIndex;

    public Observation(double[] features, String label) {
        this.features = features;
        this.label = label;
        this.clusterIndex = -1;
    }

    public double[] getFeatures() {
        return features;
    }

    public String getLabel() {
        return label;
    }

    public int getClusterIndex() {
        return clusterIndex;
    }

    public void setClusterIndex(int clusterIndex) {
        this.clusterIndex = clusterIndex;
    }
}