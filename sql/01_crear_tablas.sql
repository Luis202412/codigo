-- ================================================================
-- SCRIPT DE CREACIÓN DE BASE DE DATOS
-- Sistema de Gestión de Funcionarios
-- Motor: SQLite
-- ================================================================

PRAGMA foreign_keys = ON;

-- Tabla: departamentos
CREATE TABLE IF NOT EXISTS departamentos (
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre      TEXT NOT NULL UNIQUE,
    descripcion TEXT
);

-- Tabla: cargos
CREATE TABLE IF NOT EXISTS cargos (
    id             INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre         TEXT NOT NULL UNIQUE,
    nivel_salarial TEXT
);

-- Tabla: funcionarios (tabla principal del CRUD)
CREATE TABLE IF NOT EXISTS funcionarios (
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    cedula          TEXT NOT NULL UNIQUE,
    nombres         TEXT NOT NULL,
    apellidos       TEXT NOT NULL,
    correo          TEXT NOT NULL,
    telefono        TEXT,
    fecha_ingreso   TEXT NOT NULL,   -- Formato: AAAA-MM-DD
    salario         REAL NOT NULL,
    activo          INTEGER NOT NULL DEFAULT 1,  -- 1=Activo, 0=Inactivo
    id_departamento INTEGER NOT NULL,
    id_cargo        INTEGER NOT NULL,
    FOREIGN KEY (id_departamento) REFERENCES departamentos(id),
    FOREIGN KEY (id_cargo)        REFERENCES cargos(id)
);
