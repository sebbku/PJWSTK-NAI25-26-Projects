import Data.DataLoader;
import Data.Observation;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        List<Observation> data = DataLoader.load("src/Data/iris_test.txt");
        Collections.shuffle(data);

        try(Scanner sc = new Scanner(System.in)) {
            int k;

            do{
                System.out.print("Podaj liczbę klastrów k: ");
                k = sc.nextInt();
                if(k <= 0 || k > data.size()) {
                    System.out.println("Nieprawidłowa liczba klastrów. Spróbuj ponownie.");
                }
            }while(k < 1 || k > data.size());

            KMeans kMeans = new KMeans(data, k);
            kMeans.run();
            kMeans.printInfo();
        }

    }
}