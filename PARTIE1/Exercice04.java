package PARTIE1;

import java.util.Scanner;

public class Exercice04 {

    static class Convertisseur {
        public static int convertir(String s) {
            return Integer.parseInt(s);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        try {
            System.out.print("Entrer une chaine a convertir en entier : ");
            String chaine = sc.next();
            int resultat = Convertisseur.convertir(chaine);
            
            System.out.println("Le nombre est : " + resultat);

        } catch (NumberFormatException e) {
            System.out.println("La chaine saisie n'est pas un nombre entier valide");
        } catch (Exception e) {
            System.out.println("Erreur inattendue : " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
