# EFT DSY1102 - Food Truck "El Bajón de los Andes"

Aplicación de escritorio desarrollada en **Java 17 + JavaFX (MVC)** con persistencia en **MySQL (JDBC + DAO/Repository)** para la gestión de pedidos y comandas KDS.

## Requisitos previos
* Java JDK 17 o superior
* Apache Maven
* MySQL Server (XAMPP o MySQL Workbench)

## Instalación y Ejecución
1. Ejecutar el script `docs/bajon_andes_db.sql` en MySQL para crear la base de datos `bajon_andes_db` y cargar los registros iniciales.
2. Verificar credenciales en `ConexionBD.java` (por defecto `usuario: root`, `contraseña: ""`).
3. Ejecutar la clase principal `HelloApplication.java` desde IntelliJ IDEA.

## Documentación incluida en `/docs`
* `Ficha_Propuesta_EFT_Bajon_de_los_Andes_Final.docx`
* `Modelo_Entidad_Relacion_MER_Bajon_de_los_Andes.pdf`
* `bajon_andes_db.sql`
