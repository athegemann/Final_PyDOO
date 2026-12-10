package models;

import models.builders.MateriaBuilder;

import java.util.List;

public class Materia {
    private static int cant_materias = 0;
    private int id;
    private String nombre;
    private int cuatrimestre;
    private boolean optativa;
    private boolean promocionable;
    private int cant_parciales;
    private int nota_aprobado;
    private int nota_promocion;
    private List<Materia> correlativas;

    public Materia() {}

    public Materia(MateriaBuilder builder) {
        this.id = cant_materias;
        cant_materias++;
        this.nombre = builder.getNombre();
        this.cuatrimestre = builder.getCuatrimestre();
        this.optativa = builder.isOptativa();
        this.promocionable = builder.isPromocionable();
        this.correlativas = builder.getCorrelativas();
        this.cant_parciales = builder.getCantParciales();
        this.nota_aprobado = builder.getNotaAprobado();
        this.nota_promocion = builder.getNotaPromocion();
    }

    public static int getCant_materias() {
        return cant_materias;
    }

    public static void setCant_materias(int cant_materias) {
        Materia.cant_materias = cant_materias;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCuatrimestre() {
        return cuatrimestre;
    }

    public void setCuatrimestre(int cuatrimestre) {
        this.cuatrimestre = cuatrimestre;
    }

    public boolean isOptativa() {
        return optativa;
    }

    public void setOptativa(boolean optativa) {
        this.optativa = optativa;
    }

    public boolean isPromocionable() {
        return promocionable;
    }

    public void setPromocionable(boolean promocionable) {
        this.promocionable = promocionable;
    }

    public int getCant_parciales() {
        return cant_parciales;
    }

    public void setCant_parciales(int cant_parciales) {
        this.cant_parciales = cant_parciales;
    }

    public int getNota_aprobado() {
        return nota_aprobado;
    }

    public void setNota_aprobado(int nota_aprobado) {
        this.nota_aprobado = nota_aprobado;
    }

    public int getNota_promocion() {
        return nota_promocion;
    }

    public void setNota_promocion(int nota_promocion) {
        this.nota_promocion = nota_promocion;
    }

    public List<Materia> getCorrelativas() {
        return correlativas;
    }

    public void setCorrelativas(List<Materia> correlativas) {
        this.correlativas = correlativas;
    }

    public void setId(int id) {
        this.id = id;
    }
}
