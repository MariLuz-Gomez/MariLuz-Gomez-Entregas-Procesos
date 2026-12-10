class Sumas extends Thread {
    int numero;
    String nombre;

    Sumas(int n, String N) {
        super(N);
        numero = n;
    }

    public void run() {
        int sumatoria = 0;

        for (int i = 0; i <= numero; i++) {
            sumatoria += i;
        }

        System.out.println("Suma calculada por el hilo " + getName() + ": " + sumatoria);
    }
}

public class SumasThread {
    void main() {
        Sumas suma1 = new Sumas(24, "primero");
        Sumas suma2 = new Sumas(34, "segundo");
        Sumas suma3 = new Sumas(14, "tercero");
        suma1.start();
        suma2.start();
        suma3.start();
    }
}