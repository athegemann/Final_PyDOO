package models.state;

import models.Cursada;

public class EstadoPromocionado implements EstadoCursada {
    private static final EstadoPromocionado INSTANCE = new EstadoPromocionado();

    private EstadoPromocionado() {}

    public static EstadoCursada getInstance() {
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
