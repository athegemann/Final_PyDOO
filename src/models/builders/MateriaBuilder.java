package models.builders;

import models.Materia;

import java.util.ArrayList;
import java.util.List;

public class MateriaBuilder {
    private String nombre;
    private int cuatrimestre;
    private boolean optativa;
    private boolean promocionable;
    private int cant_parciales;
    private int nota_aprobado;
    private int nota_promocion;
    private final List<Materia> correlativas;

    public MateriaBuilder() {
        nombre = "";
        cuatrimestre = 0;
        optativa = false;
        promocionable = true;
        cant_parciales = 2;
        nota_aprobado = 4;
        nota_promocion = 7;
        correlativas = new ArrayList<>();
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCuatrimestre(int cuatrimestre) {
        this.cuatrimestre = cuatrimestre;
    }

    public void setOptativa(boolean optativa) {
        this.optativa = optativa;
    }

    public void setPromocionable(boolean promocionable) {
        this.promocionable = promocionable;
    }

    public void setNotaAprobado(int nota_aprobado) {
        this.nota_aprobado = nota_aprobado;
    }

    public void setNotaPromocion(int nota_promocion) {
        this.nota_promocion = nota_promocion;
    }

    public void setCantParciales(int cant_parciales) {
        this.cant_parciales = cant_parciales;
    }

    public void addCorrelativa(Materia materia) {
        if (materia == null) {
            throw new IllegalStateException("No se puede pasar una materia vacia.");
        } else {
            correlativas.add(materia);
        }
    }

    public Materia build() {
        if (nombre.trim().isEmpty()) {
            throw new IllegalStateException("El nombre de la materia no puede estar vacio.");
        }
        if (cuatrimestre <= 0) {
            throw new IllegalStateException("El cuatrimestre no puede estar vacio.");
        }
        if (cant_parciales <= 0) {
            throw new IllegalStateException("Tienen que haber parciales.");
        }
        if (nota_promocion <= 0 || nota_aprobado <= 0) {
            throw new IllegalStateException("Las notas minimas tienen que ser mayores a cero.");
        }
        if (nota_promocion < nota_aprobado) {
            throw new IllegalStateException("La nota de promocion no puede ser menor a la nota de aprobado.");
        }
        return new Materia(this);
    }

    public String getNombre() {
        return nombre;
    }

    public int getCuatrimestre() {
        return cuatrimestre;
    }

    public List<Materia> getCorrelativas() {
        return correlativas;
    }

    public boolean isOptativa() {
        return optativa;
    }

    public boolean isPromocionable() {
        return promocionable;
    }

    public int getCantParciales() {
        return cant_parciales;
    }

    public int getNotaAprobado() {
        return nota_aprobado;
    }

    public int getNotaPromocion() {
        return nota_promocion;
    }
}
