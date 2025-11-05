package org.example;

import org.example.excepciones.AdminNoPermitidoException;

public class Administrador extends Persona {
    public Administrador(int id, String nombre) throws AdminNoPermitidoException {
        super(id, nombre);
        if (nombre.equalsIgnoreCase("Daniela") ||
                nombre.equalsIgnoreCase("Valeria") ||
                nombre.equalsIgnoreCase("Valentina") ||
                nombre.equalsIgnoreCase("Isaac")) {
            throw new AdminNoPermitidoException(nombre);
        }
    }
}