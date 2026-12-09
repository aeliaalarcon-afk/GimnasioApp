-- =====================================================================
--  Gimnasio FitDuoc · DSY1102
--  Script de la base de datos (MariaDB / MySQL)
--  Ejecutar completo como root (en HeidiSQL: abrir el archivo y F9).
-- =====================================================================

DROP DATABASE IF EXISTS gimnasio_db;
CREATE DATABASE gimnasio_db CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE gimnasio_db;

-- ---------------------------------------------------------------------
-- Tabla plan: catálogo de planes. Un plan lo pueden tener muchos socios.
-- ---------------------------------------------------------------------
CREATE TABLE plan (
    id_plan        INT          NOT NULL AUTO_INCREMENT,
    nombre         VARCHAR(40)  NOT NULL,
    precio_mensual INT          NOT NULL,
    CONSTRAINT pk_plan PRIMARY KEY (id_plan),
    CONSTRAINT uq_plan_nombre UNIQUE (nombre),
    CONSTRAINT ck_plan_precio CHECK (precio_mensual > 0)
);

-- ---------------------------------------------------------------------
-- Tabla socio: registro principal (CRUD desde la aplicación).
-- "tipo" indica qué subclase de Java se crea: REGULAR o ESTUDIANTE.
-- id_plan es clave foránea: el socio guarda SOLO el id del plan,
-- no repite su nombre ni su precio (evita redundancia).
-- ---------------------------------------------------------------------
CREATE TABLE socio (
    id_socio INT          NOT NULL AUTO_INCREMENT,
    nombre   VARCHAR(80)  NOT NULL,
    edad     INT          NOT NULL,
    tipo     VARCHAR(12)  NOT NULL,
    id_plan  INT          NOT NULL,
    CONSTRAINT pk_socio PRIMARY KEY (id_socio),
    CONSTRAINT ck_socio_edad CHECK (edad BETWEEN 14 AND 99),
    CONSTRAINT ck_socio_tipo CHECK (tipo IN ('REGULAR', 'ESTUDIANTE')),
    CONSTRAINT fk_socio_plan FOREIGN KEY (id_plan) REFERENCES plan (id_plan)
);

-- ---------------------------------------------------------------------
-- Datos de prueba
-- ---------------------------------------------------------------------
INSERT INTO plan (nombre, precio_mensual) VALUES
    ('Básico',  20000),
    ('Full',    30000),
    ('Premium', 45000);

INSERT INTO socio (nombre, edad, tipo, id_plan) VALUES
    ('Ana Pérez',        25, 'REGULAR',    2),
    ('Benjamín Soto',    19, 'ESTUDIANTE', 1),
    ('Carla Muñoz',      34, 'REGULAR',    3),
    ('Diego Rojas',      21, 'ESTUDIANTE', 2),
    ('Elena Fuentes',    42, 'REGULAR',    1);

-- ---------------------------------------------------------------------
-- Usuario propio de la aplicación (NO usamos root desde Java).
-- Solo puede conectarse desde este computador y solo a gimnasio_db.
-- ---------------------------------------------------------------------
DROP USER IF EXISTS 'gimnasio_app'@'localhost';
CREATE USER 'gimnasio_app'@'localhost' IDENTIFIED BY 'Gimnasio2026';
GRANT SELECT, INSERT, UPDATE, DELETE ON gimnasio_db.* TO 'gimnasio_app'@'localhost';
FLUSH PRIVILEGES;

-- Comprobación rápida
SELECT s.id_socio, s.nombre, s.tipo, p.nombre AS plan, p.precio_mensual
FROM socio s JOIN plan p ON s.id_plan = p.id_plan;
