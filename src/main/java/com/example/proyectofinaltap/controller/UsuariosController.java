package com.example.proyectofinaltap.controller;

import com.example.proyectofinaltap.dao.UsuarioDAO;
import com.example.proyectofinaltap.factory.AlertaFactory;
import com.example.proyectofinaltap.model.Usuario;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * Controlador encargado de la administración de cuentas de usuario y asignación de roles
 * (Administrador y Recepcionista). Acceso restringido al perfil Administrador (RBAC).
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class UsuariosController {

    @FXML private TextField txtNombreCompleto;
    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private ComboBox<String> cmbRol;

    @FXML private TableView<Usuario> tablaUsuarios;
    @FXML private TableColumn<Usuario, Integer> colId;
    @FXML private TableColumn<Usuario, String> colNombre;
    @FXML private TableColumn<Usuario, String> colUsername;
    @FXML private TableColumn<Usuario, String> colRol;

    @FXML private Label lblEstado;
    @FXML private Button btnGuardar;
    @FXML private Button btnEliminar;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private Usuario usuarioActual;
    private Usuario usuarioSeleccionado = null;

    /**
     * Constructor por defecto del controlador de usuarios.
     */
    public UsuariosController() {
    }

    /**
     * Inicializa el selector de roles, las columnas de la tabla y carga los usuarios activos.
     */
    @FXML
    public void initialize() {
        cmbRol.getItems().addAll("Recepcionista", "Administrador");
        cmbRol.setValue("Recepcionista");

        colId.setCellValueFactory(new PropertyValueFactory<>("idUsuario"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colRol.setCellValueFactory(new PropertyValueFactory<>("rol"));

        tablaUsuarios.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            usuarioSeleccionado = newSel;
        });

        cargarTabla();
    }

    /**
     * Verifica que el usuario en sesión tenga rol Administrador para habilitar la edición.
     *
     * @param usuario Usuario autenticado actualmente.
     */
    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
        boolean esAdmin = usuario != null && "Administrador".equalsIgnoreCase(usuario.getRol());
        if (!esAdmin) {
            if (btnGuardar != null) btnGuardar.setDisable(true);
            if (btnEliminar != null) btnEliminar.setDisable(true);
            txtNombreCompleto.setDisable(true);
            txtUsername.setDisable(true);
            txtPassword.setDisable(true);
            cmbRol.setDisable(true);
            lblEstado.setText("Acceso restringido: solo un Administrador puede gestionar usuarios.");
        }
    }

    /**
     * Valida los datos del formulario y registra un nuevo empleado con contraseña cifrada en SHA-1.
     */
    @FXML
    private void guardarUsuario() {
        String nombre = txtNombreCompleto.getText().trim();
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();
        String rol = cmbRol.getValue();

        if (nombre.isEmpty() || username.isEmpty() || password.isEmpty() || rol == null) {
            AlertaFactory.mostrar(AlertaFactory.Tipo.ADVERTENCIA, "Campos incompletos",
                    "Completa nombre completo, usuario, contraseña y rol.");
            return;
        }

        if (password.length() < 4) {
            AlertaFactory.mostrar(AlertaFactory.Tipo.ADVERTENCIA, "Contraseña muy corta",
                    "La contraseña debe tener al menos 4 caracteres.");
            return;
        }

        Usuario nuevo = new Usuario(username, nombre, rol);
        if (usuarioDAO.insertar(nuevo, password)) {
            AlertaFactory.mostrar(AlertaFactory.Tipo.INFO, "Usuario registrado",
                    "Se creó la cuenta '" + username + "' con rol " + rol + " (contraseña cifrada en SHA-1).");
            lblEstado.setText("Usuario '" + username + "' registrado correctamente.");
            limpiarFormulario();
            cargarTabla();
        } else {
            AlertaFactory.mostrar(AlertaFactory.Tipo.ERROR, "Error al registrar",
                    "No se pudo crear el usuario. Verifica que el nombre de usuario '" + username + "' no esté repetido.");
        }
    }

    /**
     * Elimina el usuario seleccionado evitando borrar la sesión activa o el administrador principal.
     */
    @FXML
    private void eliminarUsuario() {
        if (usuarioSeleccionado == null) {
            AlertaFactory.mostrar(AlertaFactory.Tipo.ADVERTENCIA, "Selección requerida",
                    "Selecciona un usuario de la tabla para eliminar.");
            return;
        }

        if ("admin".equalsIgnoreCase(usuarioSeleccionado.getUsername())) {
            AlertaFactory.mostrar(AlertaFactory.Tipo.ERROR, "Acción no permitida",
                    "No se puede eliminar la cuenta principal 'admin' del sistema.");
            return;
        }

        if (usuarioActual != null && usuarioSeleccionado.getIdUsuario() == usuarioActual.getIdUsuario()) {
            AlertaFactory.mostrar(AlertaFactory.Tipo.ADVERTENCIA, "Sesión activa",
                    "No puedes eliminar tu propio usuario mientras tienes la sesión abierta.");
            return;
        }

        if (usuarioDAO.eliminar(usuarioSeleccionado.getIdUsuario())) {
            AlertaFactory.mostrar(AlertaFactory.Tipo.INFO, "Usuario eliminado",
                    "La cuenta '" + usuarioSeleccionado.getUsername() + "' fue eliminada.");
            lblEstado.setText("Usuario eliminado.");
            limpiarFormulario();
            cargarTabla();
        } else {
            AlertaFactory.mostrar(AlertaFactory.Tipo.ERROR, "No se pudo eliminar",
                    "El usuario tiene reservaciones registradas en el historial y no puede eliminarse.");
        }
    }

    /**
     * Limpia los campos del formulario de alta de usuarios.
     */
    @FXML
    private void limpiarFormulario() {
        usuarioSeleccionado = null;
        txtNombreCompleto.clear();
        txtUsername.clear();
        txtPassword.clear();
        cmbRol.setValue("Recepcionista");
        tablaUsuarios.getSelectionModel().clearSelection();
    }

    private void cargarTabla() {
        tablaUsuarios.setItems(FXCollections.observableArrayList(usuarioDAO.listarTodos()));
    }
}