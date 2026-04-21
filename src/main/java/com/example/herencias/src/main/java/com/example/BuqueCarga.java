package com.example;

public class BuqueCarga extends Transporte {

    private int numeroContenedores;

    public BuqueCarga(String nombre, double capacidad, int numeroContenedores) {
        super(nombre, capacidad);
        this.numeroContenedores = numeroContenedores;
    }

    @Override
    public void transportar() {
        System.out.println("El buque está transportando carga por el mar.");
    }

    public void mostrarContenedores() {
        System.out.println("Contenedores: " + numeroContenedores);
    }
}