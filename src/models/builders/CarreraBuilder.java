package models.builders;

import models.Carrera;
import models.Materia;
import models.PlanDeEstudio;

import java.util.ArrayList;
import java.util.List;

public class CarreraBuilder {
    private String nombre;
    private int duracion;
    private List<Materia> materias;
    private PlanDeEstudio plan_de_estudio;

    public CarreraBuilder() {
        nombre = "";
        duracion = 0;
        materias = new ArrayList<>();
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public void addMateria(Materia materia) {
        materias.add(materia);
    }

    public void setPlanDeEstudio(PlanDeEstudio plan) {
        this.plan_de_estudio = plan;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracion() {
        return duracion;
    }

    public List<Materia> getMaterias() {
        return materias;
    }

    public Carrera build() {
        if (nombre.trim().isEmpty()) {
            throw new IllegalStateException("El nombre de la carrera no puede estar vacio.");
        }
        if (duracion <= 0) {
            throw new IllegalStateException("La duracion no puede ser menor o igual a cero");
        }
        if (plan_de_estudio == null) {
            throw new IllegalStateException("Tiene que haber un plan de estudio");
        }
        return new Carrera(this);
    }

    public PlanDeEstudio getPlanDeEstudio() {
        return plan_de_estudio;
    }
}
