package com.jtdesarrolloweb.ejercicio_empleado;

/**
 * Clase que representa a un Gerente, que es un tipo de Empleado.
 * Añade el atributo 'departamento' y métodos específicos para la gestión de equipos y asignación de tareas.
 */
public class Gerente extends Empleado {
    private String departamento;

    /**
     * Constructor para crear una nueva instancia de Gerente.
     * @param nombre El nombre del gerente.
     * @param edad La edad del gerente.
     * @param salario El salario inicial del gerente.
     * @param nivel El nivel del gerente (heredado de Empleado).
     * @param departamento El departamento que gestiona el gerente.
     */
    public Gerente(String nombre, int edad, double salario, int nivel, String departamento) {
        super(nombre, edad, salario, nivel);
        this.departamento = departamento;
    }

    /**
     * Obtiene el departamento que gestiona el gerente.
     * @return El nombre del departamento.
     */
    public String getDepartamento() {
        return departamento;
    }

    /**
     * Simula la acción de gestionar un equipo.
     */
    public void gestionarEquipo() {
        System.out.println(getNombre() + " está gestionando su equipo en el departamento de " + departamento + ".");
    }

    /**
     * Simula la acción de asignar tareas.
     */
    public String getTareasAsignadas() {
        return "Tareas asignadas por " + getNombre() + ".";
    }
}