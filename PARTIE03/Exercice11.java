package PARTIE03;

import java.util.Arrays;
import java.util.List;

public class Exercice11 {

    public static void afficherListe(List<?> liste) {
        System.out.print("Contenu de la liste : ");
        for (Object obj : liste) {
            System.out.print(obj + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        List<String> noms = Arrays.asList("Hanae", "Sara", "Ali");
        List<Integer> nombres = Arrays.asList(10, 20, 30, 40);

        afficherListe(noms);
        afficherListe(nombres);
    }
}