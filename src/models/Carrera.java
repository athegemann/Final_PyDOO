package models;

import models.builders.CarreraBuilder;

import java.util.List;

public class Carrera {
    private static int cant_carreras = 0;
    private int id;
    private String nombre;
    private int duracion;
    private PlanDeEstudio plan_de_estudio;
    private List<Materia> materias;

    public Carrera() {}

    public Carrera(CarreraBuilder builder) {
        this.id = cant_carreras;
        cant_carreras++;
        this.nombre = builder.getNombre();
        this.duracion = builder.getDuracion();
        this.materias = builder.getMaterias();
        this.plan_de_estudio = builder.getPlanDeEstudio();
    }

    public static int getCant_carreras() {
        return cant_carreras;
    }

    public static void setCant_carreras(int cant_carreras) {
        Carrera.cant_carreras = cant_carreras;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public PlanDeEstudio getPlan_de_estudio() {
        return plan_de_estudio;
    }

    public void setPlan_de_estudio(PlanDeEstudio plan_de_estudio) {
        this.plan_de_estudio = plan_de_estudio;
    }

    public List<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(List<Materia> materias) {
        this.materias = materias;
    }
}
