package PARTIE2;

public class Exercice03 {
    private double solde = 500.0;

    public void retirer(double montant) throws MontantInvalideException, SoldeInsuffisantException {
        
        if (montant <= 0) {
            throw new MontantInvalideException("Le montant " + montant + " est invalide. Le montant doit être positif.");
        }
        
        if (montant > solde) {
            throw new SoldeInsuffisantException("Solde insuffisant vous tentez de retirer " + montant + " alors que vous avez " + solde);
        }

        solde = solde - montant;
        System.out.println("Nouveau solde est : " + solde + " DH.");
    }

    public static void main(String[] args) {
        Exercice03 compte = new Exercice03();
        try {
            compte.retirer(600.0);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}