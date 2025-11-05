package org.example;

public abstract class Persona {
    private int id;
    private String nombre;

    public Persona(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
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
    protected String validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return "El nombre es invalido";
        }
        return nombre;
    }
}
