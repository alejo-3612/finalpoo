package org.example;

import org.example.excepciones.ClienteNoPermitidoException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona {
    private static List<Cliente> clientes = new ArrayList<>() ;
    private BigDecimal montoCompra;

    public Cliente(int id, String nombre, BigDecimal montoCompra) throws ClienteNoPermitidoException {
        super(id, nombre);
        if (nombre.equalsIgnoreCase("Brayan") || nombre.equalsIgnoreCase("Bryan")) {
            throw new ClienteNoPermitidoException(nombre);
        }

        this.montoCompra = montoCompra;

    }

    public BigDecimal getMontoCompra() {
        return montoCompra;
    }
    public static Cliente mayorCompra(List<Cliente> clientes) {
        Cliente mayor = clientes.get(0);

        for (Cliente c : clientes) {
            if (c.getMontoCompra().compareTo(mayor.getMontoCompra()) > 0) {
                mayor = c;
            }
        }
        return mayor;
    }
    public static BigDecimal promedioCompras(List<Cliente> clientes) {
        BigDecimal total = new BigDecimal("0");

        for (Cliente c : clientes) {
            total=total.add(c.getMontoCompra());
        }

        return total.divide(new BigDecimal(Integer.toString(clientes.size()))) ;
    }
}
