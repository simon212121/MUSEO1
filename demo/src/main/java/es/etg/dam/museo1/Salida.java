package es.etg.dam.museo1;

import java.util.Random;

public class Salida implements Runnable {

    private Sala sala;
    private Random random = new Random();

    public Salida(Sala sala) {
        this.sala = sala;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(random.nextInt(500));
        } catch (InterruptedException e) {}

        int valor = sala.salir();
        System.out.println(valor);
    }
}