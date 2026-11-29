DROP DATABASE IF EXISTS hotel_db;
CREATE DATABASE hotel_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hotel_db;

-- ============================================================================
-- 1. CATÁLOGO DE ROLES
-- ============================================================================
CREATE TABLE roles (
                       id_rol INT AUTO_INCREMENT PRIMARY KEY,
                       nombre_rol VARCHAR(30) NOT NULL UNIQUE,
                       descripcion VARCHAR(150) NOT NULL
);

-- ============================================================================
-- 2. USUARIOS DEL SISTEMA (Compatible con UsuarioDAO - SHA-256)
-- ============================================================================
CREATE TABLE usuarios (
                          id_usuario INT AUTO_INCREMENT PRIMARY KEY,
                          username VARCHAR(50) NOT NULL UNIQUE,
                          password_sha256 VARCHAR(64) NOT NULL,
                          nombre_completo VARCHAR(100) NOT NULL,
                          rol VARCHAR(30) NOT NULL,
                          id_rol INT NULL,
                          CONSTRAINT fk_usuario_rol FOREIGN KEY (id_rol) REFERENCES roles(id_rol) ON DELETE SET NULL
);

-- ============================================================================
-- 3. EMPLEADOS (Información laboral vinculada a usuarios)
-- ============================================================================
CREATE TABLE empleados (
                           id_empleado INT AUTO_INCREMENT PRIMARY KEY,
                           id_usuario INT NOT NULL UNIQUE,
                           curp VARCHAR(18) NOT NULL UNIQUE,
                           telefono VARCHAR(20) NOT NULL,
                           turno VARCHAR(20) NOT NULL,
                           fecha_ingreso DATE NOT NULL,
                           CONSTRAINT fk_empleado_usuario FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE
);

-- ============================================================================
-- 4. CATÁLOGO DE TIPOS DE HABITACIÓN
-- ============================================================================
CREATE TABLE tipos_habitacion (
                                  id_tipo INT AUTO_INCREMENT PRIMARY KEY,
                                  nombre VARCHAR(30) NOT NULL UNIQUE,
                                  capacidad_personas INT NOT NULL,
                                  descripcion VARCHAR(150) NOT NULL
);

-- ============================================================================
-- 5. CATÁLOGO DE PISOS
-- ============================================================================
CREATE TABLE pisos (
                       id_piso INT AUTO_INCREMENT PRIMARY KEY,
                       numero_piso INT NOT NULL UNIQUE,
                       descripcion VARCHAR(100) NOT NULL
);

-- ============================================================================
-- 6. HABITACIONES (Compatible con HabitacionDAO)
-- ============================================================================
CREATE TABLE habitaciones (
                              id_habitacion INT AUTO_INCREMENT PRIMARY KEY,
                              numero VARCHAR(10) NOT NULL UNIQUE,
                              tipo VARCHAR(30) NOT NULL,
                              precio_noche DECIMAL(10,2) NOT NULL,
                              estado VARCHAR(25) NOT NULL DEFAULT 'Disponible',
                              id_tipo INT NULL,
                              id_piso INT NULL,
                              CONSTRAINT fk_hab_tipo FOREIGN KEY (id_tipo) REFERENCES tipos_habitacion(id_tipo) ON DELETE SET NULL,
                              CONSTRAINT fk_hab_piso FOREIGN KEY (id_piso) REFERENCES pisos(id_piso) ON DELETE SET NULL
);

-- ============================================================================
-- 7. CATÁLOGO DE AMENIDADES
-- ============================================================================
CREATE TABLE amenidades (
                            id_amenidad INT AUTO_INCREMENT PRIMARY KEY,
                            nombre VARCHAR(50) NOT NULL UNIQUE,
                            descripcion VARCHAR(120)
);

-- ============================================================================
-- 8. TABLA PUENTE N:M HABITACIÓN - AMENIDADES (3FN)
-- ============================================================================
CREATE TABLE habitacion_amenidades (
                                       id_habitacion INT NOT NULL,
                                       id_amenidad INT NOT NULL,
                                       PRIMARY KEY (id_habitacion, id_amenidad),
                                       CONSTRAINT fk_ha_habitacion FOREIGN KEY (id_habitacion) REFERENCES habitaciones(id_habitacion) ON DELETE CASCADE,
                                       CONSTRAINT fk_ha_amenidad FOREIGN KEY (id_amenidad) REFERENCES amenidades(id_amenidad) ON DELETE CASCADE
);

-- ============================================================================
-- 9. HUÉSPEDES (Compatible con HuespedDAO)
-- ============================================================================
CREATE TABLE huespedes (
                           id_huesped INT AUTO_INCREMENT PRIMARY KEY,
                           nombre VARCHAR(100) NOT NULL,
                           telefono VARCHAR(20) NOT NULL,
                           correo VARCHAR(100)
);

