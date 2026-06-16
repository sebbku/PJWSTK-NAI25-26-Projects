import java.util.Arrays;
import java.util.List;

public class Perceptron {
    private double[] weightsVec;
    private final double learningRate;

    public Perceptron(int inputSize, double learningRate) {
        this.learningRate = learningRate;
        this.weightsVec = new double[inputSize + 1];

        Arrays.fill(weightsVec, 0.015);
    }

    private int activationFun(double sum) {
        return sum >= 0 ? 1 : 0;
    }

    public void train(List<Iris> trainingData, String targetClass, int epochs) {
        for (int epoch = 0; epoch < epochs; epoch++) {
            for (Iris iris : trainingData) {

                double[] inputsVec = iris.params;
                int d = iris.irisClassificator.equals(targetClass) ? 1 : 0;

                double weightedSum = 0.0;
                for (int j = 0; j < inputsVec.length; j++) {
                    weightedSum += weightsVec[j] * inputsVec[j];
                }

                int tetha = weightsVec.length - 1;
                weightedSum += weightsVec[tetha] * -1.0;

                int output = activationFun(weightedSum);
                int error = d - output;

                if (error != 0) {
                    for (int j = 0; j < inputsVec.length; j++) {
                        weightsVec[j] += learningRate * error * inputsVec[j];
                    }

                    if (error == 1) {
                        weightsVec[tetha] -= learningRate;
                    }
                    else if (error == -1) {
                        weightsVec[tetha] += learningRate;
                    }
                }
            }
        }
    }

    public int classify(double[] input) {
        if (input.length != weightsVec.length - 1) {
            throw new IllegalArgumentException("Niewlasciwy wymiar wektora, podano: " + input.length + ", oczekiwano: " + (weightsVec.length - 1));
        }

        double sum = 0.0;
        for (int i = 0; i < input.length; i++) {
            sum += weightsVec[i] * input[i];
        }

        sum += weightsVec[weightsVec.length - 1] * -1.0;
        return activationFun(sum);
    }
}