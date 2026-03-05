# 🚀 ForoHub API REST

API REST desarrollada con **Spring Boot 3** para la gestión de tópicos de un foro.
Permite realizar operaciones CRUD completas, con autenticación y autorización mediante **JWT**.

---

## 📌 Descripción del Proyecto

ForoHub es una API que permite a los usuarios autenticados:

* ✅ Crear un nuevo tópico
* ✅ Listar todos los tópicos
* ✅ Ver un tópico específico
* ✅ Actualizar un tópico
* ✅ Eliminar un tópico

La aplicación sigue las mejores prácticas del modelo **REST**, implementa validaciones de negocio, persistencia con base de datos relacional y control de acceso con **Spring Security + JWT**.

---

# 🛠 Tecnologías Usadas

* ☕ **Java 17+**
* 🌱 **Spring Boot 3+**
* 🔐 **Spring Security**
* 🗄 **Spring Data JPA**
* 🐬 **MySQL 8+**
* 🔄 **Flyway Migration**
* 📦 **Maven 4+**
* 🧩 **Lombok**
* 🧪 Postman / Insomnia (para pruebas)
* 🔑 JWT (JSON Web Token – Auth0)

---

# 🗄 Estructura de la Base de Datos

## 📌 Tabla: `topicos`

| Campo          | Tipo     | Descripción           |
| -------------- | -------- | --------------------- |
| id             | BIGINT   | Identificador único   |
| titulo         | VARCHAR  | Título del tópico     |
| mensaje        | TEXT     | Contenido del mensaje |
| fecha_creacion | DATETIME | Fecha de creación     |
| status         | VARCHAR  | Estado del tópico     |
| autor          | VARCHAR  | Autor del tópico      |
| curso          | VARCHAR  | Curso relacionado     |

### 🔐 Tabla: `usuarios`

| Campo    | Tipo    | Descripción           |
| -------- | ------- | --------------------- |
| id       | BIGINT  | Identificador único   |
| login    | VARCHAR | Nombre de usuario     |
| password | VARCHAR | Contraseña encriptada |

> ⚠️ Las tablas son creadas mediante migraciones con Flyway.

---

# 🔗 Endpoints

## 🔐 Autenticación

### POST `/login`

Genera el token JWT.

**Request Body**

```json
{
  "login": "usuario",
  "password": "contraseña"
}
```

**Response**

```json
{
  "token": "jwt_token_generado"
}
```

---

## 📚 Tópicos

> ⚠️ Todos los endpoints requieren token JWT en el header:

```
Authorization: Bearer {token}
```

---

### 🟢 Crear Tópico

**POST** `/topicos`

```json
{
  "titulo": "Duda sobre Spring",
  "mensaje": "¿Cómo funciona JPA?",
  "autor": "Juan",
  "curso": "Spring Boot"
}
```

---

### 📄 Listar Tópicos

**GET** `/topicos`

Opcional:

* Paginación
* Orden por fecha
* Filtro por curso y año

---

### 🔍 Detalle de Tópico

**GET** `/topicos/{id}`

---

### ✏ Actualizar Tópico

**PUT** `/topicos/{id}`

---

### ❌ Eliminar Tópico

**DELETE** `/topicos/{id}`

---

# ⚙ Instalación y Ejecución

## 1️⃣ Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/forohub.git
cd forohub
```

---

## 2️⃣ Configurar Base de Datos

Crear la base de datos en MySQL:

```sql
CREATE DATABASE forohub;
```

Configurar `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost/forohub
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true

jwt.secret=tu_clave_secreta
jwt.expiration=86400000
```

---

## 3️⃣ Ejecutar el Proyecto

Desde la raíz del proyecto:

```bash
mvn clean install
mvn spring-boot:run
```

La API estará disponible en:

```
http://localhost:8080
```

---

# 🔐 Autenticación

La API utiliza **Spring Security** junto con **JWT** para proteger los endpoints.

## 📌 Flujo de autenticación

1. El usuario envía credenciales a `/login`
2. Si son válidas, se genera un **JWT**
3. El cliente debe enviar el token en el header:

```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

4. Un **Filter** valida el token en cada request.
5. Si el token es válido, se permite el acceso a los recursos.

---

# 📌 Reglas de Negocio Implementadas

* Todos los campos del tópico son obligatorios.
* No se permiten tópicos duplicados (mismo título y mensaje).
* Solo usuarios autenticados pueden acceder a la API.
* El ID es obligatorio para operaciones de actualización, consulta y eliminación.
* Validación de existencia antes de actualizar o eliminar.

---

# 🧪 Pruebas

Puedes probar la API usando:

* Postman
* Insomnia

Agrega esta sección al final de tu `README.md` 👇

---

## 👨‍💻 Autor

Proyecto desarrollado por **Iván Maldonado** en el marco del curso *"Java y Spring Boot"* de **Alura Latam** junto con **Oracle**, programa **ONE G6 (Oracle Next Education)**.

---

