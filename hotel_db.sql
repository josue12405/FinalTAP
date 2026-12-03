DROP DATABASE IF EXISTS hotel_db;
CREATE DATABASE hotel_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hotel_db;

CREATE TABLE usuarios (
                          id_usuario INT AUTO_INCREMENT PRIMARY KEY,
                          username VARCHAR(50) NOT NULL UNIQUE,
                          password_sha1 VARCHAR(40) NOT NULL,
                          nombre_completo VARCHAR(100) NOT NULL,
                          rol VARCHAR(30) NOT NULL
);

CREATE TABLE habitaciones (
                              id_habitacion INT AUTO_INCREMENT PRIMARY KEY,
                              numero VARCHAR(10) NOT NULL UNIQUE,
                              tipo VARCHAR(30) NOT NULL,
                              precio_noche DECIMAL(10,2) NOT NULL,
                              estado VARCHAR(25) NOT NULL DEFAULT 'Disponible'
);

CREATE TABLE huespedes (
                           id_huesped INT AUTO_INCREMENT PRIMARY KEY,
                           nombre VARCHAR(100) NOT NULL,
                           telefono VARCHAR(20) NOT NULL,
                           correo VARCHAR(100)
);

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

-- Usuarios de prueba con SHA-1 (admin / admin123 | recep / 123456)
INSERT INTO usuarios (username, password_sha1, nombre_completo, rol) VALUES
                                                                         ('admin', 'f865b53623b121fd34ee5426c792e5c33af8c227', 'Administrador General', 'Administrador'),
                                                                         ('recep', '7c4a8d09ca3762af61e59520943dc26494f8941b', 'Recepcionista Turno Matutino', 'Recepcionista');

INSERT INTO habitaciones (numero, tipo, precio_noche, estado) VALUES
                                                                  ('101', 'Sencilla', 850.00, 'Disponible'),
                                                                  ('102', 'Sencilla', 850.00, 'Disponible'),
                                                                  ('201', 'Doble', 1350.00, 'Disponible'),
                                                                  ('202', 'Doble', 1350.00, 'En Limpieza'),
                                                                  ('301', 'Suite', 2400.00, 'Disponible');

INSERT INTO huespedes (nombre, telefono, correo) VALUES
                                                     ('Carlos Mendoza', '4611234567', 'carlos.mendoza@correo.com'),
                                                     ('Mariana López', '4619876543', 'mariana.lopez@correo.com'),
                                                     ('Roberto Sánchez', '4615551234', 'roberto.sanchez@correo.com');

INSERT INTO reservaciones (id_huesped, id_habitacion, id_usuario, fecha_entrada, fecha_salida, estado, total) VALUES
                                                                                                                  (1, 1, 2, '2026-11-25', '2026-11-27', 'Finalizada', 1700.00),
                                                                                                                  (2, 3, 2, '2026-11-28', '2026-11-30', 'Check-In', 2700.00);