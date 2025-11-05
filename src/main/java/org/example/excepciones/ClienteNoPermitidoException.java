package org.example.excepciones;

public class ClienteNoPermitidoException extends Exception {
    public ClienteNoPermitidoException(String nombre) {
        super("No se le puede vender al ciente " + nombre);
    }
}
