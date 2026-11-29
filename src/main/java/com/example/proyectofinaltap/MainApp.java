package com.example.proyectofinaltap;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Clase principal de JavaFX que carga la vista inicial de inicio de sesión
 * y configura la ventana primaria del sistema hotelero.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class MainApp extends Application {

    /**
     * Inicializa y muestra el escenario principal de la interfaz gráfica.
     *
     * @param stage Escenario principal proporcionado por JavaFX.
     * @throws Exception Si ocurre un error al cargar el archivo FXML inicial.
     */
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Gestión Hotelera - Iniciar Sesión");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    /**
     * Método auxiliar de arranque directo de JavaFX.
     *
     * @param args Argumentos de ejecución.
     */
    public static void main(String[] args) {
        launch();
    }
}