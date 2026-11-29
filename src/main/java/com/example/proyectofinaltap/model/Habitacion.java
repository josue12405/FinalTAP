package com.example.proyectofinaltap.model;

/**
 * Modelo que representa una habitación del hotel con su tarifa y estado operativo.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class Habitacion {
    private int idHabitacion;
    private String numero;
    private String tipo;
    private double precioNoche;
    private String estado;

    /** Constructor vacío por defecto. */
    public Habitacion() {}

    /**
     * Constructor completo con identificador de base de datos.
     *
     * @param idHabitacion Identificador único de la habitación.
     * @param numero       Número o código visible de la habitación.
     * @param tipo         Categoría (Sencilla, Doble, Suite).
     * @param precioNoche  Costo por noche en moneda local.
     * @param estado       Estado actual (Disponible, Ocupada, En Limpieza).
     */
    public Habitacion(int idHabitacion, String numero, String tipo, double precioNoche, String estado) {
        this.idHabitacion = idHabitacion;
        this.numero = numero;
        this.tipo = tipo;
        this.precioNoche = precioNoche;
        this.estado = estado;
    }

    /**
     * Constructor para registrar una habitación nueva antes de obtener su ID.
     *
     * @param numero      Número de la habitación.
     * @param tipo        Categoría de la habitación.
     * @param precioNoche Tarifa por noche.
     * @param estado      Estado inicial.
     */
    public Habitacion(String numero, String tipo, double precioNoche, String estado) {
        this.numero = numero;
        this.tipo = tipo;
        this.precioNoche = precioNoche;
        this.estado = estado;
    }

    public int getIdHabitacion() { return idHabitacion; }
    public void setIdHabitacion(int idHabitacion) { this.idHabitacion = idHabitacion; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public double getPrecioNoche() { return precioNoche; }
    public void setPrecioNoche(double precioNoche) { this.precioNoche = precioNoche; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Hab. " + numero + " - " + tipo + " ($" + String.format("%.2f", precioNoche) + "/noche)";
    }
}