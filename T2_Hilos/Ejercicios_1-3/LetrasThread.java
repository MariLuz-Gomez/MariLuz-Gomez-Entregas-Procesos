/*Pensaba que se imprimirían mil «t», luego mil «x» y por último mil «a», pero no fue el caso. 
Se imprimen mil veces cada letra de forma aleatoria. 
Aunque eso ocurre usando start, si se usa run, sí se ejecutan en orden.
He observado que al guardar el resultado en un variable string, al usar start, si bien la aleatoriedad de los hilos se mantiene, 
no es así para las letras individuales. Es decir, pasa de algo así como «txaxattxa» a imprimir mil veces la misma letra pero en orden aleatorio.*/
class Letras extends Thread {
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

public class LetrasThread {
    void main() {
        Letras hilo1 = new Letras('t', 1000);
        Letras hilo2 = new Letras('x', 1000);
        Letras hilo3 = new Letras('a', 1000);
        hilo1.start();
        hilo2.start();
        hilo3.start();
    }
}