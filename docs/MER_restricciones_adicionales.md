# MER - Restricciones adicionales (complemento del script bajon_andes_db.sql)

Las tablas, columnas y relaciones del diagrama MER no cambian. El script agrega lo siguiente.

## Restricciones CHECK

| Tabla | Restriccion | Regla que garantiza |
|---|---|---|
| CLIENTE | ck_cliente_rut | RUT con formato chileno 12.345.678-9 |
| CLIENTE | ck_cliente_nombre | Nombre de al menos 3 caracteres |
| CLIENTE | ck_cliente_telefono | Telefono de exactamente 9 digitos |
| PEDIDO | ck_pedido_codigo | Codigo con formato BAJ-### (ej. BAJ-001) |
| PEDIDO | ck_pedido_tipo | tipo_pedido solo ESTANDAR o PERSONALIZADO |
| PEDIDO | ck_pedido_producto | Completo, As, Chacarero o Papas Fritas |
| PEDIDO | ck_pedido_cantidad | Cantidad entre 1 y 20 |
| PEDIDO | ck_pedido_precio | Precio base entre $2.000 y $15.000 |
| PEDIDO | ck_pedido_estado | Recibido, En preparacion, Listo en KDS o Entregado |
| PEDIDO | ck_pedido_datos_tipo | Estandar: buzzer 1-50 y empaque valido, sin extras ni picante. Personalizado: extras 0-5 y picante valido, sin buzzer ni empaque |

## Valor por defecto e indice
- PEDIDO.estado tiene valor por defecto 'Recibido'.
- Indice idx_pedido_tipo_estado sobre (tipo_pedido, estado).

## Claves
- PK cliente(rut) y PK pedido(codigo_pedido).
- FK fk_pedido_cliente: pedido.rut_cliente -> cliente.rut (ON UPDATE CASCADE, ON DELETE RESTRICT). Relacion 1 a muchos: un cliente puede tener varios pedidos.