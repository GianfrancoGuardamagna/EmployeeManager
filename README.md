# 👥 Employee Management API

API REST para gestión de empleados construida con Spring Boot, implementando operaciones CRUD completas, validaciones, manejo de excepciones y documentación automática con Swagger.

## 🚀 Tecnologías

- **Backend:** Spring Boot 3.x
- **Base de datos:** PostgreSQL / MySQL
- **ORM:** Spring Data JPA
- **Validación:** Bean Validation (Hibernate Validator)
- **Documentación:** Swagger/OpenAPI 3.0
- **Build:** Maven

## 📋 Características

- ✅ CRUD completo de empleados
- ✅ Validación de datos con Bean Validation
- ✅ Manejo global de excepciones
- ✅ Respuestas de error personalizadas
- ✅ Documentación interactiva con Swagger UI
- ✅ Arquitectura en capas (Controller → Service → Repository)
- ✅ DTOs para separar lógica de negocio

## 🏗️ Arquitectura

```
src/main/java/com/tuapp/
├── controller/     # Endpoints REST
├── service/        # Lógica de negocio
├── repository/     # Acceso a datos (JPA)
├── model/          # Entidades JPA
├── dto/            # Data Transfer Objects
├── exception/      # Excepciones personalizadas
└── config/         # Configuración
```

## ⚙️ Requisitos previos

- Java 17 o superior
- Maven 3.6+
- PostgreSQL 12+ o MySQL 8+

## 🔧 Instalación

1. **Clonar el repositorio**
```bash
git clone https://github.com/tu-usuario/employee-management-api.git
cd employee-management-api
```

2. **Configurar base de datos**

Edita `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/employees_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

3. **Compilar y ejecutar**
```bash
mvn clean install
mvn spring-boot:run
```

La aplicación estará disponible en `http://localhost:8080`

## 📚 Documentación API (Swagger)

Una vez la aplicación esté corriendo, accede a:

🔗 **Swagger UI:** http://localhost:8080/swagger-ui.html

Aquí puedes:
- Ver todos los endpoints disponibles
- Probar las peticiones directamente desde el navegador
- Ver los modelos de datos
- Consultar las respuestas de ejemplo

## 📡 Endpoints principales

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/employees` | Obtener todos los empleados |
| GET | `/api/employees/{id}` | Obtener empleado por ID |
| POST | `/api/employees` | Crear nuevo empleado |
| PUT | `/api/employees/{id}` | Actualizar empleado |
| DELETE | `/api/employees/{id}` | Eliminar empleado |

## 🧪 Ejemplos de uso

### Crear un empleado

```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Juan",
    "lastName": "Pérez",
    "email": "juan.perez@example.com",
    "position": "Developer",
    "salary": 35000
  }'
```

### Obtener todos los empleados

```bash
curl http://localhost:8080/api/employees
```

### Obtener empleado por ID

```bash
curl http://localhost:8080/api/employees/1
```

### Actualizar empleado

```bash
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Juan",
    "lastName": "Pérez",
    "email": "juan.perez@example.com",
    "position": "Senior Developer",
    "salary": 45000
  }'
```

### Eliminar empleado

```bash
curl -X DELETE http://localhost:8080/api/employees/1
```

## 📝 Modelo de datos

### Employee

```json
{
  "id": 1,
  "firstName": "Juan",
  "lastName": "Pérez",
  "email": "juan.perez@example.com",
  "position": "Developer",
  "salary": 35000,
  "hireDate": "2024-01-15"
}
```

### Validaciones

- `firstName`: Obligatorio, 2-50 caracteres
- `lastName`: Obligatorio, 2-50 caracteres
- `email`: Obligatorio, formato email válido, único
- `position`: Obligatorio
- `salary`: Debe ser mayor a 0

## ⚠️ Manejo de errores

La API devuelve respuestas de error estructuradas:

```json
{
  "status": 404,
  "message": "Empleado no encontrado con id: 999",
  "timestamp": 1704123456789
}
```

Códigos de estado:
- `200 OK` - Operación exitosa
- `201 Created` - Recurso creado
- `400 Bad Request` - Error de validación
- `404 Not Found` - Recurso no encontrado
- `500 Internal Server Error` - Error del servidor

## 🐳 Docker (Opcional)

Si prefieres usar Docker:

```bash
docker-compose up -d
```

## 🔜 Mejoras futuras

- [ ] Autenticación con Spring Security + JWT
- [ ] Paginación y ordenamiento
- [ ] Búsqueda y filtros avanzados
- [ ] Tests unitarios y de integración
- [ ] Sistema de departamentos y jerarquías
- [ ] Auditoría de cambios

## 👤 Autor

**Gianfranco Guardamagna**
- GitHub: [@tu-usuario](https://github.com/tu-usuario)
- LinkedIn: [tu-perfil](https://linkedin.com/in/tu-perfil)
- Email: gguardamagna23@gmail.com

## 📄 Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.
