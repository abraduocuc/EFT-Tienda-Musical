
-- Base de datos Almas Musicales

CREATE DATABASE IF NOT EXISTS almas_musicales;

USE almas_musicales;

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

-- Tabla proveedor

CREATE TABLE proveedor (
    codigo VARCHAR(20) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    correo VARCHAR(100) NOT NULL,
    PRIMARY KEY (codigo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla producto musical

CREATE TABLE producto_musical (
    codigo VARCHAR(8) NOT NULL,
    nombre_album VARCHAR(100) NOT NULL,
    artista VARCHAR(100) NOT NULL,
    genero_musical VARCHAR(50) NOT NULL,
    anio_lanzamiento INT NOT NULL,
    precio_base DECIMAL(10,2) NOT NULL,
    estado VARCHAR(20) NOT NULL,
    codigo_proveedor VARCHAR(20) NOT NULL,
    PRIMARY KEY (codigo),
    FOREIGN KEY (codigo_proveedor)
        REFERENCES proveedor(codigo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla CD

CREATE TABLE cd (
    codigo VARCHAR(8) NOT NULL,
    cantidad_canciones INT NOT NULL,
    edicion_deluxe TINYINT(1) NOT NULL,
    PRIMARY KEY (codigo),
    FOREIGN KEY (codigo)
        REFERENCES producto_musical(codigo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla vinilo

CREATE TABLE vinilo (
    codigo VARCHAR(8) NOT NULL,
    tamanio INT NOT NULL,
    velocidad INT NOT NULL,
    PRIMARY KEY (codigo),
    FOREIGN KEY (codigo)
        REFERENCES producto_musical(codigo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Registro del proveedor inicial

INSERT INTO proveedor (codigo, nombre, telefono, correo)
VALUES (
    'PRO-0001',
    'Distribuidora Musical Chile',
    '912345678',
    'ventas@example.com'
);

COMMIT;
