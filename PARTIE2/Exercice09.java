package PARTIE2;

class PaiementRefuseException extends Exception {
    private static final long serialVersionUID = 1L;
    public PaiementRefuseException(String message) {
        super(message);
    }
}

class CarteExpireeException extends Exception {
    private static final long serialVersionUID = 1L;
    public CarteExpireeException(String message) {
        super(message);
    }
}

public class Exercice09 {
    private double plafond = 5000.0;
    private boolean carteEstExpiree = false;

    public void payer(double montant) throws PaiementRefuseException, CarteExpireeException {
        
        if (carteEstExpiree) {
            throw new CarteExpireeException(" Votre carte bancaire est expiree");
        }

        if (montant > plafond) {
            throw new PaiementRefuseException(" Le montant (" + montant + " DH) dépasse votre plafond autorisé de " + plafond + " DH");
        }

        System.out.println("Paiement de " + montant + " DH accepté avec succès.");
    }

    public void setCarteExpiree(boolean etat) {
        this.carteEstExpiree = etat;
    }

    public static void main(String[] args) {
        Exercice09 servicePaiement = new Exercice09();

     
        try {
            System.out.println("test 1 : Montant de 6000 DH (Plafond : 5000) ");
            servicePaiement.payer(6000.0);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("\ntest 2 : Carte expiree");
            servicePaiement.setCarteExpiree(true); 
            servicePaiement.payer(100.0);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("\ntest 3 : Paiement valide ");
            servicePaiement.setCarteExpiree(false);
            servicePaiement.payer(1200.0);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}