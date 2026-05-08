package PARTIE2;

class QuotaDepasseException extends Exception {
    private static final long serialVersionUID = 1L;
    public QuotaDepasseException(String message) {
        super(message);
    }
}

public class Exercice07 {
    private double limite = 200.0;

    public void telechargerFichier(double taille) throws QuotaDepasseException {
        
        if (taille > limite) {
            throw new QuotaDepasseException(" Quota depasse ! Taille du fichier : " + taille + " MB, Limite autorisee : " + limite + " MB.");
        }

        System.out.println(" Le fichier de " + taille + " MB a ete enregistre");
    }

    public static void main(String[] args) {
        Exercice07 gestionnaire = new Exercice07();

        try {
            System.out.println("test 1 : Fichier de 250 MB (Limite : 200 MB) ");
            gestionnaire.telechargerFichier(250.0);
        } catch (QuotaDepasseException e) {
            System.out.println(e.getMessage());
        }


        try {
            System.out.println("\ntest 2 : Fichier de 45 MB (Limite : 200 MB)");
            gestionnaire.telechargerFichier(45.0);
        } catch (QuotaDepasseException e) {
            System.out.println(e.getMessage());
        }
    }
}
