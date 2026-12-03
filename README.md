# Sistema de Gestión Hotelera "Grand Horizon"

Aplicación de escritorio desarrollada en **Java 23 + JavaFX** conectada a **MySQL 8.0** bajo la arquitectura **MVC + DAO**, diseñada para administrar habitaciones, directorio de huéspedes, reservaciones con validación de disponibilidad, control de estancias (Check-In / Check-Out), tarifas dinámicas y reportes estadísticos.

## Autor
* **Josué Abraham Barrera Jiménez** — Instituto Tecnológico de Celaya (TecNM)

## Arquitectura y Características Técnicas
* **Arquitectura MVC + DAO:** Separación modular en paquetes `model`, `dao`, `controller`, `factory`, `strategy` y vistas declarativas en `resources` (`.fxml`).
* **Autenticación Segura:** Inicio de sesión validado contra MySQL mediante cifrado criptográfico **SHA-1** y control de acceso basado en roles (**RBAC**: *Administrador* y *Recepcionista*).
* **Programación Genérica (`<T>`):** Interfaz `CrudDAO<T>` implementada por `HabitacionDAO`, `HuespedDAO` y `UsuarioDAO`.
* **4 Patrones de Diseño Implementados:**
  1. **Singleton (`dao/ConexionMySQL.java`):** Gestión de una única instancia de conexión JDBC hacia MySQL.
  2. **DAO (`dao/*DAO.java`):** Desacoplamiento de consultas SQL y transacciones atómicas (`commit` / `rollback`).
  3. **Factory Method (`factory/AlertaFactory.java`):** Creación estandarizada de diálogos de notificación (`Alert`) en JavaFX.
  4. **Strategy (`strategy/CalculoTarifaStrategy.java`):** Cálculo dinámico de tarifas (*Tarifa Estándar* vs. *Tarifa Estancia Larga* con 15% de descuento a partir de 3 noches).

## Estructura del Repositorio y Ramas Git
* `main`: Versión estable de producción.
* `develop`: Rama de integración continua.
* `feature/...`: Ramas de desarrollo por módulo (`feature/login`, `feature/dashboard`, `feature/reservaciones-seguridad`, `feature/patrones-genericos`).

```text
ProyectoFinalTAP/
├── javadoc/                  # Documentación técnica generada con JavaDoc
├── src/
│   └── main/
│       ├── java/com/example/proyectofinaltap/
│       │   ├── controller/   # Login, Dashboard (Gráficas), Habitaciones (RBAC), Huéspedes, Reservaciones
│       │   ├── dao/          # ConexionMySQL, CrudDAO<T>, HabitacionDAO, HuespedDAO, ReservacionDAO, UsuarioDAO
│       │   ├── factory/      # AlertaFactory (Patrón Factory Method)
│       │   ├── model/        # Habitacion, Huesped, Reservacion, Usuario
│       │   ├── strategy/     # CalculoTarifaStrategy, TarifaNormalStrategy, TarifaEstanciaLargaStrategy
│       │   ├── Launcher.java
│       │   └── MainApp.java
│       └── resources/com/example/proyectofinaltap/
│           └── *.fxml        # Vistas gráficas de JavaFX
├── hotel_db.sql              # Script de creación de base de datos y datos iniciales
└── pom.xml                   # Configuración y dependencias Maven