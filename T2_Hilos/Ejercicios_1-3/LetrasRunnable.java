class Letras implements Runnable {
    char letra;
    int veces;
    String resultado = "";

    Letras(char l, int n) {
        letra = l;
        veces = n;
    }

    public void run() {
        for (int i = 0; i < veces; i++) {
            resultado += letra;
        }
        System.out.println(resultado);
    }
}

public class LetrasRunnable {
    void main() {
        Thread hilo1 = new Thread(new Letras('t', 1000));
        Thread hilo2 = new Thread(new Letras('x', 1000));
        Thread hilo3 = new Thread(new Letras('a', 1000));
        hilo1.run();
        hilo2.run();
        hilo3.run();
    }
}