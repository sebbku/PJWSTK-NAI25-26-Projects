import java.util.*;
import Data.Observation;

public class NaiveBayes {

    private final Map<String, Double> classProbabilities;
    private final List<Observation> trainingData;
    private final Set<String> uniqueClasses;
    private final List<Set<Double>> uniqueAttributes;

    public NaiveBayes(List<Observation> trainingData) {
        this.trainingData = trainingData;
        this.classProbabilities = new HashMap<>();
        this.uniqueClasses = new HashSet<>();
        this.uniqueAttributes = new ArrayList<>();

        for(Observation obs: trainingData) {
            uniqueClasses.add(obs.label());
        }
    }

    public void calculateClassProbabilities() {
        int totalObservations = trainingData.size();

        for (String someClass : uniqueClasses) {
            int count = 0;
            for (Observation obs : trainingData) {
                if (obs.label().equals(someClass)) {
                    count++;
                }
            }
            double probability = (double) count / totalObservations;

            classProbabilities.put(someClass, probability);
        }
    }

    public void calculateUniqueAttributes() {
        int numAttributes = trainingData.getFirst().attributes().length;

        for (int i = 0; i < numAttributes; i++) {
            Set<Double> uniqueValues = new HashSet<>();

            for (Observation obs : trainingData) {
                uniqueValues.add(obs.attributes()[i]);
            }
            uniqueAttributes.add(uniqueValues);
        }
    }

    public String predict(Observation obs) {
        String winner = null;
        double maxProb = -1;

        for(String label : uniqueClasses) {

            double prob = classProbabilities.get(label);
            double totalWithoutSmoothing = 1;

            double[] attributes = obs.attributes();

            for (int i = 0; i < attributes.length; i++) {
                double xi = attributes[i];

                int matches = 0;
                int classCount = 0;

                for (Observation trainObs : trainingData) {
                    if (trainObs.label().equals(label)) {
                        classCount++;
                        if (trainObs.attributes()[i] == xi) {
                            matches++;
                        }
                    }
                }

                double probWithoutSmoothing = (double) matches / classCount;

                double probWithSmoothing = (matches + 1.0) / (classCount + uniqueAttributes.get(i).size());

                totalWithoutSmoothing *= probWithoutSmoothing;

                prob *= probWithSmoothing;
            }

            printPrediction(label, totalWithoutSmoothing, prob);

            if(prob > maxProb) {
                maxProb = prob;
                winner = label;
            }
        }
        return winner;
    }

    private void printPrediction(String label, double totalRaw, double score) {
        System.out.printf("\n          Class: %-15s | Without smoothing: %.10f | With smoothing: %.10f",
                label, totalRaw, score);
    }

    public List<Observation> getTrainingData() {
        return trainingData;
    }
    public Set<String> getUniqueClasses() {
        return uniqueClasses;
    }
}