package PARTIE1;
import java.util.Scanner;

public class Exercice03 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] tab = {11, 23, 33, 47};

        try {
            System.out.print("Entrer un index (0-3) : ");
            int index = sc.nextInt();
            System.out.println("Valeur a l'index " + index + " : " + tab[index]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index hors limites.Le tableau contient 4 elements.");
        } catch (Exception e) {
            System.out.println("Erreur : Saisie invalide");
        } finally {
            sc.close();
        }
    }
}