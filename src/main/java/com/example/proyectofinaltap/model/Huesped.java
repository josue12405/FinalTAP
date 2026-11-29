package com.example.proyectofinaltap.model;

/**
 * Modelo que representa a un huésped registrado en el directorio del hotel.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class Huesped {
    private int idHuesped;
    private String nombre;
    private String telefono;
    private String correo;

    /** Constructor vacío por defecto. */
    public Huesped() {}

    /**
     * Constructor completo con ID de base de datos.
     *
     * @param idHuesped Identificador único del huésped.
     * @param nombre    Nombre completo del huésped.
     * @param telefono  Número telefónico de contacto.
     * @param correo    Dirección de correo electrónico.
     */
    public Huesped(int idHuesped, String nombre, String telefono, String correo) {
        this.idHuesped = idHuesped;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    /**
     * Constructor para alta de un nuevo huésped.
     *
     * @param nombre   Nombre completo.
     * @param telefono Teléfono de contacto.
     * @param correo   Correo electrónico.
     */
    public Huesped(String nombre, String telefono, String correo) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    public int getIdHuesped() { return idHuesped; }
    public void setIdHuesped(int idHuesped) { this.idHuesped = idHuesped; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    @Override
    public String toString() {
        return idHuesped + " - " + nombre;
    }
}