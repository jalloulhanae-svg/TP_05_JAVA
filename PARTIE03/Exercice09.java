package PARTIE03;

class Vehicule<T> {
    T vitesse;
}

class Voiture<T> extends Vehicule<T> {
    public void afficherVitesse() {
        System.out.println("La vitesse du vehicule est : " + vitesse);
    }
}

public class Exercice09 {
    public static void main(String[] args) {
        Voiture<Integer> maVoiture = new Voiture<>();
        maVoiture.vitesse = 100;
        maVoiture.afficherVitesse();
    }
}