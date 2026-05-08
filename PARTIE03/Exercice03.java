package PARTIE03;

interface Calcul<T> {
    T addition(T a, T b);
}

public class Exercice03 {
    public static void main(String[] args) {
        
        Calcul<Integer> calculInt = (a, b) -> a + b;
        System.out.println("Resultat addition : " + calculInt.addition(10, 20));

        Calcul<Double> calculDouble = (a, b) -> a + b;
        System.out.println("Resultat addition: " + calculDouble.addition(15.5, 4.5));
    }
}