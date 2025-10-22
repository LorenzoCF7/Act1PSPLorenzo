package actividades;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un texto: ");
        String texto = sc.nextLine();

        Pila pila = new Pila(texto.length());

        for (int i = 0; i < texto.length(); i++) {
            pila.push(texto.charAt(i));
        }

        String invertido = "";
        while (!pila.isEmpty()) {
            invertido += pila.pop();
        }

        System.out.println("Texto invertido: " + invertido);

        sc.close();
    }
}
