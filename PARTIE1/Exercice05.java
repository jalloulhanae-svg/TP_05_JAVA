package PARTIE1;

import java.util.Scanner;

public class Exercice05 {

    static class MathUtils {
        
        public static int racineCarree(int x) {
            if (x < 0) {
                throw new IllegalArgumentException("Le nombre ne peut pas etre negatif");
            }
            return (int) Math.sqrt(x);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        try {
            System.out.print("Entrer un nombre n ");
            int n = sc.nextInt();
            
            int resultat = MathUtils.racineCarree(n);
            System.out.println("La racine carre est : " + resultat);

        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        } catch (Exception e) {
            System.out.println(" Saisie invalide.");
        } finally {
            sc.close();
        }
    }
}