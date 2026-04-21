package com.example;

public class Main {
    public static void main(String[] args) {

        CamionDeReparto camion = new CamionDeReparto("Camión Volvo", 10, 6);
        BuqueCarga buque = new BuqueCarga("Buque Titanic", 5000, 200);

        System.out.println("    CAMIÓN   ");
        camion.mostrarInfo();
        camion.transportar();
        camion.mostrarRuedas();

        System.out.println("    BUQUE   ");
        buque.mostrarInfo();
        buque.transportar();
        buque.mostrarContenedores();
    }
}