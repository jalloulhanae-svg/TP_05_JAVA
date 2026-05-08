package PARTIE2;

class ChampObligatoireException extends Exception {
    private static final long serialVersionUID = 1L;
    public ChampObligatoireException(String message) {
        super(message);
    }
}

public class Exercice08 {

    public void validerFormulaire(String nom, String email) throws ChampObligatoireException {
        
        if (nom == null || nom.trim().isEmpty()) {
            throw new ChampObligatoireException("'Nom' est obligatoire.");
        }

   
        if (email == null || email.trim().isEmpty()) {
            throw new ChampObligatoireException("'Email' est obligatoire.");
        }

        System.out.println("Formulaire valide" + nom );
    }

    public static void main(String[] args) {
        Exercice08 formulaire = new Exercice08();

        try {
            System.out.println("test 1 : Nom vide");
            formulaire.validerFormulaire("", "test@gmail.com");
        } catch (ChampObligatoireException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("\ntest 2 : Email vide ");
            formulaire.validerFormulaire("Hanae", "");
        } catch (ChampObligatoireException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("\ntest 3 : Formulaire valide ");
            formulaire.validerFormulaire("Anas", "anas@gmail.com");
        } catch (ChampObligatoireException e) {
            System.out.println(e.getMessage());
        }
    }
}