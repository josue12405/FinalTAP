package com.example.proyectofinaltap.dao;

import com.example.proyectofinaltap.model.Habitacion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Objeto de Acceso a Datos (DAO) para la entidad {@link Habitacion}.
 * Implementa {@link CrudDAO} para garantizar seguridad de tipos en operaciones CRUD.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class HabitacionDAO implements CrudDAO<Habitacion> {

    /**
     * Constructor por defecto de HabitacionDAO.
     */
    public HabitacionDAO() {
    }

    /**
     * Recupera todas las habitaciones ordenadas por número.
     *
     * @return Lista de habitaciones registradas.
     */
    public List<Habitacion> listarTodas() {
        List<Habitacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM habitaciones ORDER BY numero ASC";
        Connection conn = ConexionMySQL.getInstancia();
        if (conn == null) return lista;

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Habitacion(
                        rs.getInt("id_habitacion"),
                        rs.getString("numero"),
                        rs.getString("tipo"),
                        rs.getDouble("precio_noche"),
                        rs.getString("estado")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public List<Habitacion> listarTodos() {
        return listarTodas();
    }

    @Override
    public boolean insertar(Habitacion hab) {
        String sql = "INSERT INTO habitaciones (numero, tipo, precio_noche, estado) VALUES (?, ?, ?, ?)";
        Connection conn = ConexionMySQL.getInstancia();
        if (conn == null) return false;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hab.getNumero());
            ps.setString(2, hab.getTipo());
            ps.setDouble(3, hab.getPrecioNoche());
            ps.setString(4, hab.getEstado());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Actualiza los datos y el estado operativo de una habitación existente.
     *
     * @param hab Habitación con los valores actualizados.
     * @return {@code true} si se actualizó correctamente.
     */
    public boolean actualizar(Habitacion hab) {
        String sql = "UPDATE habitaciones SET numero = ?, tipo = ?, precio_noche = ?, estado = ? WHERE id_habitacion = ?";
        Connection conn = ConexionMySQL.getInstancia();
        if (conn == null) return false;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hab.getNumero());
            ps.setString(2, hab.getTipo());
            ps.setDouble(3, hab.getPrecioNoche());
            ps.setString(4, hab.getEstado());
            ps.setInt(5, hab.getIdHabitacion());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(int idHabitacion) {
        String sql = "DELETE FROM habitaciones WHERE id_habitacion = ?";
        Connection conn = ConexionMySQL.getInstancia();
        if (conn == null) return false;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idHabitacion);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}