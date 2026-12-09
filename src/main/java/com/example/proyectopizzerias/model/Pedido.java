package com.example.proyectopizzerias.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pedido {
    private final int id;
    private final String cliente;
    private final String pizza;
    private final LocalDateTime fecha;
    private String estado;

    public Pedido(int id, String cliente, String pizza, LocalDateTime fecha, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.pizza = pizza;
        this.fecha = fecha;
        this.estado = estado;
    }

    public int getId() { return id; }
    public String getCliente() { return cliente; }
    public String getPizza() { return pizza; }
    public LocalDateTime getFecha() { return fecha; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getFechaTexto() {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
}