package com.example.proyectofinaltap.dao;

import com.example.proyectofinaltap.model.Usuario;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;

/**
 * Objeto de Acceso a Datos (DAO) encargado de la autenticación segura mediante
 * hashing criptográfico SHA-256 y la gestión de cuentas de usuario.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class UsuarioDAO {

    /**
     * Valida las credenciales de un usuario comparando el hash SHA-256 de la contraseña.
     *
     * @param username      Nombre de usuario ingresado.
     * @param passwordPlano Contraseña en texto plano ingresada en el formulario.
     * @return Objeto {@link Usuario} si las credenciales son válidas; {@code null} si fallan.
     */
    public Usuario autenticar(String username, String passwordPlano) {
        String sql = "SELECT id_usuario, username, nombre_completo, rol " +
                "FROM usuarios WHERE username = ? AND password_sha256 = ?";
        Connection con = ConexionMySQL.getInstancia();

        if (con == null) return null;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, encriptarSHA256(passwordPlano));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                            rs.getInt("id_usuario"),
                            rs.getString("username"),
                            rs.getString("nombre_completo"),
                            rs.getString("rol")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al autenticar usuario: " + e.getMessage());
        }
        return null;
    }

    /**
     * Lista todos los usuarios registrados ordenados por identificador.
     *
     * @return Lista de {@link Usuario}.
     */
    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id_usuario, username, nombre_completo, rol FROM usuarios ORDER BY id_usuario ASC";
        Connection con = ConexionMySQL.getInstancia();

        if (con == null) return lista;

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("username"),
                        rs.getString("nombre_completo"),
                        rs.getString("rol")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar usuarios: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Registra un nuevo usuario almacenando su contraseña en formato SHA-256.
     *
     * @param u             Datos del usuario.
     * @param passwordPlano Contraseña sin encriptar.
     * @return {@code true} si se insertó correctamente.
     */
    public boolean insertar(Usuario u, String passwordPlano) {
        String sql = "INSERT INTO usuarios (username, password_sha256, nombre_completo, rol) VALUES (?, ?, ?, ?)";
        Connection con = ConexionMySQL.getInstancia();

        if (con == null) return false;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getUsername());
            ps.setString(2, encriptarSHA256(passwordPlano));
            ps.setString(3, u.getNombreCompleto());
            ps.setString(4, u.getRol());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar usuario: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina una cuenta de usuario por su identificador.
     *
     * @param idUsuario ID del usuario a eliminar.
     * @return {@code true} si fue eliminado.
     */
    public boolean eliminar(int idUsuario) {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        Connection con = ConexionMySQL.getInstancia();

        if (con == null) return false;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }

    /**
     * Genera el resumen criptográfico SHA-256 en formato hexadecimal de 64 caracteres.
     *
     * @param texto Cadena en texto plano a encriptar.
     * @return Hash SHA-256 en minúsculas.
     */
    public String encriptarSHA256(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(texto.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Algoritmo SHA-256 no disponible", e);
        }
    }
}