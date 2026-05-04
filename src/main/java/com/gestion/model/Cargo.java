package com.gestion.model;

/**
 * Modelo de la entidad Cargo.
 */
public class Cargo {
    private int id;
    private String nombre;
    private String nivelSalarial;

    public Cargo() {}

    public Cargo(int id, String nombre, String nivelSalarial) {
        this.id = id;
        this.nombre = nombre;
        this.nivelSalarial = nivelSalarial;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNivelSalarial() { return nivelSalarial; }
    public void setNivelSalarial(String nivelSalarial) { this.nivelSalarial = nivelSalarial; }

    @Override
    public String toString() { return nombre; }
}
