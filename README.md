========================================================
SISTEMA DE CONSULTA DE CARRERAS UASD - PROYECTO FINAL
========================================================
VERSION: 1.0
FECHA: Mayo 2026
BASE DE DATOS: SQLite
JDK REQUERIDO: Java 8 o superior

========================================================
1. REQUISITOS DEL SISTEMA
========================================================
1.1 Software Necesario
•	Java JDK 8 o superior (Descargar de oracle.com/java) 
•	SQLite (solo el archivo uasd_carrera.db) 
•	IDE recomendado: VS Code, NetBeans o IntelliJ IDEA 
1.2 Espacio en disco mínimo
•	500 MB 

========================================================
2. DEPENDENCIAS REQUERIDAS
========================================================
2.1 Driver JDBC para SQLite
•	Archivo necesario: sqlite-jdbc-3.53.1.0.jar 
•	Cómo obtenerlo: https://github.com/xerial/sqlite-jdbc 
•	Copiar el archivo .jar a la carpeta lib/ del proyecto 

========================================================
3. ESTRUCTURA DEL PROYECTO
========================================================
PROYECTOFIN/
├── lib/
│   └── sqlite-jdbc-3.53.1.0.jar
├── src/
│   ├── datos/
│   │   └── ConexionBD.java
│   ├── modelo/
│   │   ├── Carrera.java
│   │   └── Escuela.java
│   └── vista/
│       └── VentanaPrincipal.java
├── App.java
└── uasd_carreras.db
========================================================
4. CONFIGURACIÓN DE LA BASE DE DATOS
========================================================
1.	Asegúrate de que el archivo uasd_carrera.db esté en la raíz del proyecto. 
2.	No se requiere usuario ni contraseña. 
3.	El archivo contiene todas las tablas y datos necesarios (escuelas y carreras). 

========================================================
5. CONFIGURACIÓN DEL PROYECTO EN VS CODE
========================================================
1.	Instalar extensiones necesarias: 
o	Extension Pack for Java (Microsoft) 
2.	Agregar el driver JDBC al classpath: 
o	Abrir "JAVA PROJECTS" en VS Code 
o	Buscar "Referenced Libraries" 
o	Hacer clic en "+" y seleccionar lib/sqlite-jdbc-3.53.1.0.jar 

========================================================
6. COMPILACIÓN Y EJECUCIÓN
========================================================
6.1 Compilar el proyecto
Desde línea de comandos (Windows):
cd ruta/del/proyecto
javac -cp "lib/sqlite-jdbc-3.53.1.0.jar;src" src/datos/*.java src/modelo/*.java src/vista/*.java App.java
6.2 Ejecutar el programa
java -cp "lib/sqlite-jdbc-3.53.1.0.jar;src" App
6.3 Verificación
•	En la consola aparecerá: 
Conexión exitosa a SQLite - Base de datos: uasd_carreras.db
•	Luego se abrirá automáticamente la ventana principal del programa. 

========================================================
7. CÓMO USAR EL PROGRAMA
========================================================
1.	Ejecutar VentanaPrincipal.java
2.	En la ventana principal, seleccionar una escuela del menú desplegable: 
o	Arquitectura 
o	Informática
o	Matemáticas
o	Derecho
3.	Los resultados aparecerán en la tabla con los siguientes datos: 
o	ID de la carrera 
o	Nombre completo 
o	Duración en semestres 
o	Créditos totales 
o	Descripción de la carrera 

========================================================
8. SOLUCIÓN DE PROBLEMAS COMUNES
========================================================
Problema 1: "No suitable driver found"
•	Causa: El driver JDBC no está en el classpath 
•	Solución: Verificar que sqlite-jdbc-x.x.x.jar esté en la carpeta lib/ y agregado a Referenced Libraries 
Problema 2: "Error al conectar"
•	Causa: Archivo uasd_carreras.db no encontrado 
•	Solución: Asegúrate de que el archivo esté en la raíz del proyecto 
Problema 3: "ClassNotFoundException"
•	Causa: Driver JDBC no referenciado correctamente 
•	Solución: Revisar Class.forName("org.sqlite.JDBC"); y el archivo .jar en lib 

========================================================
9. LISTA DE VERIFICACIÓN PARA ENTREGA
========================================================
Antes de entregar, verificar:
El código compila sin errores
La conexión a SQLite funciona correctamente
Al seleccionar una escuela se muestran carreras
La tabla muestra los datos correctamente
Los mensajes de error son claros y amigables
El archivo sqlite-jdbc-x.x.x.jar está en la carpeta lib/
El archivo uasd_carreras.db está en la raíz del proyecto

========================================================
10. ARCHIVOS A ENTREGAR
========================================================
PROYECTOFIN.zip
├── src/
│   ├── datos/ConexionBD.java
│   ├── modelo/Carrera.java
│   └── modelo/Escuela.java
│   └── vista/VentanaPrincipal.java
├── lib/sqlite-jdbc-3.53.1.0.jar
├── App.java
└── uasd_carreras.db
