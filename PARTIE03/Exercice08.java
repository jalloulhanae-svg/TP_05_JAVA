package PARTIE03;

class Animal<T> {
    T nom;
}

class Chien extends Animal<String> {
    public void afficherNom() {
        System.out.println("Le nom du chien est : " + nom);
    }
}

public class Exercice08 {
    public static void main(String[] args) {
        Chien monChien = new Chien();
        monChien.nom = "MAX";
        monChien.afficherNom();
    }
}