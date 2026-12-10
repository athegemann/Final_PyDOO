package models.strategy;

import models.*;
import models.state.*;

public class CondicionInscripcionA implements CondicionInscripcion {

    @Override
    public boolean puedeInscribirse(Alumno alumno, Materia materia) {
        boolean correlativaFaltante = false;
        for (Materia correlativa : materia.getCorrelativas()) {
            correlativaFaltante = true;
            for (Cursada cursada : alumno.getCursadas()) {
                if (!cursada.getMateria().equals(correlativa)) {
                    continue;
                }
                if (cursada.getNotaFinal() >= 4) {
                    correlativaFaltante = false;
                    break;
                }
            }
            if (correlativaFaltante) {
                break;
            }
        }
        if (!correlativaFaltante) {
            return true;
        } else {
            return false;
        }
    }
}
