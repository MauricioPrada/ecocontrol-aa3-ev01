package com.ecocontrol.model;

/**
 * Clase que representa una medición de contaminación
 * dentro del sistema EcoControl.
 *
 * Autor: Mauricio Prada
 */
public class Medicion {

    // Identificador de la medición
    private Long id;

    // Nombre de la planta industrial
    private String planta;

    // Tipo de contaminante medido
    private String contaminante;

    // Valor registrado de contaminación
    private double valor;

    // Estado de la medición (NORMAL o ALERTA)
    private String estado;

    /**
     * Constructor de la clase.
     */
    public Medicion(Long id, String planta, String contaminante, double valor) {
        this.id = id;
        this.planta = planta;
        this.contaminante = contaminante;
        this.valor = valor;
        this.estado = (valor > 100) ? "ALERTA" : "NORMAL";
    }

    // Métodos Getters

    public Long getId() {
        return id;
    }

    public String getPlanta() {
        return planta;
    }

    public String getContaminante() {
        return contaminante;
    }

    public double getValor() {
        return valor;
    }

    public String getEstado() {
        return estado;
    }
}