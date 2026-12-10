package models.builders;

import models.Alumno;
import models.Carrera;
import models.Cursada;

import java.util.ArrayList;
import java.util.List;

public class AlumnoBuilder {
    private String nombre;
    private String apellido;
    private int dni;
    private Carrera carrera;
    private List<Cursada> cursadas;

    public AlumnoBuilder() {
        this.nombre = "";
        this.apellido = "";
        this.dni = 0;
        this.carrera = null;
        this.cursadas = new ArrayList<>();
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getApellido() {
        return apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDni() {
        return dni;
    }

    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public List<Cursada> getCursadas() {
        return cursadas;
    }

    public Alumno build() {
        if (nombre.trim().isEmpty() || apellido.trim().isEmpty()) {
            throw new IllegalStateException("El nombre y apellido no pueden ir vacios.");
        }
        if (dni == 0) {
            throw new IllegalStateException("El alumno debe tener DNI.");
        }
        return new Alumno(this);
    }
}
