package PARTIE03;

import java.util.Arrays;
import java.util.List;

public class Exercice12 {

    public static void afficherNombres(List<? extends Number> liste) {
        System.out.print("Liste de nombres : ");
        for (Number n : liste) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        List<Integer> listeEntiers = Arrays.asList(1, 2, 3, 4);
        List<Double> listeDoubles = Arrays.asList(1.5, 2.7, 3.14);

        System.out.println("Test avec Integer");
        afficherNombres(listeEntiers);

        System.out.println("\nTest avec Double");
        afficherNombres(listeDoubles);
    }
}