-- ============================================================================
-- 10. RESERVACIONES (Compatible con ReservacionDAO)
-- ============================================================================
CREATE TABLE reservaciones (
                               id_reservacion INT AUTO_INCREMENT PRIMARY KEY,
                               id_huesped INT NOT NULL,
                               id_habitacion INT NOT NULL,
                               id_usuario INT NOT NULL,
                               fecha_entrada DATE NOT NULL,
                               fecha_salida DATE NOT NULL,
                               estado VARCHAR(25) NOT NULL DEFAULT 'Reservada',
                               total DECIMAL(10,2) NOT NULL,
                               CONSTRAINT fk_res_huesped FOREIGN KEY (id_huesped) REFERENCES huespedes(id_huesped) ON DELETE RESTRICT,
                               CONSTRAINT fk_res_habitacion FOREIGN KEY (id_habitacion) REFERENCES habitaciones(id_habitacion) ON DELETE RESTRICT,
                               CONSTRAINT fk_res_usuario FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE RESTRICT
);

-- ============================================================================
-- 11. CATÁLOGO DE SERVICIOS ADICIONALES
-- ============================================================================
CREATE TABLE servicios_adicionales (
                                       id_servicio INT AUTO_INCREMENT PRIMARY KEY,
                                       nombre VARCHAR(60) NOT NULL UNIQUE,
                                       precio DECIMAL(10,2) NOT NULL
);

-- ============================================================================
-- 12. CONSUMOS POR RESERVACIÓN
-- ============================================================================
CREATE TABLE consumos_reservacion (
                                      id_consumo INT AUTO_INCREMENT PRIMARY KEY,
                                      id_reservacion INT NOT NULL,
                                      id_servicio INT NOT NULL,
                                      cantidad INT NOT NULL DEFAULT 1,
                                      subtotal DECIMAL(10,2) NOT NULL,
                                      CONSTRAINT fk_cons_reservacion FOREIGN KEY (id_reservacion) REFERENCES reservaciones(id_reservacion) ON DELETE CASCADE,
                                      CONSTRAINT fk_cons_servicio FOREIGN KEY (id_servicio) REFERENCES servicios_adicionales(id_servicio) ON DELETE RESTRICT
);

-- ============================================================================
-- 13. CATÁLOGO DE MÉTODOS DE PAGO
-- ============================================================================
CREATE TABLE metodos_pago (
                              id_metodo INT AUTO_INCREMENT PRIMARY KEY,
                              nombre VARCHAR(40) NOT NULL UNIQUE
);

-- ============================================================================
-- 14. PAGOS DE RESERVACIONES
-- ============================================================================
CREATE TABLE pagos (
                       id_pago INT AUTO_INCREMENT PRIMARY KEY,
                       id_reservacion INT NOT NULL,
                       id_metodo INT NOT NULL,
                       monto DECIMAL(10,2) NOT NULL,
                       fecha_pago DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       CONSTRAINT fk_pago_reservacion FOREIGN KEY (id_reservacion) REFERENCES reservaciones(id_reservacion) ON DELETE RESTRICT,
                       CONSTRAINT fk_pago_metodo FOREIGN KEY (id_metodo) REFERENCES metodos_pago(id_metodo) ON DELETE RESTRICT
);

-- ============================================================================
-- 15. FACTURAS EMITIDAS
-- ============================================================================
CREATE TABLE facturas (
                          id_factura INT AUTO_INCREMENT PRIMARY KEY,
                          id_pago INT NOT NULL UNIQUE,
                          rfc VARCHAR(13) NOT NULL,
                          razon_social VARCHAR(120) NOT NULL,
                          folio_fiscal VARCHAR(40) NOT NULL UNIQUE,
                          fecha_emision DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          CONSTRAINT fk_factura_pago FOREIGN KEY (id_pago) REFERENCES pagos(id_pago) ON DELETE RESTRICT
);

-- ============================================================================
-- 16. BITÁCORA DE MANTENIMIENTO Y LIMPIEZA
-- ============================================================================
CREATE TABLE mantenimiento_habitacion (
                                          id_mantenimiento INT AUTO_INCREMENT PRIMARY KEY,
                                          id_habitacion INT NOT NULL,
                                          id_empleado INT NOT NULL,
                                          tipo_servicio VARCHAR(40) NOT NULL,
                                          fecha DATE NOT NULL,
                                          observaciones VARCHAR(200),
                                          CONSTRAINT fk_mant_habitacion FOREIGN KEY (id_habitacion) REFERENCES habitaciones(id_habitacion) ON DELETE CASCADE,
                                          CONSTRAINT fk_mant_empleado FOREIGN KEY (id_empleado) REFERENCES empleados(id_empleado) ON DELETE RESTRICT
);

-- ============================================================================
-- DATOS INICIALES DE PRUEBA
-- ============================================================================
INSERT INTO roles (nombre_rol, descripcion) VALUES
                                                ('Administrador', 'Control total de tarifas, catálogo de habitaciones, usuarios y reportes.'),
                                                ('Recepcionista', 'Operación diaria de huéspedes, reservaciones, Check-In y Check-Out.');

