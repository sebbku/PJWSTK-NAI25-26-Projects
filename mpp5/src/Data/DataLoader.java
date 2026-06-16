package Data;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DataLoader {

    public static List<Observation> load(String path) throws Exception {
        List<Observation> data = new ArrayList<>();
        Scanner sc = new Scanner(new File(path));

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            double[] features = new double[parts.length - 1];

            for (int i = 0; i < features.length; i++) {
                features[i] = Double.parseDouble(parts[i].replace(',', '.'));
            }

            String label = parts[parts.length - 1];
            data.add(new Observation(features, label));
        }

        sc.close();
        return data;
    }
}