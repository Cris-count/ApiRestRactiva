# Sistema Dulces - Categorías (Backend)

Sistema de microservicios reactivos para la gestión de **dulces** y **categorías**, con autenticación JWT, control de acceso por roles y arquitectura hexagonal.

## Resumen del sistema

- **Auth Service** (puerto 8080): registro (crear cuenta), login, generación y validación de JWT. Usuarios de ejemplo: `admin` / `user` con contraseña `password`. Roles: ADMIN, USER.
- **Category Service – Servicio A** (puerto 8081): CRUD de categorías de dulces. Persistencia en MySQL (R2DBC).
- **Sweet Service – Servicio B** (puerto 8082): CRUD de dulces asociados a categorías. Persistencia en PostgreSQL (R2DBC).

## Arquitectura general

- Tres microservicios independientes.
- Auth centralizado: solo el Auth Service genera tokens; Category y Sweet validan el JWT con el mismo secreto.
- Bases de datos: MySQL (auth_db, category_db) y PostgreSQL (dulces_db).
- Comunicación: REST; los clientes envían el header `Authorization: Bearer <token>` a Category y Sweet.

## Diseño de microservicios

| Servicio   | Puerto | Base de datos | Responsabilidad                    |
|-----------|--------|----------------|-------------------------------------|
| auth-service      | 8080   | MySQL (auth_db)     | Login, JWT, validación de token     |
| category-service  | 8081   | MySQL (category_db) | CRUD categorías                     |
| sweet-service     | 8082   | PostgreSQL (dulces_db) | CRUD dulces (con categoriaId) |

## Modelo de dominio

### Sweet (Dulce)
- id, nombre, precio, marca, descripcion, categoriaId, estado, fechaCreacion

### Category (Categoría)
- id, nombre, descripcion, estado

### Relación
- Un dulce pertenece a una categoría (categoriaId). La categoría existe en el Category Service; el Sweet Service solo guarda el ID.

## Estructura de carpetas (por servicio)

Cada microservicio sigue arquitectura hexagonal:

```
src/main/java/com/example/<service>/
  domain/
    model/          # Entidades de dominio
    port/           # Puertos (interfaces de salida)
  application/
    usecase/        # Casos de uso
  adapters/
    inbound/
      controller/   # Controladores REST
      dto/          # DTOs de entrada/salida
      mapper/       # Mappers DTO <-> dominio
    outbound/
      repository/   # Adaptadores R2DBC
  infrastructure/
    config/         # Security, JWT, beans
    dto/            # ApiResponse común
    entity/         # Entidades R2DBC
    exception/      # Manejo global de errores
```

## Endpoints

### Auth Service (8080)
- `POST /auth/register` — Crear cuenta. Body: `{"username":"nuevousuario","password":"password123","role":"USER"}` (role opcional: USER o ADMIN; por defecto USER). Mín. 3 y 6 caracteres. Respuesta 201 con id, username y role, o 409 si el usuario ya existe.
- `POST /auth/login` — Body: `{"username":"admin","password":"password"}` → devuelve `token` y `username`.
- `POST /auth/validate` — Header `Authorization: Bearer <token>` → devuelve `{"valid": true/false}`.

### Category Service (8081)
- `GET /api/categories` — Listar categorías (ADMIN, USER).
- `GET /api/categories/{id}` — Obtener por ID (ADMIN, USER).
- `POST /api/categories` — Crear (solo ADMIN).
- `PUT /api/categories/{id}` — Actualizar (solo ADMIN).
- `DELETE /api/categories/{id}` — Eliminar (solo ADMIN).

### Sweet Service (8082)
- `GET /api/sweets` — Listar dulces (ADMIN, USER).
- `GET /api/sweets/{id}` — Obtener por ID (ADMIN, USER).
- `POST /api/sweets` — Crear (solo ADMIN).
- `PUT /api/sweets/{id}` — Actualizar (solo ADMIN).
- `DELETE /api/sweets/{id}` — Eliminar (solo ADMIN).

## Seguridad (Spring Security + JWT)

- **ADMIN**: acceso completo (crear, actualizar, eliminar, consultar) en Category y Sweet.
- **USER**: solo consultar (GET) en categorías y dulces.
- Endpoints protegidos: requieren header `Authorization: Bearer <token>`.
- Token inválido o expirado → 401.

## Programación reactiva

- Spring WebFlux, `Mono` y `Flux` en capa de aplicación y adaptadores.
- R2DBC para MySQL (auth, category) y PostgreSQL (sweet). Sin JPA/Hibernate/JdbcTemplate/RestTemplate.

## Manejo global de errores

Respuesta JSON uniforme en todos los servicios:

```json
{
  "timestamp": "2025-03-06T...",
  "status": 200,
  "message": "OK",
  "data": { ... },
  "path": "/api/categories"
}
```

Errores: validación (400), no encontrado (404), no autorizado (401), acceso denegado (403), error interno (500).

## Cómo ejecutar con Docker

Desde la raíz del proyecto:

```bash
docker-compose up
```

- MySQL: 3306, bases `auth_db` y `category_db` creadas por scripts en `mysql-init/`.
- PostgreSQL: 5432, base `dulces_db`, tabla `sweets` creada por `postgres-init/01-schema.sql`.
- Auth: 8080, Category: 8081, Sweet: 8082.

### Ejemplo de flujo

1. Login:
   ```bash
   curl -X POST http://localhost:8080/auth/login -H "Content-Type: application/json" -d "{\"username\":\"admin\",\"password\":\"password\"}"
   ```
2. Usar el `token` en Category/Sweet:
   ```bash
   curl -X GET http://localhost:8081/api/categories -H "Authorization: Bearer <token>"
   curl -X POST http://localhost:8081/api/categories -H "Authorization: Bearer <token>" -H "Content-Type: application/json" -d "{\"nombre\":\"Chocolates\",\"descripcion\":\"Dulces de chocolate\"}"
   ```

## Ejecución local (sin Docker)

1. Tener MySQL (auth_db, category_db) y PostgreSQL (dulces_db) corriendo y ejecutar los scripts de `mysql-init/` y `postgres-init/` según corresponda.
2. En cada servicio (`auth-service`, `category-service`, `sweet-service`):
   ```bash
   mvn spring-boot:run
   ```
3. Usar los mismos puertos y variables de `application.yml` (o ajustar URLs de BD y `jwt.secret` si es necesario).

## Requisitos

- Java 17+
- Maven 3.9+
- Docker y Docker Compose (para `docker-compose up`)
