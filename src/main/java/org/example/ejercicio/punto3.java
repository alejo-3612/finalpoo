package org.example.ejercicio;
import java.util.Scanner;

public class punto3 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            double MAX_INT = 2147483647;

            while (true) {
                String a = sc.next();
                if (a.equals("0")) break;
                String op = sc.next();
                String b = sc.next();

                System.out.println(a + " " + op + " " + b);

                double num1 = Double.parseDouble(a);
                double num2 = Double.parseDouble(b);
                double resultado = 0;

                if (num1 > MAX_INT) {
                    System.out.println("first number too big");
                }
                if (num2 > MAX_INT) {
                    System.out.println("second number too big");
                }

                if (op.equals("+")) {
                    resultado = num1 + num2;
                } else if (op.equals("*")) {
                    resultado = num1 * num2;
                }

                if (resultado > MAX_INT) {
                    System.out.println("result too big");
                }
            }
        }
    }
