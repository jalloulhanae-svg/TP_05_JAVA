package PARTIE2;

class SoldeInsuffisantException extends Exception {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public SoldeInsuffisantException(String message) {
        super(message);
    }
}

public class Exercice01 {
    private double solde = 1000.0;

    public void retirer(double montant) throws SoldeInsuffisantException {
        if (montant > solde) {
            throw new SoldeInsuffisantException("Solde insuffisant " + solde);
        }
        solde = solde-montant;
        System.out.println(" Nouveau solde : " + solde);
    }

    public static void main(String[] args) {
        Exercice01 compte = new Exercice01();
        try {
            compte.retirer(1500.0);
        } catch (SoldeInsuffisantException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}