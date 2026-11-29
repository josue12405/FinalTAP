package com.example.proyectofinaltap.model;

/**
 * Modelo que representa a un usuario del sistema con credenciales y rol asignado (RBAC).
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class Usuario {
    private int idUsuario;
    private String username;
    private String nombreCompleto;
    private String rol;

    /** Constructor vacío por defecto. */
    public Usuario() {}

    /**
     * Constructor sin identificador de base de datos.
     *
     * @param username       Nombre de usuario para iniciar sesión.
     * @param nombreCompleto Nombre real del empleado.
     * @param rol            Rol asignado (Administrador o Recepcionista).
     */
    public Usuario(String username, String nombreCompleto, String rol) {
        this.username = username;
        this.nombreCompleto = nombreCompleto;
        this.rol = rol;
    }

    /**
     * Constructor completo recuperado tras la autenticación.
     *
     * @param idUsuario      Identificador único en la tabla usuarios.
     * @param username       Nombre de usuario.
     * @param nombreCompleto Nombre real del empleado.
     * @param rol            Rol asignado.
     */
    public Usuario(int idUsuario, String username, String nombreCompleto, String rol) {
        this.idUsuario = idUsuario;
        this.username = username;
        this.nombreCompleto = nombreCompleto;
        this.rol = rol;
    }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    @Override
    public String toString() {
        return nombreCompleto + " (" + rol + ")";
    }
}