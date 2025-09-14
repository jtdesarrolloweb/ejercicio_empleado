package com.jtdesarrolloweb.ejercicio_empleado;

/**
 * Clase base que representa a un empleado genérico en el sistema.
 * Contiene atributos comunes como nombre, edad, salario y nivel.
 * Permite aumentar el salario del empleado bajo ciertas condiciones.
 */
public class Empleado {
    private String nombre;
    private int edad;
    private double salario;
    private int nivel;
    private boolean salarioIncrementado; // Nuevo atributo para indicar si el salario ha sido incrementado

    /**
     * Constructor para crear una nueva instancia de Empleado.
     * @param nombre El nombre del empleado.
     * @param edad La edad del empleado.
     * @param salario El salario inicial del empleado.
     * @param nivel El nivel del empleado (1: Junior, 2: Semi-Senior, 3: Senior).
     */
    public Empleado(String nombre, int edad, double salario, int nivel) {
        this.nombre = nombre;
        this.edad = edad;
        this.salario = salario;
        this.nivel = nivel;
        this.salarioIncrementado = false; // Inicialmente, el salario no ha sido incrementado
    }

    // Métodos getter para acceder a los atributos del empleado.
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getSalario() {
        return salario;
    }

    public int getNivel() {
        return nivel;
    }

    /**
     * Verifica si el salario ha sido incrementado.
     * @return true si el salario ha sido incrementado, false en caso contrario.
     */
    public boolean isSalarioIncrementado() {
        return salarioIncrementado;
    }

    /**
     * Establece el estado de incremento de salario.
     * @param salarioIncrementado true si el salario ha sido incrementado, false en caso contrario.
     */
    public void setSalarioIncrementado(boolean salarioIncrementado) {
        this.salarioIncrementado = salarioIncrementado;
    }

    /**
     * Aumenta el salario del empleado si el incremento es válido y no excede el límite permitido
     * según el nivel del empleado. El límite es del 3% para nivel 1 y 10% para niveles 2 y 3.
     * @param incremento El monto o porcentaje de aumento a aplicar al salario.
     */
    public void aumentarSalario(double incremento) {
        double limiteIncremento;
        switch (this.nivel) {
            case 1:
                limiteIncremento = this.salario * 0.03; // Junior: 3%
                break;
            case 2:
                limiteIncremento = this.salario * 0.10; // Semi-Senior: 10%
                break;
            case 3:
                limiteIncremento = this.salario * 0.10; // Senior: 10%
                break;
            default:
                limiteIncremento = this.salario * 0.10; // Default: 10%
                break;
        }

        if (incremento > 0 && incremento <= limiteIncremento) {
            this.salario += incremento;
            this.salarioIncrementado = true; // Marcar que el salario ha sido incrementado
            System.out.println("Salario aumentado en: " + incremento + ". Nuevo salario: " + this.salario);
        } else {
            System.out.println("El incremento de salario no es válido. Debe ser positivo y no exceder el " + (limiteIncremento / this.salario * 100) + "% del salario actual para su nivel.");
            this.salarioIncrementado = false; // Asegurarse de que no esté marcado si no hubo incremento válido
        }
    }
}