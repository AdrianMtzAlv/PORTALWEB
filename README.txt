========================================================
  portalWEB – PIA Laboratorio de Programacion orientada a objetos
========================================================

REQUISITOS
----------
1. Java JDK 8 o superior 
2. Apache Tomcat 9 
3. MySQL 5.7 o superior 
4. Git 
5. Driver JDBC de MySQL (mysql-connector-j-9.7.0.jar)

INSTRUCCIONES DE INSTALACIÓN Y EJECUCIÓN
----------------------------------------

Paso 1 – Clonar el repositorio
   git clone https://github.com/AdrianMtzAlv/PORTALWEB
   cd portalWEB

Paso 2 – Crear la base de datos
   ejecutar BD.sql en MySQL Workbench

Paso 3 – Configurar la conexión a la base de datos
   Edita el archivo:
     src/main/java/com/portalweb/util/DatabaseConnection.java
   Modifica las líneas:
     private static final String USER = "root";
     private static final String PASSWORD = "TU_CONTRASEÑA_REAL";
   Guarda el archivo.

Paso 4 – Obtener y colocar el driver JDBC de MySQL
   - Descarga el conector desde https://dev.mysql.com/downloads/connector/j/
     (Platform Independent, archivo ZIP)
   - Descomprime y localiza el archivo mysql-connector-j-9.7.0.jar
   - Copia el .jar en: src/main/webapp/WEB-INF/lib/

Paso 5 – Compilar las clases Java
   Ejecuta en PowerShell:
   javac -cp "src/main/webapp/WEB-INF/lib/mysql-connector-j-9.7.0.jar;C:\apache-tomcat-9.0.118\lib\servlet-api.jar" -d src/main/webapp/WEB-INF/classes src/main/java/com/portalweb/util/DatabaseConnection.java src/main/java/com/portalweb/model/Employee.java src/main/java/com/portalweb/servlet/LoginServlet.java src/main/java/com/portalweb/servlet/LogoutServlet.java src/main/java/com/portalweb/servlet/AdminServlet.java src/main/java/com/portalweb/servlet/EmployeeDataServlet.java


Paso 6 – Desplegar en Tomcat
   Copia los archivos compilados a Tomcat:
      - en src/main/webapp ejecutar
      jar -cvf portalWEB.war *  
      copiar el archivo generado a \apache-tomcat-9.0.118\webapps\


Paso 7 – Iniciar Tomcat
   Ve a \apache-tomcat-9\bin y ejecuta ./startup.bat


Paso 8 – Acceder a la aplicación
   Abre un navegador y entra a:
     http://localhost:8080/portalWEB/login.html

   Credenciales de prueba:
     Administrador → matrícula: admin01   contraseña: admin123
     Empleado       → matrícula: emp001    contraseña: 123


FUNCIONAMIENTO
----------------------------------------

El portal en un sistema de administracion de empleados, permite a un administrador crear, leer, modificar o eliminar a un empleado
los empleados pueden consultar sus datos registrados

CONCLUSIONES
----------------------------------------

Si bien creo que java como lenguaje es un lenguaje corporativo, es bastante eficiente en su manejo de programacion orientada a objetos y es valisos para cualquier 
programador que quiera especializarse en backend para desarrollo web.