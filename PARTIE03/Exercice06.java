package PARTIE03;

public class Exercice06 {

    public static <T> void afficherTableau(T[] tableau) {
        System.out.print("Elements du tableau : ");
        for (T element : tableau) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    public static <T> T getPremier(T[] tableau) {
        if (tableau == null || tableau.length == 0) {
            return null;
        }
        return tableau[0];
    }

    public static void main(String[] args) {
        Integer[] entiers = {1, 2, 3, 4, 5};
        String[] mots = {"hanae", "fatimaa", "ali"};

        afficherTableau(entiers);
        System.out.println("Premier entier : " + getPremier(entiers));

        System.out.println();

        afficherTableau(mots);
        System.out.println("Premier mot : " + getPremier(mots));
    }
}