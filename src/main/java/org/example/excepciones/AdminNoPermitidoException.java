package org.example.excepciones;

public class AdminNoPermitidoException extends Exception {
    public AdminNoPermitidoException(String nombre) {
        super("La persona " + nombre + " no puede ser administrador");
    }
}
