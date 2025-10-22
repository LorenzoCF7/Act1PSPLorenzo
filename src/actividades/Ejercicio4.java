package actividades;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número decimal positivo: ");
        int numero = sc.nextInt();
        DecimalBinarioPila.DecimalBinario(numero);
    }
}
