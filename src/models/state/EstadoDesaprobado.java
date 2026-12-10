package models.state;

import models.Cursada;

public class EstadoDesaprobado implements EstadoCursada {
    private static final EstadoDesaprobado INSTANCE = new EstadoDesaprobado();

    private EstadoDesaprobado() {}

    public static EstadoDesaprobado getInstance() {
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
