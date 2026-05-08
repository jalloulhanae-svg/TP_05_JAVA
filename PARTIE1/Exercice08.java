package PARTIE1;
public class Exercice08 {

    public static void verifierAge(int age) throws Exception {
        if (age < 18) {
            throw new Exception(" L'age < 18 ans ");
        } else {
            System.out.println("Acces autorise ,age : " + age);
        }
    }

    public static void main(String[] args) {

        try {
            System.out.println("Tentative avec 20 ans :");
            verifierAge(20);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }


        try {
            System.out.println("Tentative avec 15 ans :");
            verifierAge(15);
        } catch (Exception e) {
            System.out.println("Exception capturée dans le main : " + e.getMessage());
        }
    }
}