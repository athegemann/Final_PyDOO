package models;

import models.builders.AlumnoBuilder;

import java.util.List;

public class Alumno {
    private static int cant_alumnos = 0;
    private int id;
    private String nombre;
    private String apellido;
    private int dni;
    private Carrera carrera;
    private List<Cursada> cursadas;

    public Alumno() {}

    public Alumno(AlumnoBuilder builder) {
        this.id = cant_alumnos;
        cant_alumnos++;
        this.nombre = builder.getNombre();
        this.apellido = builder.getApellido();
        this.dni = builder.getDni();
        this.carrera = builder.getCarrera();
        this.cursadas = builder.getCursadas();
    }

    public static int getCant_alumnos() {
        return cant_alumnos;
    }

    public static void setCant_alumnos(int cant_alumnos) {
        Alumno.cant_alumnos = cant_alumnos;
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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
    }

    public List<Cursada> getCursadas() {
        return cursadas;
    }

    public void setCursadas(List<Cursada> cursadas) {
        this.cursadas = cursadas;
    }
}
