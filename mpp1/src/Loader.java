import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Loader {
    private final List<Iris> irisList = new ArrayList<>();

    void loadData(String path) {
        try (Scanner sc = new Scanner(new File(path))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();

                if (line.isEmpty()) continue;

                String[] tokens = line.split("\\s+");

                double[] params = new double[tokens.length - 1];
                for (int i = 0; i < params.length; i++) {
                    params[i] = Double.parseDouble(tokens[i].replace(",", "."));
                }

                String classifier = tokens[tokens.length - 1];

                irisList.add(new Iris(params, classifier));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public List<Iris> getIrisList() {
        return irisList;
    }
}