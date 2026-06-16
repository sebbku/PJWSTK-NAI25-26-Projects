import java.util.Scanner;

public class UI {
    private final Scanner sc = new Scanner(System.in);

    public void run() {
        KNNManager app = null;

        while (app == null) {
            System.out.print("Podaj wartosc k: ");
            try {
                int k = sc.nextInt();
                sc.nextLine();
                app = new KNNManager("iris_training.txt", "iris_test.txt", k);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        app.printTestData();
        app.printAccuracy();

        userInputLoop(app);

        sc.close();
    }

    private void userInputLoop(KNNManager app) {
        int featureCount = app.getParamsCount();

        while (true) {
            System.out.println("\nPodaj wektor " + featureCount + " elementowy lub 'q' aby zakonczyc:");
            String line = sc.nextLine();

            line = line.trim();

            if (line.equals("q")) {
                break;
            }

            String[] tokens = line.split("\\s+");
            if (tokens.length != featureCount) {
                System.out.println("Nieprawidlowa liczba wartosci. Oczekiwano " + featureCount + ", otrzymano " + tokens.length + ".");
                continue;
            }

            double[] vec = new double[featureCount];
            boolean parseError = false;

            for (int i = 0; i < featureCount; i++) {
                if (tokens[i].equals("q")) {
                    return;
                }
                try {
                    vec[i] = Double.parseDouble(tokens[i]);
                } catch (NumberFormatException e) {
                    parseError = true;
                }
            }
            if (parseError) {
                System.out.println("Bledny format wektora");
                continue;
            }

            String result = app.classifyVector(vec);
            System.out.println("Wynik klasyfikacji: " + result);
        }
    }
}