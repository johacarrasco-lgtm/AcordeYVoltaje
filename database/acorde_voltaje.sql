CREATE DATABASE IF NOT EXISTS acorde_voltaje
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE acorde_voltaje;

CREATE TABLE IF NOT EXISTS cliente (
                                       id INT AUTO_INCREMENT PRIMARY KEY,
                                       rut VARCHAR(12) NOT NULL UNIQUE,
    nombre_completo VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL
    );

CREATE TABLE IF NOT EXISTS guitarra (
                                        id INT AUTO_INCREMENT PRIMARY KEY,
                                        codigo VARCHAR(10) NOT NULL UNIQUE,
    marca VARCHAR(60) NOT NULL,
    modelo VARCHAR(80) NOT NULL,
    anio_fabricacion INT NOT NULL,
    estado VARCHAR(30) NOT NULL,
    cliente_id INT NOT NULL,
    garantia_activa BOOLEAN NOT NULL DEFAULT FALSE,
    cantidad_cuerdas INT NOT NULL,
    tipo_cuerpo VARCHAR(40) NOT NULL,
    CONSTRAINT fk_guitarra_cliente FOREIGN KEY (cliente_id) REFERENCES cliente(id)
    );

CREATE TABLE IF NOT EXISTS sintetizador_modular (
                                                    id INT AUTO_INCREMENT PRIMARY KEY,
                                                    codigo VARCHAR(10) NOT NULL UNIQUE,
    marca VARCHAR(60) NOT NULL,
    modelo VARCHAR(80) NOT NULL,
    anio_fabricacion INT NOT NULL,
    estado VARCHAR(30) NOT NULL,
    cliente_id INT NOT NULL,
    garantia_activa BOOLEAN NOT NULL DEFAULT FALSE,
    cantidad_modulos INT NOT NULL,
    formato_rack VARCHAR(40) NOT NULL,
    CONSTRAINT fk_sintetizador_cliente FOREIGN KEY (cliente_id) REFERENCES cliente(id)
    );

INSERT IGNORE INTO cliente (id, rut, nombre_completo, telefono) VALUES
(1, '18456789-2', 'Camila Soto', '987654321'),
(2, '20123456-K', 'Matías Rojas', '912345678');

INSERT IGNORE INTO guitarra (
    id, codigo, marca, modelo, anio_fabricacion, estado, cliente_id, garantia_activa, cantidad_cuerdas, tipo_cuerpo
) VALUES
(1, 'INS-1001', 'Fender', 'Stratocaster Player', 2023, 'RESERVADO', 1, TRUE, 6, 'ELECTRICA'),
(2, 'INS-1002', 'Ibanez', 'RG7421', 2024, 'RESERVADO', 2, FALSE, 7, 'ELECTRICA');

INSERT IGNORE INTO sintetizador_modular (
    id, codigo, marca, modelo, anio_fabricacion, estado, cliente_id, garantia_activa, cantidad_modulos, formato_rack
) VALUES
(1, 'INS-2001', 'Moog', 'Mother-32', 2022, 'RESERVADO', 1, TRUE, 4, 'EURORACK'),
(2, 'INS-2002', 'Make Noise', 'Shared System', 2025, 'RESERVADO', 2, FALSE, 8, 'EURORACK');