import java.util.List;
import java.util.StringJoiner;

public class PerceptronManager {
    private final Perceptron perceptron;
    private final int paramsCount;
    private final List<Iris> testData;

    private final String targetClass = "Iris-versicolor";

    public PerceptronManager(String trainingFile, String testFile) {
        Loader loader = new Loader();
        List<Iris> trainingData = loader.loadData(trainingFile);
        this.testData = loader.loadData(testFile);

        if (trainingData.isEmpty()) {
            throw new IllegalStateException("Plik treningowy jest pusty! ");
        }

        this.paramsCount = trainingData.getFirst().params.length;

        this.perceptron = new Perceptron(paramsCount, 0.0150);

        trainPerceptron(trainingData);
    }

    private void trainPerceptron(List<Iris> trainingData) {
        perceptron.train(trainingData, targetClass, 300);
    }

    public String classifyVector(double[] vector) {
        int result = perceptron.classify(vector);
        return result == 1 ? targetClass : "Inna";
    }

    public void printAccuracy() {
        int correct = 0;

        for (Iris iris : testData) {
            String predicted = classifyVector(iris.params);

            boolean isCorrect;
            if (iris.irisClassificator.equals(targetClass)) {
                isCorrect = predicted.equals(targetClass);
            } else {
                isCorrect = predicted.equals("Inna");
            }

            System.out.printf("%s. %s | Oczekiwano: %s | Zaklasyfikowano: %s | %s\n",
                    1 + testData.indexOf(iris),
                    formatParams(iris.params),
                    iris.irisClassificator,
                    predicted,
                    isCorrect ? "POPRAWNE" : "BLEDNE");

            if (isCorrect) correct++;
        }

        System.out.printf("\n----PODSUMOWANIE----\nPrawidlowo: %d/%d\n", correct, testData.size());
        System.out.printf("Dokładnosc: %.2f%%\n", 100.0 * correct / testData.size());
    }

    private String formatParams(double[] params) {
        StringJoiner sj = new StringJoiner(" ", "[", "]");
        for (double p : params) {
            sj.add(String.format("%.1f", p));
        }
        return sj.toString();
    }
}