package com.example.proyectofinaltap.controller;

import com.example.proyectofinaltap.dao.HabitacionDAO;
import com.example.proyectofinaltap.dao.ReservacionDAO;
import com.example.proyectofinaltap.model.Habitacion;
import com.example.proyectofinaltap.model.Usuario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

/**
 * Controlador principal del panel de navegación (Dashboard).
 * Gestiona el cambio dinámico de vistas, la propagación del usuario autenticado,
 * el control de acceso por roles (RBAC) y las gráficas estadísticas con JavaFX Charts.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class DashboardController {

    @FXML private Label lblTituloSeccion;
    @FXML private Label lblUsuarioActivo;
    @FXML private Label lblPlaceholder;
    @FXML private StackPane contenedorCentral;

    @FXML private Button btnHabitaciones;
    @FXML private Button btnHuespedes;
    @FXML private Button btnReservaciones;
    @FXML private Button btnEstadisticas;
    @FXML private Button btnUsuarios;

    private Usuario usuarioActual;
    private final HabitacionDAO habitacionDAO = new HabitacionDAO();
    private final ReservacionDAO reservacionDAO = new ReservacionDAO();

    private static final String ESTILO_ACTIVO = "-fx-background-color: #1e3a8a; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand; -fx-padding: 0 15 0 15;";
    private static final String ESTILO_INACTIVO = "-fx-background-color: transparent; -fx-text-fill: #cbd5e1; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand; -fx-padding: 0 15 0 15;";

    /**
     * Inicializa el Dashboard cargando por defecto la vista de habitaciones.
     */
    @FXML
    public void initialize() {
        mostrarHabitaciones();
    }

    /**
     * Establece el usuario autenticado en el encabezado y aplica visibilidad por rol (RBAC).
     *
     * @param usuario Objeto Usuario recuperado tras la validación SHA-1.
     */
    public void setUsuario(Usuario usuario) {
        this.usuarioActual = usuario;
        if (usuario != null) {
            lblUsuarioActivo.setText(usuario.getNombreCompleto() + " • " + usuario.getRol());
            boolean esAdmin = "Administrador".equalsIgnoreCase(usuario.getRol());
            if (btnUsuarios != null) {
                btnUsuarios.setVisible(esAdmin);
                btnUsuarios.setManaged(esAdmin);
            }
            mostrarHabitaciones();
        }
    }

    /**
     * Carga el módulo de gestión de habitaciones en el contenedor central.
     */
    @FXML
    private void mostrarHabitaciones() {
        activarBoton(btnHabitaciones);
        lblTituloSeccion.setText("Gestión de Habitaciones");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/proyectofinaltap/habitaciones-view.fxml"));
            Node vista = loader.load();
            HabitacionesController ctrl = loader.getController();
            ctrl.setUsuarioActual(usuarioActual);
            contenedorCentral.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Carga el módulo del directorio de huéspedes en el contenedor central.
     */
    @FXML
    private void mostrarHuespedes() {
        activarBoton(btnHuespedes);
        lblTituloSeccion.setText("Directorio de Huéspedes");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/proyectofinaltap/huespedes-view.fxml"));
            Node vista = loader.load();
            contenedorCentral.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Carga el módulo de control de reservaciones y estancias en el contenedor central.
     */
    @FXML
    private void mostrarReservaciones() {
        activarBoton(btnReservaciones);
        lblTituloSeccion.setText("Control de Reservaciones");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/proyectofinaltap/reservaciones-view.fxml"));
            Node vista = loader.load();
            ReservacionesController ctrl = loader.getController();
            ctrl.setUsuarioActual(usuarioActual);
            contenedorCentral.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Genera dinámicamente un panel con gráficas nativas de JavaFX (PieChart y BarChart)
     * mostrando el estado de ocupación del hotel y los ingresos confirmados.
     */
    @FXML
    private void mostrarEstadisticas() {
        if (btnEstadisticas != null) {
            activarBoton(btnEstadisticas);
        }
        lblTituloSeccion.setText("Reportes y Gráficas del Hotel");

        List<Habitacion> habitaciones = habitacionDAO.listarTodas();
        long disponibles = habitaciones.stream().filter(h -> "Disponible".equalsIgnoreCase(h.getEstado())).count();
        long ocupadas = habitaciones.stream().filter(h -> "Ocupada".equalsIgnoreCase(h.getEstado())).count();
        long limpieza = habitaciones.stream().filter(h -> "En Limpieza".equalsIgnoreCase(h.getEstado())).count();

        ObservableList<PieChart.Data> datosPastel = FXCollections.observableArrayList(
                new PieChart.Data("Disponibles (" + disponibles + ")", disponibles),
                new PieChart.Data("Ocupadas (" + ocupadas + ")", ocupadas),
                new PieChart.Data("En Limpieza (" + limpieza + ")", limpieza)
        );
        PieChart graficaEstado = new PieChart(datosPastel);
        graficaEstado.setTitle("Estado Actual de Habitaciones");
        graficaEstado.setLegendVisible(true);

        CategoryAxis ejeX = new CategoryAxis();
        ejeX.setLabel("Tipo de Habitación");
        NumberAxis ejeY = new NumberAxis();
        ejeY.setLabel("Cantidad");

        BarChart<String, Number> graficaTipos = new BarChart<>(ejeX, ejeY);
        graficaTipos.setTitle("Inventario por Tipo de Habitación");
        graficaTipos.setLegendVisible(false);

        long sencillas = habitaciones.stream().filter(h -> "Sencilla".equalsIgnoreCase(h.getTipo())).count();
        long dobles = habitaciones.stream().filter(h -> "Doble".equalsIgnoreCase(h.getTipo())).count();
        long suites = habitaciones.stream().filter(h -> "Suite".equalsIgnoreCase(h.getTipo())).count();

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.getData().add(new XYChart.Data<>("Sencilla", sencillas));
        serie.getData().add(new XYChart.Data<>("Doble", dobles));
        serie.getData().add(new XYChart.Data<>("Suite", suites));
        graficaTipos.getData().add(serie);

        double ingresosTotales = reservacionDAO.calcularIngresosTotales();
        Label lblResumen = new Label("Ingresos Totales Confirmados (Check-In / Finalizadas): $" + String.format("%.2f", ingresosTotales));
        lblResumen.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #0f766e; -fx-background-color: #ecfdf5; -fx-padding: 12 20 12 20; -fx-background-radius: 8;");

        HBox filaGraficas = new HBox(20, graficaEstado, graficaTipos);
        filaGraficas.setAlignment(Pos.CENTER);

        VBox layoutReportes = new VBox(18, lblResumen, filaGraficas);
        layoutReportes.setPadding(new Insets(20));
        layoutReportes.setAlignment(Pos.TOP_CENTER);

        contenedorCentral.getChildren().setAll(layoutReportes);
    }

    /**
     * Carga el módulo de administración de usuarios (solo visible para Administrador).
     */
    @FXML
    private void mostrarUsuarios() {
        if (btnUsuarios != null) {
            activarBoton(btnUsuarios);
        }
        lblTituloSeccion.setText("Gestión de Usuarios y Roles");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/proyectofinaltap/usuarios-view.fxml"));
            Node vista = loader.load();
            UsuariosController ctrl = loader.getController();
            ctrl.setUsuarioActual(usuarioActual);
            contenedorCentral.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Cierra la sesión actual y regresa a la pantalla de inicio de sesión.
     */
    @FXML
    private void cerrarSesion() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/proyectofinaltap/hello-view.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) contenedorCentral.getScene().getWindow();
            stage.setTitle("Gestión Hotelera - Iniciar Sesión");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void activarBoton(Button activo) {
        btnHabitaciones.setStyle(ESTILO_INACTIVO);
        btnHuespedes.setStyle(ESTILO_INACTIVO);
        btnReservaciones.setStyle(ESTILO_INACTIVO);
        if (btnEstadisticas != null) {
            btnEstadisticas.setStyle(ESTILO_INACTIVO);
        }
        if (btnUsuarios != null) {
            btnUsuarios.setStyle(ESTILO_INACTIVO);
        }
        activo.setStyle(ESTILO_ACTIVO);
    }
}