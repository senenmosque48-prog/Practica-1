
package com.mycompany.claseBanco;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Crear usuario y cuenta
        System.out.print("Ingrese su nombre de usuario: ");
        String nombreUsuario = scanner.nextLine();

        Persona_1 persona = new Persona_1(nombreUsuario);
        saldoPersona saldo = new saldoPersona(100000, persona); // saldo inicial
        claseBanco cuenta = new claseBanco("CUENTA001", saldo, persona);

        System.out.println("\nBienvenido al cajero automático, " + persona.getnombre());
        System.out.println("¿Qué desea hacer?");
        System.out.println("1. Retirar");
        System.out.println("2. Consignar");
        int opcion = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer

        switch (opcion) {
            case 1:
                System.out.println("¿Dónde desea retirar?");
                System.out.println("1. Nequi");
                System.out.println("2. Banco Cock");
                int banco = scanner.nextInt();

                System.out.print("¿Cuánto desea retirar?: ");
                double cantidadRetiro = scanner.nextDouble();

                if (banco == 1) {
                    nequi nequi = new nequi(cuenta);
                    nequi.retiro(cantidadRetiro);
                } else if (banco == 2) {
                    banco_cock bancoCock = new banco_cock(cuenta);
                    bancocock.retiro(cantidadRetiro);
                } else {
                    System.out.println("Opción inválida.");
                }
                break;

            case 2:
                System.out.print("¿Cuánto desea consignar?: ");
                double cantidadConsignar = scanner.nextDouble();
                double nuevoSaldo = cuenta.getSaldo().getMonto() + cantidadConsignar;
                cuenta.getSaldo().setMonto(nuevoSaldo);
                System.out.println("Consignación exitosa. Nuevo saldo: " + nuevoSaldo);
                break;

            default:
                System.out.println("Opción inválida.");
        }

        System.out.println("\nInformación de la cuenta:");
        System.out.println(persona.setmostrarinfo());
        System.out.println("Saldo actual: " + cuenta.getSaldo().getMonto());
    }
}
