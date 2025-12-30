# Prueba Técnica Backend – CRUD de Tasks con JWT

##  Descripción

Este proyecto corresponde a una **prueba técnica para Lógika**, cuyo objetivo es construir una API REST funcional con autenticación y un CRUD de tareas (*Tasks*).

la solución fue implementada en **Java 17 con Spring Boot**, priorizando una arquitectura limpia, seguridad con JWT y ejecución simple mediante Docker.

La API permite:

* Autenticación de usuarios mediante **JWT**
* CRUD completo de tareas
* Paginación, filtrado y ordenación
* Persistencia en **PostgreSQL**
* Migraciones automáticas con **Flyway**

El proyecto está completamente dockerizado y puede ejecutarse con un solo comando.



## Tecnologías utilizadas

* **Java 17**
* **Spring Boot**
* **Spring Security (JWT)**
* **Spring Data JPA**
* **Spring Web**
* **Spring Validation**
* **PostgreSQL 17**
* **Flyway** (migraciones de base de datos)
* **Docker & Docker Compose**
* **Lombok**



## ️ Modelo de datos

La aplicación maneja dos entidades principales: **User** y **Task**, ambas creadas automáticamente mediante **Flyway** al iniciar la aplicación.



###  Tabla `users`

Representa los usuarios del sistema que pueden autenticarse mediante JWT.

```java
@Entity(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    private Long idUsuario;

    @Column(unique = true)
    private String gmail;

    private String password;
}
```

#### Usuario inicial

El usuario administrador se crea **automáticamente** mediante una migración de **Flyway** al arrancar la aplicación por primera vez.

* Gmail: `admin@gmail.com`
* Password: `admin123`

No es necesario crear el usuario manualmente.


###  Tabla `tasks`

Entidad principal del sistema, utilizada para el CRUD de tareas.

```java
@Entity
@Table(
    name = "tasks",
    indexes = {
        @Index(name = "idx_task_created_at", columnList = "created_at"),
        @Index(name = "idx_task_status", columnList = "status")
    }
)
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Column(nullable = false)
    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

###  Índices y justificación

La entidad principal es `Task`. Se definieron **índices** para mejorar el rendimiento en consultas frecuentes:

```java
@Table(
    name = "tasks",
    indexes = {
        @Index(name = "idx_task_created_at", columnList = "created_at"),
        @Index(name = "idx_task_status", columnList = "status")
    }
)
```

###  Justificación de índices

* `created_at`: optimiza ordenamientos y paginación por fecha de creación.
* `status`: optimiza filtrado por estado (`pending`, `in_progress`, `done`).



## ️ Arquitectura del proyecto

El proyecto sigue una **arquitectura en capas**, buscando separación de responsabilidades, mantenibilidad y escalabilidad. La estructura principal es la siguiente:

```
com.pruebaTecnica
├── Config          # Configuraciones generales (Security, JWT, Beans, CORS, etc.)
├── Controllers     # Controladores REST (endpoints de la API)
├── DTO             # Objetos de transferencia de datos (request / response)
├── Enum            # Enumeraciones (por ejemplo, estados de Task)
├── Exceptions      # Manejo centralizado de errores y excepciones personalizadas
├── Filters         # Filtros (JWT Filter, validaciones de seguridad)
├── Models          # Entidades JPA (User, Task)
├── Repository      # Repositorios JPA (acceso a base de datos)
├── Services        # Lógica de negocio
├── Utils           # Utilidades y helpers comunes
└── PruebaTecnica   # Clase principal de arranque (Spring Boot)

resources
├── db
│   └── migration   # Migraciones Flyway (creación de tablas y usuario inicial)
└── application.properties
```

###  Decisiones de arquitectura

* **Controllers**: solo exponen endpoints y validan requests
* **Services**: contienen la lógica de negocio
* **Repository**: abstraen el acceso a datos
* **DTOs**: evitan exponer entidades directamente
* **Filters + Config**: encapsulan la seguridad con JWT
* **Flyway**: asegura consistencia de base de datos desde el arranque

Esta estructura facilita pruebas, mantenimiento y posibles extensiones futuras.



##  Instrucciones de ejecución

### Requisitos

* Docker
* Docker Compose

### Pasos

1. Clonar el repositorio
2. Desde la raíz del proyecto ejecutar:

```bash
docker-compose up --build -d
```

3. La aplicación quedará disponible en:

```
http://localhost:8080
```

No se requieren pasos adicionales.



##  Variables de entorno

Las variables se configuran directamente en `docker-compose.yml`:

```yaml
SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5440/pruebaTecnica
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres
JWT_SECRET_KEY=E4xEHxWa6AUHmbfvQxQiBM1oECP07drQ7/WdIyCWgxE=
```


##  PostgreSQL con Docker

PostgreSQL se levanta automáticamente usando Docker Compose:

```yaml
postgres:
  image: postgres:17
  container_name: postgres_spring
  restart: always
  environment:
    POSTGRES_DB: pruebaTecnica
    POSTGRES_USER: postgres
    POSTGRES_PASSWORD: postgres
  ports:
    - "5440:5432"
  volumes:
    - postgres_data:/var/lib/postgresql/data
