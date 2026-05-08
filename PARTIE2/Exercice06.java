package PARTIE2;

class StockInsuffisantException extends Exception {
    private static final long serialVersionUID = 1L;
    public StockInsuffisantException(String message) {
        super(message);
    }
}

public class Exercice06 {
	
    private int stock = 40;

    public void retirerDuStock(int quantite) throws StockInsuffisantException {
        
        if (quantite > stock) {
            throw new StockInsuffisantException(" Stock insuffisant ! Quantite en stock : " + stock + ", Quantite demandee : " + quantite);
        }

        stock -= quantite;
        System.out.println("Operation reussie" + quantite + " articles retires. Stock restant : " + stock);
    }

    public static void main(String[] args) {
        Exercice06 produit = new Exercice06();

        try {
            System.out.println("test 1 : Retrait de 30 articles (Stock actuel : 20)");
            produit.retirerDuStock(30);
        } catch (StockInsuffisantException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("\ntest 2 : Retrait de 10 articles (Stock actuel : 20)");
            produit.retirerDuStock(10);
        } catch (StockInsuffisantException e) {
            System.out.println(e.getMessage());
        }
    }
}