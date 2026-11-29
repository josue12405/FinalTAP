package com.example.proyectofinaltap.model;

import java.time.LocalDate;

/**
 * Modelo que representa una reservación de estancia vinculando un huésped,
 * una habitación y el usuario del sistema que registró la operación.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class Reservacion {
    private int idReservacion;
    private int idHuesped;
    private int idHabitacion;
    private int idUsuario;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private String estado;
    private double total;

    private String nombreHuesped;
    private String numeroHabitacion;
    private String nombreUsuario;

    /** Constructor vacío por defecto. */
    public Reservacion() {}

    /**
     * Constructor utilizado al crear una nueva reservación.
     *
     * @param idHuesped    ID del huésped titular.
     * @param idHabitacion ID de la habitación reservada.
     * @param idUsuario    ID del empleado que atiende.
     * @param fechaEntrada Fecha de ingreso (Check-In).
     * @param fechaSalida  Fecha de salida (Check-Out).
     * @param estado       Estado inicial (Reservada).
     * @param total        Importe total calculado por las noches.
     */
    public Reservacion(int idHuesped, int idHabitacion, int idUsuario, LocalDate fechaEntrada, LocalDate fechaSalida, String estado, double total) {
        this.idHuesped = idHuesped;
        this.idHabitacion = idHabitacion;
        this.idUsuario = idUsuario;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.estado = estado;
        this.total = total;
    }

    public int getIdReservacion() { return idReservacion; }
    public void setIdReservacion(int idReservacion) { this.idReservacion = idReservacion; }

    public int getIdHuesped() { return idHuesped; }
    public void setIdHuesped(int idHuesped) { this.idHuesped = idHuesped; }

    public int getIdHabitacion() { return idHabitacion; }
    public void setIdHabitacion(int idHabitacion) { this.idHabitacion = idHabitacion; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public LocalDate getFechaEntrada() { return fechaEntrada; }
    public void setFechaEntrada(LocalDate fechaEntrada) { this.fechaEntrada = fechaEntrada; }

    public LocalDate getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(LocalDate fechaSalida) { this.fechaSalida = fechaSalida; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public String getNombreHuesped() { return nombreHuesped; }
    public void setNombreHuesped(String nombreHuesped) { this.nombreHuesped = nombreHuesped; }

    public String getNumeroHabitacion() { return numeroHabitacion; }
    public void setNumeroHabitacion(String numeroHabitacion) { this.numeroHabitacion = numeroHabitacion; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }
}