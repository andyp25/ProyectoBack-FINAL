-- ===========================================
--  Base de datos: asistencias_db
--  Autor: ChatGPT
--  Descripción: Estructura básica para módulo de asistencias
-- ===========================================

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS asistencias_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_general_ci;

-- Usar base de datos
USE asistencias_db;

-- ===========================================
--  Tabla principal: asistencias
-- ===========================================
CREATE TABLE asistencias (
  id INT AUTO_INCREMENT PRIMARY KEY,
  estudiante VARCHAR(100) NOT NULL,
  grado VARCHAR(20) NOT NULL,
  asignatura VARCHAR(50) NOT NULL,
  fecha DATE NOT NULL,
  hora TIME NOT NULL,
  estado ENUM('Presente', 'Ausente', 'Tardanza', 'Justificado') NOT NULL DEFAULT 'Presente',
  minutos_tardanza INT DEFAULT NULL,
  tipo_justificacion VARCHAR(100) DEFAULT NULL,
  observaciones TEXT,
  notificar_familia BOOLEAN DEFAULT FALSE,
  fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===========================================
--  Datos de ejemplo
-- ===========================================
INSERT INTO asistencias (estudiante, grado, asignatura, fecha, hora, estado, minutos_tardanza, observaciones, notificar_familia)
VALUES
('Alan Brito', '10°', 'Matemáticas', '2024-03-15', '08:00:00', 'Presente', NULL, '-', FALSE),
('Zoyla Vaca', '11°', 'Matemáticas', '2024-03-15', '08:15:00', 'Tardanza', 15, 'Llegó tarde por tráfico', TRUE),
('Luis Pérez', '9°', 'Ciencias', '2024-03-15', '08:05:00', 'Ausente', NULL, 'No asistió', FALSE);
