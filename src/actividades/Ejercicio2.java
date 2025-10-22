package actividades;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cola cola = new Cola(100);

        int opcion;
        do {
            System.out.println("Menú:");
            System.out.println("1) Llegada");
            System.out.println("2) Atender");
            System.out.println("3) Mostrar cola");
            System.out.println("4) Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del cliente: ");
                    String nombre = sc.nextLine();
                    cola.enqueue(nombre);
                    break;
                case 2:
                    String atendido = cola.dequeue();
                    if (atendido != null) {
                        System.out.println("Cliente atendido: " + atendido);
                    }
                    break;
                case 3:
                    cola.mostrar();
                    break;
                case 4:
                    System.out.println("Fin del programa");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion != 4);

        sc.close();
    }
}
