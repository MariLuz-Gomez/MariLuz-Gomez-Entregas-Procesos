package PRACTICAS.P1_Restaurante;

public class Pizzero extends Thread {

    public void run() {
        try {
            while (Restaurante.abierto) {
                System.out.println("Pizzero: Estirando la masa");
                Thread.sleep(2 * Restaurante.SEGUNDO);
                System.out.println("Pizzero: Poniendo los ingredientes");
                Thread.sleep(Restaurante.SEGUNDO);
                System.out.println("Pizzero: Cocinando la pizza");
                Thread.sleep(5 * Restaurante.SEGUNDO);

                Restaurante.semaforoPizzas.acquire();
                Restaurante.pizzasDisponibles++;
                System.out.println("Pizzero: Pizza lista en el mostrador");
                System.out.println("Pizzas disponibles: "
                        + Restaurante.pizzasDisponibles);
                Restaurante.semaforoPizzas.release();
            }
        } catch (Exception e) {
            System.out.println("Pizzero interrumpido");
        }
        System.out.println("Pizzero: Me voy a casa");
    }
}
