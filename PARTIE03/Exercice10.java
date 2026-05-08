package PARTIE03;

class User {
    private String nom;

    public User(String nom) {
        this.nom = nom;
    }

 
    public String toString() {
        return "Utilisateur [Nom : " + nom + "]";
    }
}

class Repository<T> {
    public void save(T obj) {
        System.out.println("L'objet suivant a ete sauvegarde avec succes : " + obj);
    }
}

class UserRepository extends Repository<User> {
}

public class Exercice10 {
    public static void main(String[] args) {
        UserRepository repo = new UserRepository();
        User user1 = new User("Anas");
        
        repo.save(user1);
    }
}