package models;

import models.builders.PlanEstudioBuilder;
import models.strategy.CondicionInscripcion;

import java.util.List;

public class PlanDeEstudio {
    private int cant_optativas;
    private List<Materia> materias_optativas;
    private List<Materia> materias_obligatorias;
    private CondicionInscripcion condicion_inscripcion;

    public PlanDeEstudio() {}

    public PlanDeEstudio(PlanEstudioBuilder builder) {
        this.cant_optativas = builder.getCantOptativas();
        this.materias_obligatorias = builder.getMateriasObligatorias();
        this.materias_optativas = builder.getMateriasOptativas();
        this.condicion_inscripcion = builder.getCondicionInscripcion();
    }

    public int getCant_optativas() {
        return cant_optativas;
    }

    public void setCant_optativas(int cant_optativas) {
        this.cant_optativas = cant_optativas;
    }

    public List<Materia> getMaterias_optativas() {
        return materias_optativas;
    }

    public void setMaterias_optativas(List<Materia> materias_optativas) {
        this.materias_optativas = materias_optativas;
    }

    public List<Materia> getMaterias_obligatorias() {
        return materias_obligatorias;
    }

    public void setMaterias_obligatorias(List<Materia> materias_obligatorias) {
        this.materias_obligatorias = materias_obligatorias;
    }

    public CondicionInscripcion getCondicion_inscripcion() {
        return condicion_inscripcion;
    }

    public void setCondicion_inscripcion(CondicionInscripcion condicion_inscripcion) {
        this.condicion_inscripcion = condicion_inscripcion;
    }
}
