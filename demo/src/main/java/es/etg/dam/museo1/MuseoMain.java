package es.etg.dam.museo1;


import java.util.Arrays;
import java.util.Collections;

public class MuseoMain {

    public static void main(String[] args) {

        Sala sala = new Sala(100);

        Thread[] hilos = new Thread[25];

        for (int i = 0; i < 10; i++) {
            hilos[i] = new Thread(new Entrada(sala));
        }

        
        for (int i = 10; i < 25; i++) {
            hilos[i] = new Thread(new Salida(sala));
        }

        
        Collections.shuffle(Arrays.asList(hilos));

        
        for (Thread t : hilos) t.start();

        for (Thread t : hilos) {
            try {
                t.join();
            } catch (InterruptedException e) {}
        }
    }
}