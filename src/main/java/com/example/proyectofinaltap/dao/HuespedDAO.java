package com.example.proyectofinaltap.dao;

import com.example.proyectofinaltap.model.Huesped;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Objeto de Acceso a Datos (DAO) para administrar los registros de la tabla {@code huespedes}.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class HuespedDAO {

    /**
     * Lista todos los huéspedes registrados del más reciente al más antiguo.
     *
     * @return Lista de objetos {@link Huesped}.
     */
    public List<Huesped> listarTodos() {
        List<Huesped> lista = new ArrayList<>();
        String sql = "SELECT id_huesped, nombre, telefono, correo FROM huespedes ORDER BY id_huesped DESC";
        Connection con = ConexionMySQL.getInstancia();

        if (con == null) return lista;

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Huesped(
                        rs.getInt("id_huesped"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar huéspedes: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Registra un nuevo huésped en la base de datos.
     *
     * @param h Objeto {@link Huesped} a insertar.
     * @return {@code true} si el registro fue exitoso.
     */
    public boolean insertar(Huesped h) {
        String sql = "INSERT INTO huespedes (nombre, telefono, correo) VALUES (?, ?, ?)";
        Connection con = ConexionMySQL.getInstancia();

        if (con == null) return false;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, h.getNombre());
            ps.setString(2, h.getTelefono());
            ps.setString(3, h.getCorreo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar huésped: " + e.getMessage());
            return false;
        }
    }

    /**
     * Actualiza los datos de contacto de un huésped existente.
     *
     * @param h Objeto {@link Huesped} con la información actualizada.
     * @return {@code true} si se actualizó correctamente.
     */
    public boolean actualizar(Huesped h) {
        String sql = "UPDATE huespedes SET nombre = ?, telefono = ?, correo = ? WHERE id_huesped = ?";
        Connection con = ConexionMySQL.getInstancia();

        if (con == null) return false;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, h.getNombre());
            ps.setString(2, h.getTelefono());
            ps.setString(3, h.getCorreo());
            ps.setInt(4, h.getIdHuesped());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar huésped: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un huésped siempre que no tenga reservaciones asociadas.
     *
     * @param idHuesped Identificador único del huésped.
     * @return {@code true} si fue eliminado.
     */
    public boolean eliminar(int idHuesped) {
        String sql = "DELETE FROM huespedes WHERE id_huesped = ?";
        Connection con = ConexionMySQL.getInstancia();

        if (con == null) return false;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idHuesped);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar huésped: " + e.getMessage());
            return false;
        }
    }
}