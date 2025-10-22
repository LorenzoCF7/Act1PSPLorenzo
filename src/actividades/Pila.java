package actividades;

public class Pila {
        private char[] elementos;
        private int tope;
        private int capacidad;

        // Constructor
        public Pila(int tamaño) {
            capacidad = tamaño;
            elementos = new char[capacidad];
            tope = -1;
        }

        public void push(char c) {
            if (tope == capacidad - 1) {
                System.out.println("La pila está llena");
            } else {
                elementos[++tope] = c;
            }
        }

        public char pop() {
            if (isEmpty()) {
                System.out.println("La pila está vacía");
                return '\0';
            } else {
                return elementos[tope--];
            }
        }

        public boolean isEmpty() {
            return tope == -1;
        }
}
