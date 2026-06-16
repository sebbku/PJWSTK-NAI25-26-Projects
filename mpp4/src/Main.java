import Data.DataLoader;
import Data.Observation;

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        List<Observation> trainData = DataLoader.load("src/Data/iris_training.txt");
        List<Observation> testData  = DataLoader.load("src/Data/iris_test.txt");

        NaiveBayes nb = new NaiveBayes(trainData);
        nb.calculateClassProbabilities();
        nb.calculateUniqueAttributes();

        Map<String, Map<String, Integer>> confusionMatrix = new TreeMap<>();
        for (String row : nb.getUniqueClasses()) {
            confusionMatrix.put(row, new TreeMap<>());
            for (String col : nb.getUniqueClasses()) {
                confusionMatrix.get(row).put(col, 0);
            }
        }

        int correctCount = 0;

        for (int i = 0; i < testData.size(); i++) {
            Observation obs = testData.get(i);
            String actual = obs.label();

            System.out.println((i + 1) + ". Actual: " + actual);

            String prediction = nb.predict(obs);

            System.out.print("\nPredicted: " + prediction);

            if (prediction.equals(actual)) {
                System.out.println(" | OK");
            } else {
                System.out.println(" | ERROR");
            }

            Map<String, Integer> rowMap = confusionMatrix.get(actual);
            rowMap.put(prediction, rowMap.get(prediction) + 1);

            if (prediction.equals(actual)) {
                correctCount++;
            }
        }

        System.out.println("-----------------------");

        double accuracy = ((double) correctCount / testData.size()) * 100;
        System.out.println("Accuracy: " + accuracy + "% (" + correctCount + "/" + testData.size() + ")");

        printConfusionMatrix(confusionMatrix, nb.getUniqueClasses());

        handleUserInterface(nb);
    }

    private static void printConfusionMatrix(Map<String, Map<String, Integer>> matrix, Set<String> classes) {
        System.out.println("\nConfusion Matrix:");

        System.out.print("Actual \\ Pred\t\t");
        for (String s : classes) {
            System.out.print("| " + s + "\t");
        }
        System.out.println();

        System.out.println("----------------------------------------------------------------------------");

        for (String actual : classes) {
            System.out.print(actual + "\t\t");

            for (String predicted : classes) {
                int count = matrix.get(actual).get(predicted);
                System.out.print("| " + count + "\t\t");
            }
            System.out.println();
        }
    }

    private static void handleUserInterface(NaiveBayes nb) {
        Scanner scanner = new Scanner(System.in);
        int expectedSize = nb.getTrainingData().getFirst().attributes().length;

        while (true) {
            System.out.print("\nEnter vector: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("q"))
                break;
            if (input.isEmpty())
                continue;

            try {
                String[] parts = input.split("\\s+");

                if (parts.length != expectedSize) {
                    System.out.println("Expected: " + expectedSize + ", Provided: " + parts.length);
                    continue;
                }

                double[] features = new double[parts.length];
                for (int i = 0; i < parts.length; i++) {
                    features[i] = Double.parseDouble(parts[i].replace(",", "."));
                }

                String result = nb.predict(new Observation(features, null));
                System.out.println("\nClassified as: " + result);

            } catch (NumberFormatException e) {
                System.out.println("Error " + e.getMessage());
            }
        }
    }
}