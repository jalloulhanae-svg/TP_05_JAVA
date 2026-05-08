package PARTIE1;

	import java.util.Scanner;
	import java.util.InputMismatchException;

	public class Exercice01 {

	    static class Calcul {
	        public static int division(int a, int b) {

	            if (b == 0) {
	                throw new ArithmeticException("Division par zero interdite");
	            }
	            return a / b;
	        }
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        try {
	            System.out.print("Entrer le premier entier : ");
	            int a = sc.nextInt();

	            System.out.print("Entrer le deuxième entier : ");
	            int b = sc.nextInt();

	            int resultat = Calcul.division(a, b);

	            System.out.println("Résultat = " + resultat);

	        } catch (ArithmeticException e) {
	            System.out.println("Erreur : " + e.getMessage());

	        } catch (InputMismatchException e) {
	            System.out.println("entrer des entiers valides");
	        }

	        sc.close();
	    }
	}

