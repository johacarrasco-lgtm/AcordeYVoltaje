CREATE DATABASE IF NOT EXISTS acorde_voltaje
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE acorde_voltaje;

CREATE TABLE IF NOT EXISTS clientes (
                                        rut VARCHAR(15) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    frecuente BOOLEAN DEFAULT FALSE
    );

CREATE TABLE IF NOT EXISTS instrumentos (
                                            codigo VARCHAR(20) PRIMARY KEY,
    marca VARCHAR(60) NOT NULL,
    modelo VARCHAR(80) NOT NULL,
    precio_base DOUBLE NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    estado VARCHAR(30) NOT NULL,
    garantia_meses INT NOT NULL DEFAULT 12,
    tipo_instrumento ENUM('GUITARRA', 'SINTETIZADOR') NOT NULL,
    tipo_cuerpo VARCHAR(40) NULL,
    numero_cuerdas INT NULL,
    formato_rack VARCHAR(40) NULL,
    cantidad_modulos INT NULL
    );

INSERT IGNORE INTO clientes (rut, nombre, correo, telefono, frecuente) VALUES
('18.456.789-2', 'Camila Soto', 'camila.soto@email.cl', '+56987654321', TRUE),
('20.123.456-K', 'Matías Rojas', 'matias.rojas@email.cl', '+56912345678', FALSE);

INSERT IGNORE INTO instrumentos (
    codigo, marca, modelo, precio_base, stock, estado, garantia_meses,
    tipo_instrumento, tipo_cuerpo, numero_cuerdas, formato_rack, cantidad_modulos
) VALUES
('GTR-001', 'Fender', 'Stratocaster Player', 890000, 4, 'DISPONIBLE', 24, 'GUITARRA', 'SOLIDO', 6, NULL, NULL),
('GTR-002', 'Gibson', 'Les Paul Standard', 2150000, 2, 'DISPONIBLE', 24, 'GUITARRA', 'SOLIDO', 6, NULL, NULL),
('SNT-001', 'Moog', 'Mother-32', 750000, 3, 'DISPONIBLE', 12, 'SINTETIZADOR', NULL, NULL, 'EURORACK', 1),
('SNT-002', 'Make Noise', 'Shared System', 3400000, 1, 'DISPONIBLE', 12, 'SINTETIZADOR', NULL, NULL, 'EURORACK', 8);