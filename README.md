# ForoHub
ForoHub es una API RESTful creada para el programa ONE de Alura y Oracle, que permite gestionar un foro de discusión sobre diversos temas dentro de cursos. La API permite a los usuarios interactuar con tópicos, cursos y respuestas. Además, proporciona autenticación y autorización mediante tokens JWT.

Nuestra API va a centrarse específicamente en los **tópicos**, y debe permitir a los usuarios:

- Crear un nuevo tópico  
- Mostrar todos los tópicos creados  
- Mostrar un tópico específico  
- Actualizar un tópico  
- Eliminar un tópico  

Es lo que conocemos comúnmente como **CRUD** (CREATE, READ, UPDATE, DELETE) y es muy parecido con lo que desarrollamos en el Hotel Alura, pero ahora usando un framework que va a facilitar mucho nuestro trabajo.

Al final de nuestro desarrollo tendremos una **API REST** con las siguientes funcionalidades:

- API con rutas implementadas siguiendo las mejores prácticas del modelo REST  
- Validaciones realizadas según reglas de negocio  
- Implementación de una base de datos para la persistencia de la información  
- Servicio de autenticación/autorización para restringir el acceso a la información  

---

## 1 Configuración del Entorno de Desarrollo

Asegúrate de tener los siguientes programas, archivos y versiones:

- **Java JDK**: versión 17 en adelante - [Descarga Java LTS](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)  
- **Maven**: versión 4 en adelante  
- **Spring Boot**: versión 3 en adelante - [Spring Initializr](https://start.spring.io/)  
- **MySQL**: versión 8 en adelante - [Instalador MySQL](https://dev.mysql.com/downloads/installer/)  
- **IDE**: IntelliJ IDEA - opcional - [Descarga IntelliJ](https://www.jetbrains.com/es-es/idea/download/?section=windows)  

> Si tienes más experiencia con otro banco relacional, como PostgreSQL, puedes usarlo sin problemas.  

**Artículos de referencia:**  
- [Instalación de MySQL en Windows - Alura Latam](https://www.aluracursos.com/blog/mysql-desde-la-descarga-e-instalacion-hasta-su-primera-tabla)  

---

## Configuración al crear el proyecto con Spring Initializr

- Java (versión 17 en adelante)  
- Maven (Initializr utiliza la versión 4)  
- Spring Boot  
- Proyecto en formato **JAR**  

**Dependencias sugeridas:**  

- Lombok  
- Spring Web  
- Spring Boot DevTools  
- Spring Data JPA  
- Flyway Migration  
- MySQL Driver  
- Validation  
- Spring Security  

---

## 2 Diagrama de Base de Datos

Para crear un tópico necesitamos las siguientes informaciones:

- id  
- título  
- mensaje  
- fecha de creación  
- status (estado del tópico)  
- autor  
- curso  

> Observación: Nuestro challenge se centra en los tópicos, por lo que el diagrama representa una base de datos más completa, pero no es obligatorio implementar todas las tablas presentes. Basta con centrarse en la tabla de tópicos.  

**Sugerencias de contenido:**  
- [Descargar MySQL Server](https://www.aluracursos.com/blog/descargar-mysql-serve)  
- [Base de datos relacional](https://www.aluracursos.com/blog/base-de-datos-relacional)  
- [Normalización de base de datos](https://www.aluracursos.com/blog/normalizacion-en-base-de-datos)  

**Herramientas de modelado:**  
- [MySQL Workbench](https://www.mysql.com/products/workbench/)  
- [Astah](https://astah.net/downloads/)  
- [DBDesigner4](https://www.fabforce.net/dbdesigner4/downloads.php)  
- [Lucidchart](https://lucid.app/documents#/dashboard)  

---

## 3 Instalación de MySQL

- Descarga e instala MySQL desde [aquí](https://dev.mysql.com/downloads/installer/)  
- Artículo de referencia: [Instalación en Windows](https://www.aluracursos.com/blog/descargar-mysql-serve)  

**Configuración en el proyecto Spring:**  

- Agrega dependencias en `pom.xml`:

  - Validation  
  - MySQL Driver  
  - Spring Data JPA  
  - Flyway Migration  

- Configura `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/{nombre}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.flyway.enabled=true
````

> Sugerencia: Antes de migraciones, crea la base de datos y configúrala.

---

## 4 Registro de un nuevo tópico

* Endpoint: `POST /topicos`
* Datos enviados en JSON: título, mensaje, autor y curso
* Usa `@RequestBody` para recibir los datos y `save` del `JpaRepository` para persistirlos
* Validaciones: todos los campos son obligatorios; no permitir registros duplicados
* Sugerencia: usa `@Valid` para validar datos

---

## 5 Listado de tópicos

* Endpoint: `GET /topicos`
* Retorna: título, mensaje, fecha de creación, estado, autor y curso en JSON
* Uso de `findAll()` de `JpaRepository`
* Opcional: ordenar por fecha, filtrar por curso o año, paginación con `@PageableDefault`

---

## 6 Detalle de tópicos

* Endpoint: `GET /topicos/{id}`
* Retorna los detalles del tópico solicitado
* Usa `@PathVariable` para recibir el ID
* Validación: verificar que el ID exista en la base de datos

---

## 7 Actualización de tópico

* Endpoint: `PUT /topicos/{id}`
* Aplica las mismas reglas de negocio que el registro
* Usa `@PathVariable` para el ID
* Validación: verificar existencia con `Optional.isPresent()`

---

## 8 Eliminación de tópico

* Endpoint: `DELETE /topicos/{id}`
* Usa `@PathVariable` para el ID
* Validación: verificar existencia antes de eliminar
* Método `deleteById` de `JpaRepository`

---

## 9 Pruebas de la API

* Puedes usar herramientas como:

  * [Postman](https://www.postman.com)
  * [Insomnia](https://insomnia.rest)

---

## 10 GitHub

* Mantén tu proyecto actualizado en GitHub y actualiza el README con nuevas funcionalidades

---

## 11 Autenticación

* Solo usuarios autenticados pueden interactuar con la API
* Agrega **Spring Security** si no lo hiciste
* Configura `SecurityConfigurations` con `@Configuration` y `@EnableWebSecurity`
* Usa `@RestController` y `@RequestMapping` para el controller de login
* Recibe datos con `@PostMapping`, `@RequestBody` y `@Valid`

---

## 12 Token JWT

* Usa JWT para autenticación y seguridad
* Agrega la biblioteca [Auth0 JWT](https://jwt.io/) en `pom.xml`
* Implementa `TokenService` para generar y validar tokens
* Configura fecha de expiración y contraseña secreta en `application.properties`
* Inyecta la clase en tu controlador de autenticación

---

## 13 Control de acceso

* Usa el token JWT para autenticar acciones de CRUD de tópicos
* Valida el token antes de cada solicitud
* Sugerencia: crea un filter o interceptor para evitar repetir código

---

## Autor

Proyecto desarrollado por **Iván Maldonado** en el marco del curso *"Java y Spring Boot"* de **Alura Latam** junto con **Oracle, ONE G6**.

