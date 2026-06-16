package Data;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DataLoader {

    public List<Observation> loadData(String path) {
        List<Observation> observations = new ArrayList<>();
        File root = new File(path);
        File[] folders = root.listFiles(File::isDirectory);

        if (folders == null)
            return observations;

        for (File folder : folders) {
            String label = folder.getName();

            File[] files = folder.listFiles();
            if (files == null)
                continue;

            for (File f : files) {
                if (f.getName().endsWith(".txt")) {
                    try {
                        String content = readFile(f);
                        double[] freqs = normalizeVector(content);
                        observations.add(new Observation(freqs, label, f.getName()));
                    } catch (Exception e) {
                        System.err.println("Blad pliku: " + f.getName());
                    }
                }
            }
        }
        return observations;
    }

    private String readFile(File f) throws IOException {
        StringBuilder sb = new StringBuilder();
        Scanner sc = new Scanner(f);
        while (sc.hasNextLine()) {
            sb.append(sc.nextLine());
        }
        sc.close();
        return sb.toString();
    }

    public double[] normalizeVector(String text) {
        double[] freqs = new double[26];
        int total = 0;
        for (char c : text.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                freqs[c - 'a']++;
                total++;
            }
        }
        if (total > 0) {
            for (int i = 0; i < 26; i++) freqs[i] /= total;
        }
        return freqs;
    }

    public List<String> getLanguages(String path) {
        List<String> langs = new ArrayList<>();
        File[] folders = new File(path).listFiles(File::isDirectory);
        if (folders != null) {
            for (File f : folders) {
                String name = f.getName();
                if (!langs.contains(name))
                    langs.add(name);
            }
        }
        return langs;
    }
}