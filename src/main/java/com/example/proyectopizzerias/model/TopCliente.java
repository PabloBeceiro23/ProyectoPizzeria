package com.example.proyectopizzerias.model;

public class TopCliente {
    private final int posicion;
    private final String nombre;
    private final int totalPizzas;

    public TopCliente(int posicion, String nombre, int totalPizzas) {
        this.posicion = posicion;
        this.nombre = nombre;
        this.totalPizzas = totalPizzas;
    }

    public int getPosicion() { return posicion; }
    public String getNombre() { return nombre; }
    public int getTotalPizzas() { return totalPizzas; }
}