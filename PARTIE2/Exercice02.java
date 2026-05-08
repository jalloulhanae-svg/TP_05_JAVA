package PARTIE2;

class MontantInvalideException extends Exception {
    private static final long serialVersionUID = 1L;

    public MontantInvalideException(String message) {
        super(message);
    }
}

public class Exercice02 {

    public void verser(double montant) throws MontantInvalideException {
        if (montant <= 0) {
            throw new MontantInvalideException("Le montant  (" + montant + ") est invalide Il doit etre superieur a 0");
        }
        
        System.out.println("Montant de " + montant + " verse avec succes.");
    }

    public static void main(String[] args) {
        Exercice02 operation = new Exercice02();

        try {
            operation.verser(-40.0);
            
        } catch (MontantInvalideException e) {
            System.out.println("Exception capturée : " + e.getMessage());
        }
    }
}