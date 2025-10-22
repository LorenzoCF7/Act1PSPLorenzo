package actividades;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca una palabra o frase para ver si es palíndroma.");
        String palabra = sc.nextLine();
        if (PalindromoPilaCola.Palindromo(palabra)) {
            System.out.println("Es palindromo");
        }
        else {
            System.out.println("No es palindromo");
        }
        sc.close();

    }
}
