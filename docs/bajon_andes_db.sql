
DROP DATABASE IF EXISTS bajon_andes_db;
CREATE DATABASE bajon_andes_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bajon_andes_db;

CREATE TABLE cliente (
    rut VARCHAR(12) PRIMARY KEY,
    nombre_completo VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL
);

CREATE TABLE pedido (
    codigo_pedido VARCHAR(7) PRIMARY KEY,
    tipo_pedido VARCHAR(20) NOT NULL,
    producto_principal VARCHAR(30) NOT NULL,
    cantidad INT NOT NULL,
    precio_base INT NOT NULL,
    estado VARCHAR(20) NOT NULL,
    rut_cliente VARCHAR(12) NOT NULL,
    numero_buzzer INT NULL,
    tipo_empaque VARCHAR(30) NULL,
    cantidad_extras INT NULL,
    nivel_picante VARCHAR(20) NULL,
    CONSTRAINT fk_pedido_cliente FOREIGN KEY (rut_cliente)
        REFERENCES cliente(rut) ON UPDATE CASCADE ON DELETE RESTRICT
);


INSERT INTO cliente (rut, nombre_completo, telefono) VALUES
('19.456.789-2', 'Camila Rojas Muñoz', '987654321'),
('18.234.567-K', 'Matías Soto Pérez', '912345678');

INSERT INTO pedido (codigo_pedido, tipo_pedido, producto_principal, cantidad, precio_base, estado, rut_cliente, numero_buzzer, tipo_empaque, cantidad_extras, nivel_picante) VALUES
('BAJ-001', 'ESTANDAR', 'Completo', 2, 3500, 'Recibido', '19.456.789-2', 12, 'Bandeja local', NULL, NULL),
('BAJ-002', 'PERSONALIZADO', 'Chacarero', 1, 6500, 'En preparación', '18.234.567-K', NULL, NULL, 2, 'Suave');
