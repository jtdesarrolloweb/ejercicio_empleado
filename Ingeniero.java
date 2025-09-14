package com.jtdesarrolloweb.ejercicio_empleado;

/**
 * Clase que representa a un Ingeniero, que es un tipo de Empleado.
 * Añade el atributo 'proyecto' y métodos específicos para la gestión de proyectos.
 */
public class Ingeniero extends Empleado {
    private String proyecto;

    /**
     * Constructor para crear una nueva instancia de Ingeniero.
     * @param nombre El nombre del ingeniero.
     * @param edad La edad del ingeniero.
     * @param salario El salario inicial del ingeniero.
     * @param nivel El nivel del ingeniero (heredado de Empleado).
     * @param proyecto El proyecto en el que trabaja el ingeniero.
     */
    public Ingeniero(String nombre, int edad, double salario, int nivel, String proyecto) {
        super(nombre, edad, salario, nivel);
        this.proyecto = proyecto;
    }

    /**
     * Obtiene el proyecto en el que trabaja el ingeniero.
     * @return El nombre del proyecto.
     */
    public String getProyecto() {
        return proyecto;
    }

    /**
     * Simula la acción de desarrollar código.
     */
    public void desarrollarCodigo() {
        System.out.println(getNombre() + " está desarrollando código para el proyecto " + proyecto + ".");
    }

    /**
     * Simula la acción de realizar pruebas.
     */
    public void realizarPruebas() {
        System.out.println(getNombre() + " está realizando pruebas en el proyecto " + proyecto + ".");
    }
}