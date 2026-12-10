package PRACTICAS.P1_Restaurante;

import java.util.Scanner;
import java.util.concurrent.Semaphore;

public class Restaurante {

    static int pizzasDisponibles = 0;
    static int bocadillosDisponibles = 0;
    static int pizzasVendidas = 0;
    static int bocadillosVendidos = 0;
    static int dineroRecaudado = 0;
    static volatile boolean abierto = true;

    static final int PRECIO_PIZZA = 12;
    static final int PRECIO_BOCADILLO = 6;
    static final int SEGUNDO = 1000;

    static Semaphore semaforoPizzas = new Semaphore(1);
    static Semaphore semaforoBocadillos = new Semaphore(1);
    static Semaphore semaforoCaja = new Semaphore(1);

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenido al restaurante");
        System.out.print("Introduce el numero de clientes: ");
        int numeroClientes = scanner.nextInt();
        while (numeroClientes <= 0) {
            System.out.println("Introduce un numero mayor a 0");
            numeroClientes = scanner.nextInt();
        }
        System.out.println("El restaurante abre sus puertas");

        Pizzero pizzero = new Pizzero();
        Bocatero bocatero = new Bocatero();
        pizzero.start();
        bocatero.start();

        Cliente[] clientes = new Cliente[numeroClientes];
        for (int i = 0; i < numeroClientes; i++) {
            clientes[i] = new Cliente(i + 1);
            clientes[i].start();
        }
        try {
            for (int i = 0; i < numeroClientes; i++) {
                clientes[i].join();
            }

            abierto = false;
            System.out.println("El restaurante cierra sus puertas");
            pizzero.join();
            bocatero.join();

            System.out.println("\n--- RESUMEN DEL DIA ---");

            System.out.println("Pizzas vendidas: " 
                    + pizzasVendidas);

            System.out.println("Bocadillos vendidos: " 
                    + bocadillosVendidos);

            System.out.println("Dinero recaudado: " 
                    + dineroRecaudado + " euros");
        } catch (Exception e) {
            abierto = false;
            System.out.println("Error de interrupcion");
        }
        scanner.close();
    }
}
