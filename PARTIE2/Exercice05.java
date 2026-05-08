package PARTIE2;

class AuthentificationException extends Exception {
    private static final long serialVersionUID = 1L;
    public AuthentificationException(String message) {
        super(message);
    }
}

public class Exercice05 {

    public void login(String username, String password) throws AuthentificationException {
        String correctUsername = "admin";
        String correctPassword = "2004";

        if (!correctUsername.equals(username) || !correctPassword.equals(password)) {
            throw new AuthentificationException("Identifiants incorrects");
        }

        System.out.println(" Bienvenue, " + username + ".");
    }

    public static void main(String[] args) {
        Exercice05 systeme = new Exercice05();

        try {
            System.out.println("test 1 : Tentative de connexion (admin / 0000) ");
            systeme.login("admin", "0000");
        } catch (AuthentificationException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        
        try {
            System.out.println("\ntest 2 : Tentative de connexion (admin / 2004)");
            systeme.login("admin", "2004");
        } catch (AuthentificationException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}