package PARTIE03;

interface Comparateur<T> {
    int comparer(T a, T b);
}

public class Exercice04 {
    public static void main(String[] args) {
        
        Comparateur<Integer> compInt = (a, b) -> Integer.compare(a, b);
        System.out.println("Comparaison d'entiers : " + compInt.comparer(19, 13));

        Comparateur<String> compString = (a, b) -> Integer.compare(a.length(), b.length());
        System.out.println("Comparaison de longueurs  : " + compString.comparer("hanae", "nour"));
    }
}