package models;

import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private static final Universidad INSTANCE = new Universidad();
    private List<Carrera> carreras;
    private List<Alumno> alumnos;

    public Universidad() {}

    public void inicializar() {
        carreras = new ArrayList<>();
        alumnos = new ArrayList<>();
    }

    public static Universidad getInstance() {
        return INSTANCE;
    }

    public void inscribirAlumno(Alumno alumno) {
        alumnos.add(alumno);
    }

    public void agregarCarrera(Carrera carrera) {
        carreras.add(carrera);
    }

    public List<Alumno> getAlumnos() {
        return alumnos;
    }

    public List<Carrera> getCarreras() {
        return carreras;
    }

    public void setAlumnos(List<Alumno> alumnos) {
        this.alumnos = alumnos;
    }

    public void setCarreras(List<Carrera> carreras) {
        this.carreras = carreras;
    }
}
