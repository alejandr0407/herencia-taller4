package com.example;

public abstract class Transporte {

    protected String nombre;
    protected double capacidad;

    public Transporte(String nombre, double capacidad) {
        this.nombre = nombre;
        this.capacidad = capacidad;
    }

    public abstract void transportar();

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Capacidad: " + capacidad + " toneladas");
    }
}