package org.example;

import org.example.excepciones.AdminNoPermitidoException;
import org.example.excepciones.ClienteNoPermitidoException;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    public static void menu() {

        System.out.println("----MENU----");
        System.out.println("Ingrese la opcion que desea");
        System.out.println("1. Insertar Cliente");
        System.out.println("2. Insertar Administrador");
        System.out.println("3. Salir");
    }

    public static void main(String[] args) throws ClienteNoPermitidoException {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        menu();
        opcion = Integer.parseInt(sc.nextLine());
        boolean salir = false;
        while (!salir) {
            switch (opcion) {
                case 1:
                    try {
                        System.out.println("ID: ");
                        int id = sc.nextInt();
                        System.out.println("Ingrese el nombre del Cliente");
                        String nombre = sc.nextLine();
                        System.out.println();
                        System.out.print("Monto de compra: ");
                        BigDecimal monto = new BigDecimal(sc.nextLine());

                        Cliente c = new Cliente(id, nombre, monto);
                    } catch (ClienteNoPermitidoException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.println("ID: ");
                        int idD = sc.nextInt();
                        System.out.println("Ingrese el nombre del Administrador");
                        String nombreAdmin = sc.nextLine();
                        Administrador admin = new Administrador(idD, nombreAdmin);
                    } catch (AdminNoPermitidoException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    salir = true;
                    break;
                default:
                    System.out.println("opcion invalida");
            }
        }


    }
}