-- admin / admin123 | recep / 123456
INSERT INTO usuarios (username, password_sha256, nombre_completo, rol, id_rol) VALUES
                                                                                   ('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'Administrador General', 'Administrador', 1),
                                                                                   ('recep', '8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92', 'Recepcionista Turno Matutino', 'Recepcionista', 2);

INSERT INTO empleados (id_usuario, curp, telefono, turno, fecha_ingreso) VALUES
                                                                             (1, 'BAJJ061211HGTRSA01', '4611002030', 'Completo', '2026-01-15'),
                                                                             (2, 'LOPE980520MGTRLN02', '4612003040', 'Matutino', '2026-02-01');

INSERT INTO tipos_habitacion (nombre, capacidad_personas, descripcion) VALUES
                                                                           ('Sencilla', 2, 'Cama matrimonial, escritorio ejecutivo y baño privado.'),
                                                                           ('Doble', 4, 'Dos camas matrimoniales ideal para familias o grupos.'),
                                                                           ('Suite', 4, 'Cama King Size, sala de estar, vista panorámica y jacuzzi.');

INSERT INTO pisos (numero_piso, descripcion) VALUES
                                                 (1, 'Planta Baja — Acceso rápido y habitaciones estándar'),
                                                 (2, 'Segundo Nivel — Habitaciones dobles y ejecutivas'),
                                                 (3, 'Tercer Nivel — Zona VIP y Suites');

INSERT INTO habitaciones (numero, tipo, precio_noche, estado, id_tipo, id_piso) VALUES
                                                                                    ('101', 'Sencilla', 850.00, 'Disponible', 1, 1),
                                                                                    ('102', 'Sencilla', 850.00, 'Disponible', 1, 1),
                                                                                    ('201', 'Doble', 1350.00, 'Disponible', 2, 2),
                                                                                    ('202', 'Doble', 1350.00, 'En Limpieza', 2, 2),
                                                                                    ('301', 'Suite', 2400.00, 'Disponible', 3, 3);

INSERT INTO amenidades (nombre, descripcion) VALUES
                                                 ('Wi-Fi Alta Velocidad', 'Internet inalámbrico simétrico de 300 Mbps'),
                                                 ('Aire Acondicionado', 'Climatización individual digital'),
                                                 ('Smart TV 55"', 'Pantalla 4K con acceso a streaming'),
                                                 ('Jacuzzi', 'Tina de hidromasaje privada');

INSERT INTO habitacion_amenidades (id_habitacion, id_amenidad) VALUES
                                                                   (1, 1), (1, 2),
                                                                   (2, 1), (2, 2),
                                                                   (3, 1), (3, 2), (3, 3),
                                                                   (4, 1), (4, 2), (4, 3),
                                                                   (5, 1), (5, 2), (5, 3), (5, 4);

INSERT INTO huespedes (nombre, telefono, correo) VALUES
                                                     ('Carlos Mendoza', '4611234567', 'carlos.mendoza@correo.com'),
                                                     ('Mariana López', '4619876543', 'mariana.lopez@correo.com'),
                                                     ('Roberto Sánchez', '4615551234', 'roberto.sanchez@correo.com');

INSERT INTO reservaciones (id_huesped, id_habitacion, id_usuario, fecha_entrada, fecha_salida, estado, total) VALUES
                                                                                                                  (1, 1, 2, '2026-11-25', '2026-11-27', 'Finalizada', 1700.00),
                                                                                                                  (2, 3, 2, '2026-11-28', '2026-11-30', 'Check-In', 2700.00);

INSERT INTO servicios_adicionales (nombre, precio) VALUES
                                                       ('Desayuno Buffet', 220.00),
                                                       ('Servicio a la Habitación', 180.00),
                                                       ('Lavandería Express', 150.00);

INSERT INTO consumos_reservacion (id_reservacion, id_servicio, cantidad, subtotal) VALUES
                                                                                       (1, 1, 2, 440.00),
                                                                                       (2, 2, 1, 180.00);

INSERT INTO metodos_pago (nombre) VALUES
                                      ('Efectivo'),
                                      ('Tarjeta de Crédito / Débito'),
                                      ('Transferencia SPEI');

INSERT INTO pagos (id_reservacion, id_metodo, monto) VALUES
                                                         (1, 2, 2140.00),
                                                         (2, 3, 2700.00);

INSERT INTO facturas (id_pago, rfc, razon_social, folio_fiscal) VALUES
    (1, 'MEMC850412HT1', 'Carlos Mendoza Castro', 'FISC-2026-0001');

INSERT INTO mantenimiento_habitacion (id_habitacion, id_empleado, tipo_servicio, fecha, observaciones) VALUES
    (4, 2, 'Limpieza profunda', '2026-11-28', 'Cambio de blancos y sanitización tras Check-Out.');