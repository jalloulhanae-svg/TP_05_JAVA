package PARTIE1;

public class Exercice02 {

    public static void afficherLongueur(String chaine) {
        if (chaine == null) {
            System.out.println("La chaine est null");
        } else {
            System.out.println("Longueur = " + chaine.length());
        }
    }

    public static void afficherLongueurAvecException(String chaine) {
        try {
            System.out.println("Longueur = " + chaine.length());
        } catch (NullPointerException e) {
            System.out.println("la chaine est null");
        }
    }

    public static void main(String[] args) {

        String chaine1 = "Hanae";
        String chaine2 = null;

        afficherLongueur(chaine1);
        afficherLongueur(chaine2);
        afficherLongueurAvecException(chaine1);
        afficherLongueurAvecException(chaine2);
    }
}