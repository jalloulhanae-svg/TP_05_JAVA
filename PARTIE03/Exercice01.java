package PARTIE03;

public class Exercice01<T> {
    
    private T contenu;

    public void setContenu(T contenu) {
        this.contenu = contenu;
    }

    public T getContenu() {
        return contenu;
    }

    public static void main(String[] args) {
        
        Exercice01<String> boiteString = new Exercice01<>();
        boiteString.setContenu("Bonjour tout le monde");
        System.out.println("Le contenu de la boite est : " + boiteString.getContenu());

        Exercice01<Integer> boiteInt = new Exercice01<>();
        boiteInt.setContenu(2025);
        System.out.println("Le contenu de la boite est maintenant : " + boiteInt.getContenu());
    }
}