# Sistema de Gestión de Reservaciones de Hotel — Grand Horizon (`ProyectoFinalTAP`)

Aplicación de escritorio desarrollada en **JavaFX** y **MySQL** bajo la arquitectura **MVC (Modelo-Vista-Controlador)** y el patrón **DAO (Data Access Object)**, diseñada para automatizar la administración de habitaciones, directorio de huéspedes, reservaciones, control de estancias (Check-In / Check-Out) y seguridad basada en roles.

---

## Características Principales

* **Seguridad y Control de Acceso (Java Security):**
  * Autenticación mediante hash criptográfico **SHA-256** (`MessageDigest` y `HexFormat`).
  * Prevención de inyección SQL utilizando **`PreparedStatement`** en todas las consultas parametrizadas.
  * Control de acceso basado en roles (**RBAC**): diferenciación de permisos entre **Administrador** y **Recepcionista**.
* **Arquitectura MVC + DAO y Patrones de Diseño:**
  * Patrón **Singleton** en `ConexionMySQL` para centralizar y reutilizar la conexión JDBC.
  * Separación estricta de responsabilidades en paquetes `model`, `dao`, `controller` y vistas declarativas `.fxml`.
* **Gestión de Reservaciones y Transacciones SQL:**
  * Validación automática de disponibilidad de habitaciones por rango de fechas (`fecha_entrada` y `fecha_salida`).
  * Cálculo dinámico de noches y costo total según tarifa por habitación.
  * Operaciones atómicas mediante **transacciones** (`setAutoCommit(false)`, `commit()`, `rollback()`) al realizar **Check-In**, **Check-Out** o **Cancelación**, sincronizando simultáneamente el estado de la reservación y de la habitación (`Disponible`, `Ocupada`, `En Limpieza`).

---

## Tecnologías Utilizadas

* **Lenguaje:** Java 17+ / Java 23
* **Interfaz Gráfica:** JavaFX (FXML)
* **Base de Datos:** MySQL 8.0 (`hotel_db`)
* **Gestor de Dependencias:** Maven (`mysql-connector-j`)
* **Control de Versiones:** Git & GitHub (flujo Git Flow: `main`, `develop`, `feature/*`)

---

## Estructura del Proyecto

```text
src/main/
├── java/com/example/proyectofinaltap/
│   ├── controller/     # LoginController, DashboardController, HabitacionesController, HuespedesController, ReservacionesController
│   ├── dao/            # ConexionMySQL (Singleton), UsuarioDAO, HabitacionDAO, HuespedDAO, ReservacionDAO
│   ├── model/          # Usuario, Habitacion, Huesped, Reservacion
│   ├── MainApp.java    # Punto de entrada de la aplicación JavaFX
│   └── Launcher.java   # Lanzador principal para ejecución con Maven/JRE
└── resources/com/example/proyectofinaltap/
    ├── login-view.fxml
    ├── dashboard-view.fxml
    ├── habitaciones-view.fxml
    ├── huespedes-view.fxml
    └── reservaciones-view.fxml