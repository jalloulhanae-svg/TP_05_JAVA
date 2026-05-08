package PARTIE1;

public class Exercice06 {

    static class Machine {
        private boolean estAllumee = false;

        public void demarrer() {
            if (estAllumee) {
                throw new IllegalStateException("Operation impossible : La machine est deja allumee");
            }
            
            estAllumee = true;
            System.out.println("La machine vient d'etre demarree");
        }
        
        public void arreter() {
            estAllumee = false;
            System.out.println("La machine est maintenant arretee ");
        }
    }

    public static void main(String[] args) {
        
        Machine maMachine = new Machine();

        try {
            System.out.println("Tentative de 1er demarrage");
            maMachine.demarrer();

            System.out.println("Tentative de 2eme demarrage");
            maMachine.demarrer();

        } catch (IllegalStateException e) {
            System.out.println("Erreur d'etat : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur inattendue : " + e.getMessage());
        }
        
    }
}