# Gestión de nóminas

Aplicación Java 8 desplegable como WAR en Tomcat 9. Utiliza Spring Framework 5 (Spring MVC, Spring JDBC y transacciones); no utiliza Spring Boot.

## Configuración

1. Crea la base de datos ejecutando `BBDD.txt` en MariaDB.
2. Copia `src/main/resources/database.properties.example` como `src/main/resources/database.properties` y configura usuario y contraseña.
3. Construye el WAR con `mvn package` y despliega `target/Nominas.tomcat.war` en Tomcat 9.

Spring MVC registra las rutas mediante `DispatcherServlet`; los JSP existentes se resuelven desde `src/main/webapp/views`. La URL de conexión también se puede cambiar en `database.properties`.
