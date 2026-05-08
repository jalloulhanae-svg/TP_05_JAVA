package PARTIE1;

public class Exercice07 {

    static class Propagation {
        public static void methodeC() {
            System.out.println("Je lance une exception ");
            throw new RuntimeException("Exception generee ");
        }

        public static void methodeB() {
            System.out.println("Dans la mthode B j'appelle C");
            methodeC();
        }

        public static void methodeA() {
            try {
                System.out.println("Dans la methode A j'appelle B");
                methodeB();
            } catch (RuntimeException e) {
                System.out.println("Exception capturee : " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        Propagation.methodeA();
    }
}