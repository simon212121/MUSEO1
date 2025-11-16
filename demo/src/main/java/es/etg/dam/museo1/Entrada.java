package es.etg.dam.museo1;

import java.util.Random;

public class Entrada implements Runnable {

    private Sala sala;
    private Random random = new Random();

    public Entrada(Sala sala) {
        this.sala = sala;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(random.nextInt(500));
        } catch (InterruptedException e) {}

        int valor = sala.entrar();
        System.out.println(valor);
    }
}