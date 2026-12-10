package models.state;

import models.Cursada;

public interface EstadoCursada {
    EstadoCursada cargarParcial(Cursada cursada, int nota);
    EstadoCursada cargarFinal(Cursada cursada, int nota);
}
