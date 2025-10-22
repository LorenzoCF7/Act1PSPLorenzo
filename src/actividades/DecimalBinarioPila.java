package actividades;

import java.util.Stack;

public class DecimalBinarioPila {
    public static void DecimalBinario(int num) {

        int numero = num;

        if (numero < 0) {
            System.out.println("Por favor, introduce un número positivo.");
            return;
        }

        Stack<Integer> pila = new Stack<>();

        int n = numero;
        while (n > 0) {
            int resto = n % 2;
            pila.push(resto);
            n = n / 2;
        }

        System.out.print("El número " + numero + " en binario es: ");
        while (!pila.isEmpty()) {
            System.out.print(pila.pop());
        }
        System.out.println();
    }
}
