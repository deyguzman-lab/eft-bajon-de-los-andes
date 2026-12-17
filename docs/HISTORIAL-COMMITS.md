Historial de commits – El Bajón de los Andes
Este documento explica, en orden cronológico, los cambios registrados en el repositorio del proyecto. Se preparó como apoyo para revisar la trazabilidad del trabajo y explicar la evolución del sistema.
Nota: las descripciones resumen los mensajes de los commits y los cambios que se revisaron del repositorio. No reemplazan la revisión del código de cada versión.

Commit	Fecha	Mensaje registrado	Explicación del cambio
d4ca3c8	07-12-2026	Initial commit	Se inicializó el repositorio y se incorporaron archivos base de configuración y documentación para comenzar el proyecto.
8a351b1	07-12-2026	Add files via upload	Se incorporó al repositorio la ficha inicial de propuesta del proyecto.
7b38952	08-12-2026	Implementa modelo POO, DAO MySQL y vistas base JavaFX	Se agregó la estructura principal de la aplicación: modelo orientado a objetos, acceso a datos mediante DAO para MySQL y vistas iniciales desarrolladas con JavaFX.
a1d6c04	08-12-2026	Implementa modelo POO, DAO MySQL y vistas base JavaFX (merge)	Se integró la rama con la implementación base y la documentación inicial, incluyendo la ficha de propuesta y ajustes de archivos del proyecto. Es un commit de fusión (merge), no una repetición independiente del desarrollo.
4b205cf	08-12-2026	Implementa regla R1 de avance secuencial y tema I1 Food Truck	Se incorporó la regla R1 de avance secuencial y se aplicó el tema visual I1 relacionado con la identidad Food Truck.
960373e	08-12-2026	Implementa regla R1 de avance secuencial y tema visual I1 Food Truck	Se completaron o ajustaron la implementación de la regla R1 y su presentación visual I1 para la interfaz del sistema.
4171afa	10-12-2026	Agrega script SQL, diagrama MER y ficha actualizada con R1 e I1	Se añadieron los recursos de documentación de datos: script SQL, diagrama MER y ficha del proyecto actualizada con la regla R1 y el tema I1.
5e24b8c	11-12-2026	Formatea montos totales en pesos chilenos en la tabla principal	Se ajustó la presentación de los montos totales en la tabla principal para mostrarlos con formato de pesos chilenos.
613c076	12-12-2026	Limpia campos especificos al alternar tipo de pedido en formulario	Se modificó el formulario para limpiar los campos que dejan de corresponder cuando se cambia el tipo de pedido.
7d5ae24	14-12-2026	Actualiza README con instrucciones de instalacion y ejecucion	Se actualizó el README para explicar cómo instalar, configurar y ejecutar el proyecto.
1f3c249	15-12-2026	Elimina ficha preliminar	Se retiró del repositorio la ficha preliminar que ya no correspondía mantener como documento vigente.
17fb98f	15-12-2026	Aplica R1 en Repository, inyecta DAO, valida campos y agrega coleccion a Cliente	Se aplicó la regla R1 en la capa Repository, se incorporó la inyección del DAO, se agregaron validaciones de campos y una colección en la clase Cliente.
4b467b8	15-12-2026	Resuelve conflicto de .gitignore, deja de versionar .idea y fija Java 17	Se resolvió el conflicto del archivo .gitignore, se dejó de versionar la configuración local de .idea y se estableció Java 17 como versión del proyecto.
40cb495	15-12-2026	Agrega restricciones CHECK al script SQL	Se añadieron restricciones CHECK al script SQL para controlar que los datos cumplan las condiciones definidas en la base de datos.
d992557	15-12-2026	Documenta restricciones CHECK del MER	Se documentaron en el MER las restricciones CHECK incorporadas al diseño de la base de datos.
Resumen de la evolución
El historial muestra el avance desde la creación del repositorio y la incorporación de la propuesta, hacia la estructura principal de la aplicación con POO, DAO, MySQL y JavaFX. Luego se trabajó en reglas y presentación de la interfaz, documentación de la base de datos, formato de montos y comportamiento del formulario. Finalmente, se mejoraron las instrucciones de ejecución, se ordenaron archivos y configuración del proyecto, y se incorporaron y documentaron restricciones de integridad CHECK.
Cómo presentar este documento
Este archivo es una explicación complementaria del historial de Git. Los commits originales permanecen sin cambios. Para revisar cada cambio técnico, se puede consultar el commit correspondiente en el historial del repositorio.