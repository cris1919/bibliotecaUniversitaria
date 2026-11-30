# Biblioteca universitaria

Aplicación web para administrar el catálogo y los préstamos de una biblioteca. Está desarrollada con Java, Spring Boot, Spring MVC, Thymeleaf, Spring Data JPA y MySQL.

## Requisitos

- JDK 21 o posterior. El proyecto declara Java 21; un JDK más nuevo también sirve.
- Windows con PowerShell para los comandos de esta guía.
- Acceso a la base MySQL configurada en `src/main/resources/application.properties`.
- La contraseña de MySQL, disponible como variable de entorno `DB_PASSWORD`.

## Ejecutar en PowerShell

Abre PowerShell en la carpeta `biblioteca`, donde están `pom.xml` y `mvnw.cmd`. En este proyecto esa carpeta contiene el código de la aplicación.

Comprueba que Java esté disponible:

```powershell
java -version
```

Define la contraseña de la base para la terminal actual y arranca la aplicación:

```powershell
$env:DB_PASSWORD = "CONTRASEÑA_DE_MYSQL"
.\mvnw spring-boot:run
```

La variable solo se conserva mientras esa ventana de PowerShell permanezca abierta. No escribas la contraseña en este README ni la subas al repositorio.

Si PowerShell no reconoce `mvnw`, confirma que estás dentro de `biblioteca` y ejecuta `.\mvnw.cmd spring-boot:run`. Si aparece un error que indica que falta `.mvn\wrapper\maven-wrapper.properties`, el Maven Wrapper está incompleto y debe recuperarse junto con el proyecto.

Al iniciar correctamente, abre [http://localhost:8081](http://localhost:8081). La página raíz redirige al catálogo de libros. El sistema requiere conexión a MySQL; si aparece `Access denied`, revisa `DB_PASSWORD` y que la cuenta de la base permita conexiones desde tu red.

## Configuración

La configuración se encuentra en `src/main/resources/application.properties`:

- Puerto web: `8081`.
- Motor: MySQL con conexión TLS requerida.
- Usuario y URL: definidos en las propiedades de datasource.
- Contraseña: se lee desde `DB_PASSWORD`.
- Hibernate: `spring.jpa.hibernate.ddl-auto=update` actualiza el esquema automáticamente al iniciar.

No uses credenciales reales en archivos versionados. Para producción, desactiva `spring.jpa.show-sql` y gestiona las credenciales con el entorno donde se despliegue la aplicación.

## Seguridad

- Las contraseñas de las cuentas de bibliotecario se almacenan usando BCrypt, como hashes; no se guardan en texto legible. Al iniciar sesión, la aplicación verifica la contraseña ingresada contra el hash almacenado.
- El sistema tiene un único rol: `ADMIN`. Las cuentas autorizadas con este rol pueden acceder a las funciones de administración.
- La contraseña de conexión a MySQL se obtiene de la variable de entorno `DB_PASSWORD`.

## Estructura principal

```text
src/main/java/com/biblioteca/
  config/       Configuración web, control de sesión y codificación de contraseñas
  controllers/  Rutas, formularios y selección de vistas
  models/       Entidades JPA
  repository/   Repositorios Spring Data para persistencia
  services/     Operaciones y reglas del sistema
src/main/resources/
  templates/    Vistas Thymeleaf
  static/       CSS y otros recursos estáticos
```

Los controladores atienden las solicitudes y delegan las operaciones en servicios. Los servicios coordinan las reglas de negocio y repositorios; estos últimos acceden a MySQL mediante JPA.

## Funcionalidades y rutas

| Método | Ruta | Función |
|---|---|---|
| GET | `/` | Redirige al catálogo |
| GET | `/login` | Muestra el inicio de sesión |
| POST | `/login` | Verifica credenciales del bibliotecario |
| GET | `/logout` | Cierra la sesión |
| GET | `/libros` | Lista libros y muestra el formulario |
| POST | `/libros/guardar` | Registra un libro |
| GET | `/autores` | Lista autores |
| POST | `/autores/guardar` | Registra un autor |
| GET | `/categorias` | Lista categorías |
| POST | `/categorias/guardar` | Registra una categoría |
| GET | `/ejemplares` | Lista ejemplares |
| POST | `/ejemplares/guardar` | Registra un ejemplar |
| GET | `/usuarios` | Lista usuarios de biblioteca |
| POST | `/usuarios/guardar` | Registra un usuario |
| GET | `/bibliotecarios` | Administra bibliotecarios (requiere rol `ADMIN`) |
| POST | `/bibliotecarios/guardar` | Registra un bibliotecario (requiere rol `ADMIN`) |
| GET | `/prestamos` | Lista préstamos y muestra el formulario |
| POST | `/prestamos/guardar` | Registra un préstamo |
| POST | `/prestamos/devolver/{id}` | Registra la devolución del préstamo indicado |

Todas las rutas, excepto inicio de sesión, archivos CSS y página de error, requieren una sesión. El único rol del sistema es `ADMIN`.

## Modelo de datos

Hibernate crea o actualiza las tablas a partir de las entidades JPA. Las relaciones principales son:

- `libro` referencia a `categoria` y se relaciona con `autor` mediante `libro_autor`.
- `ejemplar` referencia a `libro`.
- `prestamo` referencia a `usuario`, `ejemplar` y `bibliotecario`.
- `bibliotecario` contiene nombre de usuario, contraseña codificada y rol.

## Pruebas y compilación

Desde la carpeta `biblioteca`:

```powershell
.\mvnw.cmd test
.\mvnw.cmd package
```

Los comandos requieren que el Maven Wrapper esté completo y acceso a los repositorios de dependencias de Maven.
