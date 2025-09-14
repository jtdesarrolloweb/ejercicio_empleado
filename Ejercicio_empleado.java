/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.jtdesarrolloweb.ejercicio_empleado;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal que gestiona la aplicación de empleados.
 * Permite registrar diferentes tipos de empleados (General, Gerente, Ingeniero),
 * aumentar sus salarios y consultar la información de todos los trabajadores registrados.
 * @author JTDESARROLLOWEB
 */
public class Ejercicio_empleado {

    // Listas estáticas para almacenar los diferentes tipos de empleados.
    private static List<Empleado> empleados = new ArrayList<>();
    private static List<Gerente> gerentes = new ArrayList<>();
    private static List<Ingeniero> ingenieros = new ArrayList<>();

    public static void main(String[] args) {
        // Objeto Scanner para leer la entrada del usuario desde la consola.
        Scanner scanner = new Scanner(System.in);
        int opcion;

        // Bucle principal que muestra el menú y procesa las opciones del usuario.
        do {
            System.out.println("\n--- Menú Principal ---");
            System.out.println("1. Registrar Empleado");
            System.out.println("2. Aumentar Sueldo");
            System.out.println("3. Consultar Trabajadores");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            // Consumir el salto de línea pendiente después de leer el entero.
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    registrarEmpleado(scanner);
                    break;
                case 2:
                    aumentarSueldo(scanner);
                    break;
                case 3:
                    consultarTrabajadores();
                    break;
                case 0:
                    System.out.println("Saliendo del programa. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        } while (opcion != 0);

        // Cerrar el Scanner al finalizar el programa para liberar recursos.
        scanner.close();
    }

    /**
     * Permite al usuario registrar un nuevo empleado.
     * Solicita el tipo de empleado y sus datos correspondientes (nombre, edad, salario, nivel,
     * departamento para Gerente, especialidad para Ingeniero) y lo añade a la lista adecuada.
     * @param scanner Objeto Scanner para la entrada de datos del usuario.
     */
    private static void registrarEmpleado(Scanner scanner) {
        System.out.println("\n--- Registrar Empleado ---");
        System.out.println("Tipo de empleado a registrar:");
        System.out.println("1. Empleado General");
        System.out.println("2. Gerente");
        System.out.println("3. Ingeniero");
        System.out.print("Seleccione una opción: ");
        int tipoEmpleado = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea pendiente.

        System.out.print("Ingrese el nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese la edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea pendiente
        System.out.print("Ingrese el salario: ");
        double salario = scanner.nextDouble();
        System.out.println("Opciones de nivel de empleado: 1 (Junior), 2 (Semi-Senior), 3 (Senior)");
        System.out.print("Ingrese el nivel: ");
        int nivel = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea pendiente

        switch (tipoEmpleado) {
            case 1:
                empleados.add(new Empleado(nombre, edad, salario, nivel));
                System.out.println("Empleado General registrado con éxito.");
                break;
            case 2:
                System.out.print("Ingrese el departamento del gerente: ");
                String departamentoGerente = scanner.nextLine();
                gerentes.add(new Gerente(nombre, edad, salario, nivel, departamentoGerente));
                System.out.println("Gerente registrado con éxito.");
                break;
            case 3:
                System.out.print("Ingrese el proyecto del ingeniero: ");
                String proyectoIngeniero = scanner.nextLine();
                ingenieros.add(new Ingeniero(nombre, edad, salario, nivel, proyectoIngeniero));
                System.out.println("Ingeniero registrado con éxito.");
                break;
            default:
                System.out.println("Tipo de empleado no válido.");
        }
    }

    /**
     * Permite aumentar el sueldo de un trabajador existente.
     * El usuario selecciona el tipo de trabajador y su nombre,
     * luego ingresa el porcentaje de incremento.
     * @param scanner Objeto Scanner para la entrada de datos del usuario.
     */
    private static void aumentarSueldo(Scanner scanner) {
        System.out.println("\n--- Aumentar Sueldo ---");
        if (empleados.isEmpty() && gerentes.isEmpty() && ingenieros.isEmpty()) {
            System.out.println("No hay trabajadores registrados para aumentar sueldo.");
            return;
        }

        consultarTrabajadores(); // Mostrar la lista de trabajadores antes de pedir el nombre

        System.out.print("Ingrese el nombre del trabajador al que desea aumentar el sueldo: ");
        String nombreTrabajador = scanner.nextLine();

        System.out.print("Ingrese el incremento de salario (ej. 5.0 para 5%): ");
        double incremento = scanner.nextDouble();
        scanner.nextLine(); // Consumir el salto de línea pendiente.

        boolean encontrado = false;

        // Buscar en empleados generales
        for (Empleado emp : empleados) {
            if (emp.getNombre().equalsIgnoreCase(nombreTrabajador)) {
                emp.aumentarSalario(incremento);
                encontrado = true;
                break;
            }
        }

        // Si no se encontró, buscar en gerentes
        if (!encontrado) {
            for (Gerente ger : gerentes) {
                if (ger.getNombre().equalsIgnoreCase(nombreTrabajador)) {
                    ger.aumentarSalario(incremento);
                    encontrado = true;
                    break;
                }
            }
        }

        // Si no se encontró, buscar en ingenieros
        if (!encontrado) {
            for (Ingeniero ing : ingenieros) {
                if (ing.getNombre().equalsIgnoreCase(nombreTrabajador)) {
                    ing.aumentarSalario(incremento);
                    encontrado = true;
                    break;
                }
            }
        }

        if (!encontrado) {
            System.out.println("Trabajador con nombre '" + nombreTrabajador + "' no encontrado.");
        }
    }

    /**
     * Muestra la información detallada de todos los trabajadores registrados.
     * Organiza la visualización por tipo de empleado (Generales, Gerentes, Ingenieros).
     */
    private static void consultarTrabajadores() {
        System.out.println("\n--- Consultar Trabajadores ---");
        // Verifica si hay algún trabajador registrado en cualquiera de las listas.
        if (empleados.isEmpty() && gerentes.isEmpty() && ingenieros.isEmpty()) {
            System.out.println("No hay trabajadores registrados.");
            return;
        }

        System.out.println("\nEmpleados Generales:");
        if (empleados.isEmpty()) {
            System.out.println("  No hay empleados generales registrados.");
        } else {
            // Itera sobre la lista de empleados generales y muestra su información.
            for (Empleado emp : empleados) {
                System.out.println("  Nombre: " + emp.getNombre() + ", Edad: " + emp.getEdad() + ", Salario: " + emp.getSalario() + ", Nivel: " + emp.getNivel() + (emp.isSalarioIncrementado() ? ", Salario Incrementado: Sí" : ", Salario Incrementado: No"));
            }
        }

        System.out.println("\nGerentes:");
        if (gerentes.isEmpty()) {
            System.out.println("  No hay gerentes registrados.");
        } else {
            // Itera sobre la lista de gerentes y muestra su información, incluyendo el departamento.
            for (Gerente ger : gerentes) {
                System.out.println("  Nombre: " + ger.getNombre() + ", Edad: " + ger.getEdad() + ", Salario: " + ger.getSalario() + ", Departamento: " + ger.getDepartamento() + ", Nivel: " + ger.getNivel() + (ger.isSalarioIncrementado() ? ", Salario Incrementado: Sí" : ", Salario Incrementado: No"));
            }
        }

        System.out.println("\nIngenieros:");
        if (ingenieros.isEmpty()) {
            System.out.println("  No hay ingenieros registrados.");
        } else {
            // Itera sobre la lista de ingenieros y muestra su información, incluyendo el proyecto.
            for (Ingeniero ing : ingenieros) {
                System.out.println("  Nombre: " + ing.getNombre() + ", Edad: " + ing.getEdad() + ", Salario: " + ing.getSalario() + ", Proyecto: " + ing.getProyecto() + ", Nivel: " + ing.getNivel() + (ing.isSalarioIncrementado() ? ", Salario Incrementado: Sí" : ", Salario Incrementado: No"));
            }
        }
    }
}
