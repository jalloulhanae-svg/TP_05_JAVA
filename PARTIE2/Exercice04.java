package PARTIE2;

class EmailInvalideException extends Exception {
    private static final long serialVersionUID = 1L;
    public EmailInvalideException(String message) {
        super(message);
    }
}

class AgeInvalideException extends Exception {
    private static final long serialVersionUID = 1L;
    public AgeInvalideException(String message) {
        super(message);
    }
}

public class Exercice04 {

    public void inscrire(String email, int age) throws EmailInvalideException, AgeInvalideException {

        if (!email.contains("@")) {
            throw new EmailInvalideException(" L'email " + email + "est invalide");
        }

        if (age < 18) {
            throw new AgeInvalideException(" L'Age saisi (" + age + " ans) est insuffisant");
        }

        System.out.println("Inscription réussie pour " + email);
    }

    public static void main(String[] args) {
        Exercice04 systeme = new Exercice04();

       
        try {
            System.out.println("test 1 : Email sans @ ");
            systeme.inscrire("adresse.com", 25);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("\ntest 2 : Age < 18");
            systeme.inscrire("test@gmail.com", 17);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("\ntest 3 : Inscription valide ");
            systeme.inscrire("etudiant@ensah.ma", 20);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}