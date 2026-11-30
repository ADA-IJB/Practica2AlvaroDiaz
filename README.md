# MatriculasSpring

Aplicación REST para gestionar reservas en un instituto, esto incluye profesores, aulas y las franjas horarias disponibles. La API permite consultar, crear, actualizar y eliminar registros, y persiste los datos en MySQL mediante Spring Data JPA.

## Tecnologías

- Java 21
- Spring Boot 4.1.1 y Spring MVC
- Spring Data JPA / Hibernate
- Spring Security y JWT
- MySQL
- Maven (incluye Maven Wrapper)

## Requisitos

- JDK 25 instalado y disponible (`java` y `javac`).
- MySQL en ejecución y permisos para crear o utilizar la base de datos `centro`.
- Postman para enviar peticiones a la API.
- Un navegador para el FrontEnd.

## Instalación y ejecución

1. Clona el repositorio y entra en el directorio del proyecto:

   ```bash
   git clone https://github.com/ADA-IJB/ProjectoClaseJavaSpringReservas.git
   cd ProjectoClaseJavaSpringReservas
   ```

2. Configura la conexión a MySQL en `src/main/resources/application.properties`. Ajusta la URL, el usuario y la contraseña a tu entorno. No publiques credenciales reales en el repositorio.

   La configuración actual apunta a `localhost:3306` y a la base de datos `matriculas`. La URL incluye `createDatabaseIfNotExist=true`; el usuario de MySQL debe tener permisos suficientes para crearla si todavía no existe.

3. Inicia la aplicación:

   ```bash
   ./mvnw spring-boot:run
   ```

   En Windows puedes utilizar:

   ```bat
   mvnw.cmd spring-boot:run
   ```

   Spring Boot inicia el servidor en `http://localhost:8080`. Hibernate está configurado para actualizar el esquema de la base de datos (`spring.jpa.hibernate.ddl-auto=update`).

## Autenticación y seguridad

Las rutas `/auth/**` son públicas. El resto de la API requiere un JWT válido en la cabecera `Authorization: Bearer <token>`. La aplicación no utiliza sesiones de servidor.

1. Registra una cuenta con `POST /auth/register` y un cuerpo JSON con `nombre`, `email` y `password`. También puedes incluir `apellidos` y `fechaNacimiento` (formato `AAAA-MM-DD`). El registro crea un usuario activo con `ROLE_USER` y guarda la contraseña cifrada con BCrypt. Si el email ya existe, responde `409 Conflict`.
2. Inicia sesión con `POST /auth/login`, enviando un JSON con `email` y `password`. Si las credenciales son correctas, la respuesta `200 OK` contiene el campo `token`; si no lo son, devuelve `401 Unauthorized`.
3. Envía el token en la cabecera `Authorization` de cada petición a una ruta protegida. No envíes un token inválido a las rutas públicas, ya que también se intentará validar.

Los JWT se firman con HS256, tienen el emisor `App-Incidencias` y perduran incluso después de reiniciar la apliación.

## Uso desde Postman

1. Asegúrate de que MySQL y la aplicación estén en ejecución.
2. Crea una petición en Postman y utiliza `http://localhost:8080` como base URL.
3. Registra un usuario y solicita un token mediante las rutas de autenticación descritas arriba.
4. En las peticiones protegidas, selecciona **Authorization → Bearer Token** y pega el token recibido.
5. Selecciona el método HTTP correspondiente y añade la ruta indicada en la tabla de endpoints.
6. Para `POST`, `PUT` y `PATCH`, selecciona **Body → raw → JSON** y establece `Content-Type: application/json`.
7. Envía la petición y consulta el código HTTP y el cuerpo de la respuesta.

### Ejemplos

Crear una incidencia con `POST /incidencias`:

```json
{
   "mensajeIncidencia": "Mensaje",
   "estado": "ABIERTA"
}
```

### Endpoints disponibles

| Método | Ruta | Uso | Respuestas principales |
|---|---|---|---|
| `POST` | `/auth/register` | Registrar una cuenta | `201 Created`, `400 Bad Request`, `409 Conflict` |
| `POST` | `/auth/login` | Iniciar sesión y obtener un JWT | `200 OK`, `400 Bad Request`, `401 Unauthorized` |
| `GET` | `/incidencias` | Listar incidencias (admin y técnico) | `200 OK` |
| `GET` | `/incidencias/{id}` | Consultar una incidencias (solo se pueden consultar las propias si no eres técnico o admin) | `200 OK`, `404 Not Found` |
| `POST` | `/incidencias` | Crear una incidencia | `201 Created` |
| `PUT` | `/incidencias/{id}` | Actualizar una incidencia existente (admin y técnicos) | `200 OK`, `404 Not Found` |
| `DELETE` | `/incidencias/{id}` | Eliminar una incidencia (solo admin) | `204 No Content` |

## Frontend

La carpeta `frontend/` contiene una interfaz web en HTML, CSS y JavaScript puro (sin frameworks) para gestionar las reservas y hacer alguna consulta.

1. Arranca el backend (`./mvnw spring-boot:run`).
2. Abre el archivo index del frontend desde un navegador y ya estas listo para funcionar.

## Estructura del código

- `controller/`: controladores REST, incluido el de autenticación.
- `service/`: servicios de negocio y autenticación, incluida la generación JWT.
- `config/`: configuración de seguridad.
- `entity/`: entidades JPA y sus campos.
- `repository/`: repositorios Spring Data JPA.
- `src/main/resources/application.properties`: configuración de la aplicación y de la conexión a MySQL.
- `frontend/`: interfaz web estática (`index.html`, `css/`, `js/`).
- `src/test/`: pruebas automatizadas.

## Uso de IA

No se ha usado la IA para ninguna parte de este proyecto.

## Problemas encontrados

La práctica ha ido bien mayormente, no ha habido ningún problema que sea especialmente destacable.