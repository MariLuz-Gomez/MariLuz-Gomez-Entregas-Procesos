/*El orden de los resultados es aleatorio.
Aunque los tres hilos se ejecutan concurrentemente, cada uno tiene sus propias variables y realiza sus cálculos de forma independiente.
Aparece el nombre que le asigna automáticamente Thread que es «Thread-n»*/
class Sumas implements Runnable {
    int numero;

    Sumas(int n) {
        numero = n;
    }

    public void run() {
        int sumatoria = 0;

        for (int i = 0; i <= numero; i++) {
            sumatoria += i;
        }

        System.out.println("Suma calculada por el hilo " + Thread.currentThread().getName() + ": " + sumatoria);
    }
}

public class SumasRunnable {
    void main() {
        Thread primero = new Thread(new Sumas(24), "primero");
        Thread segundo = new Thread(new Sumas(34), "segundo");
        Thread tercero = new Thread(new Sumas(14), "tercero");
        primero.start();
        segundo.start();
        tercero.start();
    }
}