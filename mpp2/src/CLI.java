import java.util.Scanner;

public class CLI {
    private final Scanner sc = new Scanner(System.in);

    public void runApp() {
        PerceptronManager app = null;

        while (app == null) {
            try {
                app = new PerceptronManager("iris_training.txt", "iris_test.txt");
                app.printAccuracy();
            } catch (Exception e) {
                System.out.println("Blad: " + e.getMessage());
            }
        }

        CLILoop(app);

        sc.close();
    }

    public void CLILoop(PerceptronManager app) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Podaj wektor lub 'q', aby zakonczyc: ");
            System.out.println();
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("q")) {
                break;
            }

            try {
                String[] tokens = input.split("\\s+");
                double[] vector = new double[tokens.length];
                for (int i = 0; i < tokens.length; i++) {
                    vector[i] = Double.parseDouble(tokens[i]);
                }

                String result = app.classifyVector(vector);
                System.out.println("Wynik klasyfikacji: " + result);
            } catch (NumberFormatException e) {
                System.out.println("Bledny format wektora. ");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}