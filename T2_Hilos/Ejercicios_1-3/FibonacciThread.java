class Fibonacci extends Thread {
    int numero;

    Fibonacci(int n) {
        numero = n;
    }

    public void run() {
        int a = 1, b = 1;
        String sucesion = "";

        for (int i = 0; i < numero; i++) {
            sucesion += a + " ";
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println(sucesion);
    }
}

public class FibonacciThread {
    void main() {
        Fibonacci hilo = new Fibonacci(10);
        hilo.start();
    }
}
