package models.state;

import models.Cursada;

public class EstadoRegularizado implements EstadoCursada {
    private static final EstadoRegularizado INSTANCE = new EstadoRegularizado();

    private EstadoRegularizado() {}

    public static EstadoCursada getInstance() {
        return null;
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
