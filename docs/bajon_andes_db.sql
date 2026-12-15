DROP DATABASE IF EXISTS bajon_andes_db;
CREATE DATABASE bajon_andes_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bajon_andes_db;

CREATE TABLE cliente (
    rut VARCHAR(12) NOT NULL,
    nombre_completo VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL,
    CONSTRAINT pk_cliente PRIMARY KEY (rut),
    CONSTRAINT ck_cliente_rut CHECK (rut REGEXP '^[0-9]{1,2}\\.?[0-9]{3}\\.?[0-9]{3}-[0-9kK]$'),
    CONSTRAINT ck_cliente_nombre CHECK (CHAR_LENGTH(TRIM(nombre_completo)) >= 3),
    CONSTRAINT ck_cliente_telefono CHECK (telefono REGEXP '^[0-9]{9}$')
);

CREATE TABLE pedido (
    codigo_pedido VARCHAR(7) NOT NULL,
    tipo_pedido VARCHAR(20) NOT NULL,
    producto_principal VARCHAR(30) NOT NULL,
    cantidad INT NOT NULL,
    precio_base INT NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'Recibido',
    rut_cliente VARCHAR(12) NOT NULL,
    numero_buzzer INT NULL,
    tipo_empaque VARCHAR(30) NULL,
    cantidad_extras INT NULL,
    nivel_picante VARCHAR(20) NULL,
    CONSTRAINT pk_pedido PRIMARY KEY (codigo_pedido),
    CONSTRAINT fk_pedido_cliente FOREIGN KEY (rut_cliente)
        REFERENCES cliente(rut) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT ck_pedido_codigo CHECK (codigo_pedido REGEXP '^BAJ-[0-9]{3}$'),
    CONSTRAINT ck_pedido_tipo CHECK (tipo_pedido IN ('ESTANDAR', 'PERSONALIZADO')),
    CONSTRAINT ck_pedido_producto CHECK (producto_principal IN ('Completo', 'As', 'Chacarero', 'Papas Fritas')),
    CONSTRAINT ck_pedido_cantidad CHECK (cantidad BETWEEN 1 AND 20),
    CONSTRAINT ck_pedido_precio CHECK (precio_base BETWEEN 2000 AND 15000),
    CONSTRAINT ck_pedido_estado CHECK (estado IN ('Recibido', 'En preparación', 'Listo en KDS', 'Entregado')),
    CONSTRAINT ck_pedido_datos_tipo CHECK (
        (tipo_pedido = 'ESTANDAR'
            AND numero_buzzer BETWEEN 1 AND 50
            AND tipo_empaque IN ('Bandeja local', 'Bolsa para llevar')
            AND cantidad_extras IS NULL AND nivel_picante IS NULL)
        OR
        (tipo_pedido = 'PERSONALIZADO'
            AND cantidad_extras BETWEEN 0 AND 5
            AND nivel_picante IN ('Sin ají', 'Suave', 'Extra picante')
            AND numero_buzzer IS NULL AND tipo_empaque IS NULL)
    )
);

CREATE INDEX idx_pedido_tipo_estado ON pedido (tipo_pedido, estado);

INSERT INTO cliente (rut, nombre_completo, telefono) VALUES
('19.456.789-2', 'Camila Rojas Muñoz', '987654321'),
('18.234.567-K', 'Matías Soto Pérez', '912345678');

INSERT INTO pedido (codigo_pedido, tipo_pedido, producto_principal, cantidad, precio_base, estado, rut_cliente, numero_buzzer, tipo_empaque, cantidad_extras, nivel_picante) VALUES
('BAJ-001', 'ESTANDAR', 'Completo', 2, 3500, 'Recibido', '19.456.789-2', 12, 'Bandeja local', NULL, NULL),
('BAJ-002', 'PERSONALIZADO', 'Chacarero', 1, 6500, 'En preparación', '18.234.567-K', NULL, NULL, 2, 'Suave');