package actividades;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class PalindromoPilaCola {

    public static boolean Palindromo(String texto) {

        texto = texto.toLowerCase().replaceAll("\\s+", "");

        Stack<Character> pila = new Stack<>();
        Queue<Character> cola = new LinkedList<>();

        for (char c : texto.toCharArray()) {
            pila.push(c);
            cola.offer(c);
        }

        boolean esPalindromo = true;
        while (!pila.isEmpty() && !cola.isEmpty()) {
            char desdePila = pila.pop();
            char desdeCola = cola.poll();
            if (desdePila != desdeCola) {
                esPalindromo = false;
                break;
            }
        }

        if (esPalindromo) {
            return true;
        } else {
            return false;
        }

    }
}

