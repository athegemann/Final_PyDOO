package models.state;

import models.Cursada;

public class EstadoInscripto implements EstadoCursada {
    private static final EstadoInscripto INSTANCE = new EstadoInscripto();
    private EstadoInscripto() {}

    public static EstadoInscripto getInstance() {
        return INSTANCE;
    }

    @Override
    public EstadoCursada cargarParcial(Cursada cursada, int nota) {
        return null;
    }

    @Override
    public EstadoCursada cargarFinal(Cursada cursada, int nota) {
        return null;
    }
}
