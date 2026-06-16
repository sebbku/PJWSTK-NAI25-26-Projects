import Data.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class KMeans {
    private final List<Observation> observations;
    private final int k;
    private double[][] centroids;
    private final int n;

    public KMeans(List<Observation> observations, int k) {
        this.observations = observations;
        this.k = k;
        this.n = observations.getFirst().getFeatures().length;
        this.centroids = new double[k][n];

        Random rand = new Random();
        for (Observation obs : observations) {
            obs.setClusterIndex(rand.nextInt(k));
        }
        updateCentroids();
    }

    public void run() {
        boolean changed = true;
        int i = 0;

        while (changed) {
            changed = assignClusters();
            updateCentroids();
            i++;

            System.out.println("\nIteracja " + i + ":");
            for (int cluster = 0; cluster < k; cluster++) {
                System.out.printf("\tKlaster%d | suma kwadratów odległości: %.4f%n", cluster, squareSumOfCluster(cluster));
            }
            System.out.printf("\tŁączna suma kwadratów odległości: %.4f%n", totalSquareSumOfClusters());
        }
    }

    private double distance(double[] a, double[] b) {
        double sum = 0.0;
        for (int i = 0; i < a.length; i++) {
            double diff = a[i] - b[i];
            sum += diff * diff;
        }
        return Math.sqrt(sum);
    }

    private double squareSumOfCluster(int clusterIndex) {
        double sum = 0;
        for (Observation obs : observations) {
            if (obs.getClusterIndex() == clusterIndex) {
                double dist = distance(obs.getFeatures(), centroids[clusterIndex]);
                sum += dist * dist;
            }
        }
        return sum;
    }

    private double totalSquareSumOfClusters() {
        double sum = 0;
        for (int i = 0; i < k; i++) {
            sum += squareSumOfCluster(i);
        }
        return sum;
    }

    private void updateCentroids() {
        double[][] newCentroids = new double[k][n];
        int[] counts = new int[k];

        for (Observation obs : observations) {
            int cIndex = obs.getClusterIndex();
            counts[cIndex]++;
            for (int j = 0; j < n; j++) {
                newCentroids[cIndex][j] += obs.getFeatures()[j];
            }
        }

        for (int i = 0; i < k; i++) {
            if (counts[i] > 0) {
                for (int j = 0; j < n; j++) {
                    newCentroids[i][j] /= counts[i];
                }
                centroids[i] = newCentroids[i];
            }
        }
    }

    private boolean assignClusters() {
        boolean changed = false;
        for (Observation obs : observations) {
            double minDist = Double.MAX_VALUE;
            int nearest = 0;

            for (int i = 0; i < k; i++) {
                double dist = distance(obs.getFeatures(), centroids[i]);
                if (dist < minDist) {
                    minDist = dist;
                    nearest = i;
                }
            }

            if (obs.getClusterIndex() != nearest) {
                obs.setClusterIndex(nearest);
                changed = true;
            }
        }
        return changed;
    }

    public void printInfo() {
        System.out.println("\n=================================================");
        for (int i = 0; i < k; i++) {
            int clusterIndex = i;
            List<Observation> currentCluster = observations.stream()
                    .filter(o -> o.getClusterIndex() == clusterIndex)
                    .toList();

            System.out.println("\nKLASTER NR " + i + " (ilość punktów: " + currentCluster.size() + ")");

            if (currentCluster.isEmpty()) {
                System.out.println("\tPusty klaster.");
                continue;
            }

            Map<String, Integer> labelCounts = new HashMap<>();
            for (Observation obs : currentCluster) {
                labelCounts.merge(obs.getLabel(), 1, Integer::sum);
            }

            labelCounts.forEach(
                    (label, count) -> {
                double percentage = (double) count / currentCluster.size() * 100;
                System.out.printf("\t- %s: %d (%.2f%%)%n", label, count, percentage);
            });

            double entropy = 0.0;
            for (int count : labelCounts.values()) {
                double p = (double) count / currentCluster.size();
                    entropy -= p * (Math.log(p) / Math.log(2));
            }
            System.out.printf("\tEntropia klastra: %.4f%n", entropy);
        }
    }
}