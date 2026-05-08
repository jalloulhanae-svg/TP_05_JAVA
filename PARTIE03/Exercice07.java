package PARTIE03;

public class Exercice07 {

    public static <T extends Number> double somme(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }

    public static void main(String[] args) {
        double resultat1 = somme(10, 20.5);
        System.out.println("La somme de 10 et 20.5 est : " + resultat1);

        double resultat2 = somme(5.5, 4.5);
        System.out.println("La somme de 5.5 et 4.5 est : " + resultat2);
    }
}