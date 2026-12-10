package models;

import models.state.EstadoCursada;
import models.state.EstadoInscripto;

public class Cursada {
    private Alumno alumno;
    private Materia materia;
    private EstadoCursada estado;
    private int parcial_actual;
    private int[] notas_parciales;
    private int nota_final;

    public Cursada() {}

    public Cursada(Alumno alumno, Materia materia) {
        this.alumno = alumno;
        this.materia = materia;
        this.estado = EstadoInscripto.getInstance();
        this.parcial_actual = 0;
        this.notas_parciales = new int[materia.getCant_parciales()];
        this.nota_final = 0;
    }

    public void cargarParcial(int nota) {}
    public void cargarFinal(int nota) {}

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Materia getMateria() {
        return materia;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }

    public EstadoCursada getEstado() {
        return estado;
    }

    public void setEstado(EstadoCursada estado) {
        this.estado = estado;
    }

    public int[] getNotasParciales() {
        return notas_parciales;
    }

    public void setNotasParciales(int[] notas) {
        this.notas_parciales = notas;
    }

    public int getNotaFinal() {
        return nota_final;
    }

    public void setNotaFinal(int nota_final) {
        this.nota_final = nota_final;
    }

    public int getParcial_actual() {
        return parcial_actual;
    }

    public void setParcial_actual(int parcial_actual) {
        this.parcial_actual = parcial_actual;
    }

    public int[] getNotas_parciales() {
        return notas_parciales;
    }

    public void setNotas_parciales(int[] notas_parciales) {
        this.notas_parciales = notas_parciales;
    }

    public int getNota_final() {
        return nota_final;
    }

    public void setNota_final(int nota_final) {
        this.nota_final = nota_final;
    }
}
