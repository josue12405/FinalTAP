package com.example.proyectofinaltap.dao;

import com.example.proyectofinaltap.model.Huesped;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Objeto de Acceso a Datos (DAO) para la entidad {@link Huesped}.
 * Implementa el contrato genérico {@link CrudDAO}.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class HuespedDAO implements CrudDAO<Huesped> {

    /**
     * Constructor por defecto de HuespedDAO.
     */
    public HuespedDAO() {
    }

    @Override
    public List<Huesped> listarTodos() {
        List<Huesped> lista = new ArrayList<>();
        String sql = "SELECT * FROM huespedes ORDER BY nombre ASC";
        Connection conn = ConexionMySQL.getInstancia();
        if (conn == null) return lista;

        try (Statement st = conn.createStatement();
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
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public boolean insertar(Huesped huesped) {
        String sql = "INSERT INTO huespedes (nombre, telefono, correo) VALUES (?, ?, ?)";
        Connection conn = ConexionMySQL.getInstancia();
        if (conn == null) return false;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, huesped.getNombre());
            ps.setString(2, huesped.getTelefono());
            ps.setString(3, huesped.getCorreo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Actualiza los datos de contacto de un huésped registrado.
     *
     * @param huesped Huésped con los datos modificados.
     * @return {@code true} si se actualizó en MySQL.
     */
    public boolean actualizar(Huesped huesped) {
        String sql = "UPDATE huespedes SET nombre = ?, telefono = ?, correo = ? WHERE id_huesped = ?";
        Connection conn = ConexionMySQL.getInstancia();
        if (conn == null) return false;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, huesped.getNombre());
            ps.setString(2, huesped.getTelefono());
            ps.setString(3, huesped.getCorreo());
            ps.setInt(4, huesped.getIdHuesped());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(int idHuesped) {
        String sql = "DELETE FROM huespedes WHERE id_huesped = ?";
        Connection conn = ConexionMySQL.getInstancia();
        if (conn == null) return false;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idHuesped);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}