```



##  Autenticación

### Login

**Endpoint:**

```
POST /api/v1/auth/login
```

**Credenciales iniciales (usuario creado automáticamente por Flyway):**

* Gmail: `admin@gmail.com`
* Password: `admin123`

###  Request (Postman)

```json
{
  "gmail": "admin@gmail.com",
  "password": "admin123"
}
```

 **Ejemplo en Postman**

![img_2.png](images/img_2.png)

###  Response

```json
{
  "message": "Login exitoso",
  "status": 200,
  "timestamp": "2025-30 12:08:16",
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6W10sInN1YiI6ImFkbWluQGdtYWlsLmNvbSIsImlhdCI6MTc2NzExNDQ5NiwiZXhwIjoxNzY3MjAwODk2fQ.dopB_UaR6pDyRo-UQ_Z0OfBC9Yomo3ApE1XmU0tgBSI",
  "url": "/api/v1/auth/login"
}
```

 **Respuesta exitosa**

![img_3.png](images/img_3.png)

El token JWT devuelto debe enviarse en los siguientes endpoints usando el header:

```
Authorization: Bearer <token>
```


##  Endpoints de Tasks

> Todos los endpoints requieren autenticación JWT



###  Obtener todas las tareas

**Endpoint:**

```
GET /api/v1/task/getAllTasks
```

**Parámetros opcionales:**

* `page` (default: 0)
* `size` (default: 5)
* `search`
* `status` (`pending`, `in_progress`, `done`)
* `sort`

###  Request 


![img_4.png](images/img_4.png)

###  Response

```json
{
  "content": [
    {
      "id": 20,
      "title": "SEO para landing page",
      "description": "Optimizar etiquetas y contenido para buscadores.",
      "status": "PENDING",
      "createdAt": "2025-12-30T18:49:51.922591"
    },
    {
      "id": 19,
      "title": "Configurar CI/CD",
      "description": "Pipeline automático para testing y deploy.",
      "status": "IN_PROGRESS",
      "createdAt": "2025-12-30T18:49:51.922591"
    },
    {
      "id": 18,
      "title": "Prototipo en Figma",
      "description": "Diseñar las pantallas principales.",
      "status": "DONE",
      "createdAt": "2025-12-30T18:49:51.922591"
    },
    {
      "id": 17,
      "title": "Crear endpoint de métricas",
      "description": "Exponer datos de rendimiento del sistema.",
      "status": "PENDING",
      "createdAt": "2025-12-30T18:49:51.922591"
    },
    {
      "id": 16,
      "title": "Capacitación del equipo",
      "description": "Explicar uso del panel administrativo.",
      "status": "DONE",
      "createdAt": "2025-12-30T18:49:51.922591"
    }
  ],
  "empty": false,
  "first": true,
  "last": false,
  "number": 0,
  "numberOfElements": 5,
  "pageable": {
    "offset": 0,
    "pageNumber": 0,
    "pageSize": 5,
    "paged": true,
    "sort": {
      "empty": false,
      "sorted": true,
      "unsorted": false
    },
    "unpaged": false
  },
  "size": 5,
  "sort": {
    "empty": false,
    "sorted": true,
    "unsorted": false
  },
  "totalElements": 20,
  "totalPages": 4
}
```
**Respuesta exitosa**

![img_6.png](images/img_6.png)



###  Obtener tarea por ID

**Endpoint:**

```
GET /api/v1/task/getTask?idTask=1
```

###  Request

![img_7.png](images/img_7.png)

###  Response

```json
{
  "id": 1,
  "title": "Realizar comida",
  "description": "debo hacer mi almuerzo",
  "status": "pending",
  "createdAt": "2025-01-01T10:00:00"
}
```

**Respuesta exitosa**

![img_9.png](images/img_9.png)



###  Crear tarea

**Endpoint:**

```
POST /api/v1/task/createTask
```

###  Request

```json
{
  "title": "Realizar comida",
  "description": "debo hacer mi almuerzo",
  "status": "pending"
}
```

![img_10.png](images/img_10.png)

###  Response

```json
{
  "id": 2,
  "title": "Realizar comida",
  "description": "debo hacer mi almuerzo",
  "status": "pending",
  "createdAt": "2025-01-01T11:00:00"
}
```

**Respuesta exitosa**

![img_11.png](images/img_11.png)



###  Actualizar tarea

**Endpoint:**

```
PUT /api/v1/task/updateTask?idTask=1
```

###  Request

```json
{
  "title": "Realizar comida",
  "description": "Almuerzo actualizado",
  "status": "in_progress"
}
```

![img_12.png](images/img_12.png)

###  Response

```json
{
  "id": 1,
  "title": "Realizar comida",
  "description": "Almuerzo actualizado",
  "status": "in_progress",
  "createdAt": "2025-01-01T10:00:00"
}
```

**Respuesta exitosa**

![img_13.png](images/img_13.png)



###  Eliminar tarea

**Endpoint:**

```
DELETE /api/v1/task/deleteTask?idTask=1
```

###  Request

![img_14.png](images/img_14.png)

###  Response

```json
{
  "message": "Task eliminada correctamente"
}
```

**Respuesta exitosa**
![img_15.png](images/img_15.png)

---

