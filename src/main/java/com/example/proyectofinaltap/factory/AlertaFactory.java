package com.example.proyectofinaltap.factory;

import javafx.scene.control.Alert;

/**
 * Fábrica de cuadros de diálogo de JavaFX implementada bajo el patrón Factory Method.
 * Centraliza y estandariza la creación de alertas visuales en toda la aplicación.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class AlertaFactory {

    /**
     * Tipos de alerta soportados por la fábrica.
     */
    public enum Tipo {
        INFO, ADVERTENCIA, ERROR
    }

    /**
     * Constructor privado para evitar instanciación innecesaria.
     */
    private AlertaFactory() {
    }

    /**
     * Crea y configura una instancia de {@link Alert} según el tipo solicitado.
     *
     * @param tipo    Categoría de la alerta (INFO, ADVERTENCIA o ERROR).
     * @param titulo  Título de la ventana emergente.
     * @param mensaje Contenido descriptivo para el usuario.
     * @return Objeto {@link Alert} listo para mostrarse.
     */
    public static Alert crearAlerta(Tipo tipo, String titulo, String mensaje) {
        Alert.AlertType alertType = switch (tipo) {
            case INFO -> Alert.AlertType.INFORMATION;
            case ADVERTENCIA -> Alert.AlertType.WARNING;
            case ERROR -> Alert.AlertType.ERROR;
        };

        Alert alert = new Alert(alertType);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        return alert;
    }

    /**
     * Construye y despliega inmediatamente la alerta en pantalla.
     *
     * @param tipo    Categoría de la alerta.
     * @param titulo  Título de la ventana.
     * @param mensaje Mensaje detallado.
     */
    public static void mostrar(Tipo tipo, String titulo, String mensaje) {
        crearAlerta(tipo, titulo, mensaje).showAndWait();
    }
}