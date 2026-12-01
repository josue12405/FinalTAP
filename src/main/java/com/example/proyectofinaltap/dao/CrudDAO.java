package com.example.proyectofinaltap.dao;

import java.util.List;

/**
 * Interfaz genérica para operaciones CRUD estándar en la capa de acceso a datos.
 * Permite reutilizar contratos de persistencia tipados para cualquier entidad del modelo.
 *
 * @param <T> Tipo de entidad del modelo (Habitacion, Huesped, Usuario, etc.).
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public interface CrudDAO<T> {

    /**
     * Recupera todos los registros de la entidad {@code T} desde la base de datos.
     *
     * @return Lista tipada con los registros encontrados.
     */
    List<T> listarTodos();

    /**
     * Inserta una nueva instancia de la entidad {@code T} en la base de datos.
     *
     * @param entidad Objeto a persistir.
     * @return {@code true} si la inserción fue exitosa.
     */
    boolean insertar(T entidad);

    /**
     * Elimina un registro de la entidad {@code T} a partir de su identificador numérico.
     *
     * @param id Identificador único del registro.
     * @return {@code true} si el registro fue eliminado.
     */
    boolean eliminar(int id);
}