-- =====================================================
-- CiberSalud - Script de creación de la base de datos
-- Base de datos: BD2_Sejuro
-- =====================================================

CREATE DATABASE IF NOT EXISTS BD2_Sejuro;
USE BD2_Sejuro;

-- -----------------------------------------------------
-- Tabla: tipo
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS tipo (
    cod_tipo            INT PRIMARY KEY AUTO_INCREMENT,
    nom_tipo_atencion   VARCHAR(100) NOT NULL,
    precio              DECIMAL(10, 2) NOT NULL
);

-- -----------------------------------------------------
-- Tabla: paciente
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS paciente (
    id_paciente   INT PRIMARY KEY AUTO_INCREMENT,
    nom_paciente  VARCHAR(100) NOT NULL
);

-- -----------------------------------------------------
-- Tabla: atencion
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS atencion (
    num_atencion     INT PRIMARY KEY AUTO_INCREMENT,
    fecha_atencion   DATE NOT NULL,
    id_paciente      INT NOT NULL,
    cod_tipo         INT NOT NULL,
    estado           CHAR(1) NOT NULL,
    FOREIGN KEY (id_paciente) REFERENCES paciente (id_paciente),
    FOREIGN KEY (cod_tipo)    REFERENCES tipo (cod_tipo)
);

-- -----------------------------------------------------
-- Datos de prueba: tipo
-- -----------------------------------------------------
INSERT INTO tipo (nom_tipo_atencion, precio) VALUES
('Consulta General', 60.00),
('Emergencia', 150.00),
('Odontologia', 80.00);

-- -----------------------------------------------------
-- Datos de prueba: paciente
-- -----------------------------------------------------
INSERT INTO paciente (nom_paciente) VALUES
('Juan Perez'),
('Maria Gomez'),
('Carlos Ruiz');

-- -----------------------------------------------------
-- Datos de prueba: atencion ('A' = activo, 'I' = inactivo)
-- -----------------------------------------------------
INSERT INTO atencion (fecha_atencion, id_paciente, cod_tipo, estado) VALUES
('2026-08-01', 1, 1, 'A'),
('2026-08-02', 2, 2, 'A'),
('2026-08-03', 3, 3, 'I');
