package com.example;

public class CamionDeReparto extends Transporte {

    private int numeroRuedas;

    public CamionDeReparto(String nombre, double capacidad, int numeroRuedas) {
        super(nombre, capacidad);
        this.numeroRuedas = numeroRuedas;
    }

    @Override
    public void transportar() {
        System.out.println("El camión está transportando mercancía por carretera.");
    }

    public void mostrarRuedas() {
        System.out.println("Número de ruedas: " + numeroRuedas);
    }
}