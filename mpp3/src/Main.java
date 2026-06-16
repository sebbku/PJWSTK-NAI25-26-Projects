import Data.DataLoader;
import Data.Observation;
import Perceptron.Perceptron;
import java.util.*;

public class Main {
    static final double LEARNING_RATE = 0.19;
    static final int EPOCHS = 300;

    public static void main(String[] args) {
        DataLoader loader = new DataLoader();

        String trainPath = "src/Data/Training";
        String testPath = "src/Data/Test";

        List<String> languages = loader.getLanguages(trainPath);

        List<Observation> trainData = loader.loadData(trainPath);
        List<Observation> testData = loader.loadData(testPath);

        List<Perceptron> network = new ArrayList<>();
        for (String lang : languages) {
            network.add(new Perceptron(26, lang, LEARNING_RATE));
        }

        System.out.println("Wykryte jezyki: " + languages);
        boolean anyErrorInEpoch;

        for (int e = 0; e < EPOCHS; e++) {
            Collections.shuffle(trainData);
            anyErrorInEpoch = false;

            for (Observation obs : trainData) {
                double[] x = obs.getFrequencies();

                for (Perceptron p : network) {
                    int d = obs.getLanguageLabel().equals(p.getTargetLanguage()) ? 1 : 0;

                    int y = p.descreteActivationFunc(p.calculateNet(x));

                    if (y != d) {
                        anyErrorInEpoch = true;
                    }

                    p.train(x, d);
                }
            }
            if (!anyErrorInEpoch) {
                System.out.println("Kryterium stopu osiagniete w epoce: " + (e + 1));
                break;
            }
        }

        int correct = 0;
        for (Observation obs : testData) {
            String prediction = classify(network, obs.getFrequencies());
            if (prediction.equals(obs.getLanguageLabel())) {
                correct++;
            } else {
                System.out.println("Blad: " + obs.getFileName() + " [" + obs.getLanguageLabel() + "], zaklasyfikowano:  " + prediction);
            }
        }

        double acc = (double) correct / testData.size() * 100;
        System.out.printf("\nWynik: %d/%d (%.2f%%)\n", correct, testData.size(), acc);

        classifyUsersInput(network, loader);
    }

    private static String classify(List<Perceptron> network, double[] x) {
        if (network.isEmpty())
            return null;

        Perceptron bestPerceptron = network.getFirst();
        double maxNet = bestPerceptron.calculateNet(x);
        String winner = bestPerceptron.getTargetLanguage();

        for (int i = 1; i < network.size(); i++) {
            Perceptron p = network.get(i);
            double currentNet = p.calculateNet(x);

            if (currentNet > maxNet) {
                maxNet = currentNet;
                winner = p.getTargetLanguage();
            }
        }
        return winner;
    }


    private static void classifyUsersInput(List<Perceptron> network, DataLoader loader) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("\nWpisz tekst (lub EXIT): ");
            String input = sc.nextLine();
            if (input.equals("EXIT"))
                break;
            double[] freqs = loader.normalizeVector(input);
            System.out.println("Rozpoznany jezyk: " + classify(network, freqs));
        }
        sc.close();
    }
}