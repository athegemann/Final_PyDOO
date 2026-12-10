package models.builders;

import models.Alumno;
import models.Materia;
import models.PlanDeEstudio;
import models.strategy.CondicionInscripcion;

import java.util.ArrayList;
import java.util.List;

public class PlanEstudioBuilder {
    private int cant_optativas;
    private CondicionInscripcion condicion_inscripcion;
    private List<Materia> materias_obligatorias;
    private List<Materia> materias_optativas;

    public PlanEstudioBuilder() {
        cant_optativas = 0;
        materias_obligatorias = new ArrayList<>();
        materias_optativas = new ArrayList<>();
    }

    public void setCantOptativas(int cant_optativas) {
        this.cant_optativas = cant_optativas;
    }

    public void setCondicionInscripcion(CondicionInscripcion condicion_inscripcion) {
        this.condicion_inscripcion = condicion_inscripcion;
    }

    public void addMateriaObligatoria(Materia materia) {
        materias_obligatorias.add(materia);
    }

    public void addMateriaOptativa(Materia materia) {
        materias_optativas.add(materia);
    }

    public PlanDeEstudio build() {
        if (condicion_inscripcion == null) {
            throw new IllegalStateException("Tiene que haber una condicion de inscripcion.");
        }
        return new PlanDeEstudio(this);
    }

    public CondicionInscripcion getCondicionInscripcion() {
        return condicion_inscripcion;
    }

    public int getCantOptativas() {
        return cant_optativas;
    }

    public List<Materia> getMateriasObligatorias() {
        return materias_obligatorias;
    }

    public List<Materia> getMateriasOptativas() {
        return materias_optativas;
    }
}
