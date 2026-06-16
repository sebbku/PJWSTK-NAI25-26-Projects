import java.util.List;
import java.util.StringJoiner;

public class KNNManager {

    private final IrisClassifier classifier;
    private final Loader testLoader;
    private final int paramsCount;

    public KNNManager(String trainPath, String testPath, int k) {
        if (k <= 0) {
            throw new IllegalArgumentException("Parametr k musi byc wiekszy od 0. ");
        }

        Loader trainLoader = new Loader();
        trainLoader.loadData(trainPath);
        List<Iris> trainData = trainLoader.getIrisList();

        if (trainData.isEmpty()) {
            throw new IllegalStateException("Plik treningowy jest pusty! ");
        }

        if (k > trainData.size()) {
            throw new IllegalArgumentException(
                    "k (" + k + ") nie moze byc wieksze niz liczba probek treningowych (" + trainData.size() + ")"
            );
        }

        this.paramsCount = trainData.getFirst().params.length;

        this.testLoader = new Loader();
        this.testLoader.loadData(testPath);

        this.classifier = new IrisClassifier(k, trainData);
    }

    public void printAccuracy() {
        List<Iris> testData = testLoader.getIrisList();
        int correct = 0;

        for (int i = 0; i < testData.size(); i++) {
            Iris iIris = testData.get(i);

            String predicted = classifier.classify(iIris.params);
            String expected = iIris.irisClassificator;

            if (predicted.equals(expected)) {
                correct++;
            } else {
                int row = i + 1;
                System.out.println(
                        "Blad w wierszu " + row +
                                ": Atrybuty: " + formatParams(iIris.params) +
                                " | Oczekiwano: " + expected +
                                " | Zaklasyfikowano: " + predicted);
            }
        }

        System.out.println("\n----PODSUMOWANIE----");
        System.out.println("Prawidlowo: " + correct + "/" + testData.size());
        System.out.printf("Dokladnosc: %.2f%%\n", 100.0 * correct / testData.size());
    }

    public String classifyVector(double[] vector) {
        if (vector.length != paramsCount) {
            throw new IllegalArgumentException(
                    "Nieprawidlowa liczba atrybutow! Oczekiwano " + paramsCount + ", otrzymano " + vector.length
            );
        }
        return classifier.classify(vector);
    }

    public void printTestData() {
        List<Iris> testData = testLoader.getIrisList();
        for (int i = 0; i < testData.size(); i++) {
            Iris iris = testData.get(i);
            System.out.println(
                            "Wiersz " + (i + 1) + ": " +
                            formatParams(iris.params) +
                            " >> " + iris.irisClassificator
            );
        }
    }

    private String formatParams (double[] params) {
        StringJoiner sj = new StringJoiner(" ", "[", "]");
        for (double p : params) {
            sj.add(String.format("%.1f", p));
        }
        return sj.toString();
    }

    public int getParamsCount() {
        return paramsCount;
    }

}