package Perceptron;

public class Perceptron {
    private final double[] weights;
    private double bias;
    private final double learningRate;
    private final String targetLanguage;

    public Perceptron(int inputSize, String targetLanguage, double lr) {
        this.weights = new double[inputSize];
        this.learningRate = lr;
        this.targetLanguage = targetLanguage;

        for (int i = 0; i < inputSize; i++) {
            this.weights[i] = Math.random() * 0.0015 - 0.0005;
        }
        this.bias = Math.random() * 0.0015 - 0.0005;
    }

    public double calculateNet(double[] x) {
        double net = bias;
        for (int i = 0; i < weights.length; i++) {
            net += weights[i] * x[i];
        }
        return net;
    }

    public int descreteActivationFunc(double net) {
        return net >= 0 ? 1 : 0;
    }

    public void train(double[] x, int d) {
        int y = descreteActivationFunc(calculateNet(x));

        int error = d - y;

        if (error != 0) {
            for (int i = 0; i < weights.length; i++) {
                weights[i] += learningRate * error * x[i];
            }
            bias += learningRate * error;
        }
    }

    public String getTargetLanguage() { return targetLanguage; }
}