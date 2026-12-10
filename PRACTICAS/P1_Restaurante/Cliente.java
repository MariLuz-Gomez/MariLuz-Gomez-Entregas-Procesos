package PRACTICAS.P1_Restaurante;

import java.util.Random;

public class Cliente extends Thread {
    private int idCliente;
    private int producto;
    private int cantidadPedida;
    private int cantidadRecogida;

    public Cliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public void run() {
        Random random = new Random();
        producto = random.nextInt(2);
        cantidadPedida = random.nextInt(4) + 1;

        try {
            System.out.println("Cliente " + idCliente + ": Pensando que pedir");
            Thread.sleep(10 * Restaurante.SEGUNDO);

            if (producto == 0) {
                System.out.println("Cliente " + idCliente
                        + ": Quiero " + cantidadPedida + " pizzas");
            } else {
                System.out.println("Cliente " + idCliente
                        + ": Quiero " + cantidadPedida + " bocadillos");
            }

            while (cantidadRecogida < cantidadPedida) {
                if (producto == 0) {
                    Restaurante.semaforoPizzas.acquire();
                    while (Restaurante.pizzasDisponibles > 0 && cantidadRecogida < cantidadPedida) {
                        Restaurante.pizzasDisponibles--;
                        cantidadRecogida++;
                        System.out.println("Cliente " + idCliente + ": He cogido una pizza");
                    }
                    Restaurante.semaforoPizzas.release();
                } else {
                    Restaurante.semaforoBocadillos.acquire();
                    while (Restaurante.bocadillosDisponibles > 0
                            && cantidadRecogida < cantidadPedida) {
                        Restaurante.bocadillosDisponibles--;
                        cantidadRecogida++;
                        System.out.println("Cliente " + idCliente
                                + ": He cogido un bocadillo");
                    }
                    Restaurante.semaforoBocadillos.release();
                }

                if (cantidadRecogida < cantidadPedida) {
                    System.out.println("Cliente " + idCliente
                            + ": Me faltan productos, voy a esperar");
                    Thread.sleep(10 * Restaurante.SEGUNDO);
                }
            }

            int precioTotal;
            Restaurante.semaforoCaja.acquire();
            if (producto == 0) {
                precioTotal = cantidadPedida * Restaurante.PRECIO_PIZZA;
                Restaurante.pizzasVendidas += cantidadPedida;
            } else {
                precioTotal = cantidadPedida * Restaurante.PRECIO_BOCADILLO;
                Restaurante.bocadillosVendidos += cantidadPedida;
            }
            Restaurante.dineroRecaudado += precioTotal;
            Restaurante.semaforoCaja.release();

            System.out.println("Cliente " + idCliente
                    + ": He pagado " + precioTotal + " euros");
            System.out.println("Cliente " + idCliente
                    + ": Hasta luego");
        } catch (Exception e) {
            System.out.println("Cliente " + idCliente
                    + ": Interrumpido");
        }
    }
}
