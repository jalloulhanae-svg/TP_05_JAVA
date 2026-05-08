package PARTIE03;

public class Exercice02<T, U> {
    private T premier;
    private U second;

    public Exercice02(T premier, U second) {
        this.premier = premier;
        this.second = second;
    }

    public void afficherPaire() {
        System.out.println("Affichage de la paire :");
        System.out.println("1er element " + premier);
        System.out.println(" 2eme element " + second);
    }

    public static void main(String[] args) {
        Exercice02<String, Integer> paire = new Exercice02<>("Score", 95);
        paire.afficherPaire();
    }
}