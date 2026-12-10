package models.strategy;

import models.Alumno;
import models.Materia;

public interface CondicionInscripcion {
    boolean puedeInscribirse(Alumno alumno, Materia materia);
}
