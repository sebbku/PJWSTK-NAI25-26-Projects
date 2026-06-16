import java.util.*;

class IrisClassifier {
    private final double EPSILON = 0.0000001;
    private final int k;
    private final List<Iris> trainingData;

    IrisClassifier(int k, List<Iris> trainingData) {
        this.k = k;
        this.trainingData = trainingData;
    }

    String classify(double[] vecsToClassify) {

        class DistanceResult {
            final double distance;
            final String classificator;

            DistanceResult(double distance, String className) {
                this.distance = distance;
                this.classificator = className;
            }
        }

        List<DistanceResult> distances = new ArrayList<>();

        for (Iris iris : trainingData) {
            double d = EuclideanDistance(vecsToClassify, iris.params);
            distances.add(new DistanceResult(d, iris.irisClassificator));
        }

        distances.sort(Comparator.comparingDouble(dr -> dr.distance));

        Map<String, Double> voteCount = new HashMap<>();

        for (int i = 0; i < k; i++) {
            DistanceResult dr = distances.get(i);
            double weight = 1 / (dr.distance + EPSILON);

            voteCount.put(dr.classificator, voteCount.getOrDefault(dr.classificator, weight));
        }

        return Collections.max(voteCount.entrySet(), Map.Entry.comparingByValue()).getKey();
    }

    private double EuclideanDistance(double[] a, double[] b) {
        double sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += Math.pow(a[i] - b[i], 2);
        }
        return Math.sqrt(sum);
    }
}