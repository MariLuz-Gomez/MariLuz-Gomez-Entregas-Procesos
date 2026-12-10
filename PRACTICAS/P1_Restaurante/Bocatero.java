package PRACTICAS.P1_Restaurante;

public class Bocatero extends Thread {
    public void run() {
        try {
            while (Restaurante.abierto) {
                System.out.println("Bocatero: Cortanto el pan");
                Thread.sleep(Restaurante.SEGUNDO);
                System.out.println("Bocatero: Poniendo mayonesa en el pan");
                Thread.sleep(Restaurante.SEGUNDO);
                System.out.println("Bocatero: Poniendo el resto de ingredienetes");
                Thread.sleep(2 * Restaurante.SEGUNDO);
                System.out.println("Bocatero: Envolviendo el bocadillo");
                Thread.sleep(3 * Restaurante.SEGUNDO);

                Restaurante.semaforoBocadillos.acquire();
                Restaurante.bocadillosDisponibles++;
                System.out.println("Bocatero: Bocata listo en el mostrador");
                System.out.println("Bocatas disponibles: "
                        + Restaurante.bocadillosDisponibles);
                Restaurante.semaforoBocadillos.release();
            }
        } catch (Exception e) {
            System.out.println("Bocatero interrumpido");
        }
        System.out.println("Bocatero: Me voy a casa");

    }
}
