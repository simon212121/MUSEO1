package es.etg.dam.museo1;

public class Sala {

    private int visitantes;

    public Sala(int visitantesIniciales) {
        this.visitantes = visitantesIniciales;
    }

    public int entrar() {
        visitantes++;
        return visitantes;
    }

    public int salir() {
        if (visitantes > 0) {
            visitantes--;
        }
        return visitantes;
    }
}