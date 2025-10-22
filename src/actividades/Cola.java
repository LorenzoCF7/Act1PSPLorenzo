package actividades;

class Cola {
    private String[] elementos;
    private int frente;
    private int fin;
    private int capacidad;

    // Constructor
    public Cola(int tamaño) {
        capacidad = tamaño;
        elementos = new String[capacidad];
        frente = 0;
        fin = 0;
    }

    public void enqueue(String nombre) {
        if (fin == capacidad) {
            System.out.println("La cola está llena");
        } else {
            elementos[fin++] = nombre;
        }
    }

    public String dequeue() {
        if (isEmpty()) {
            System.out.println("La cola está vacía");
            return null;
        } else {
            String atendido = elementos[frente];
            for (int i = 0; i < fin - 1; i++) {
                elementos[i] = elementos[i + 1];
            }
            fin--;
            return atendido;
        }
    }

    public boolean isEmpty() {
        return fin == 0;
    }

    public void mostrar() {
        if (isEmpty()) {
            System.out.println("La cola está vacía");
        } else {
            System.out.print("Clientes en la cola: ");
            for (int i = 0; i < fin; i++) {
                System.out.print(elementos[i] + " ");
            }
            System.out.println();
        }
    }
}
