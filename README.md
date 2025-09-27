# Gestión Médica - Prueba Técnica

Este proyecto es una API REST para la gestión de atenciones médicas, desarrollada con Spring Boot siguiendo el patrón Modelo-Vista-Controlador (MVC).

## Requisitos
- Java 17+
- Maven
- MySQL

## Configuración
1. Crea una base de datos llamada `bd_gestion_medicas` en MySQL (se crea automáticamente si no existe).
2. Configura el archivo `src/main/resources/application.properties` con tus credenciales de MySQL:

```
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_PASSWORD
```

## Ejecución
1. Clona el repositorio.
2. Ejecuta:
   ```
   ./mvnw spring-boot:run
   ```
3. La API estará disponible en `http://localhost:8080`

## Endpoints principales
- `POST /api/auth/login` - Login y generación de JWT
- `GET /api/atenciones` - Listado de atenciones (ADMIN, con paginación)
- `GET /api/atenciones/mias` - Atenciones del paciente autenticado
- `POST /api/atenciones` - Crear atención (ADMIN/MEDICO)
- `PUT /api/atenciones/{id}` - Actualizar atención (ADMIN/MEDICO)
- `DELETE /api/atenciones/{id}` - Eliminar atención (ADMIN)

## Seguridad
- Implementado con Spring Security y JWT
- Roles: PACIENTE, MEDICO, ADMIN
- Protección de rutas según rol

## Validaciones
- Validaciones básicas con anotaciones de Spring Validation

## Estructura del proyecto
- `entites/` - Entidades JPA
- `repositories/` - Repositorios JPA
- `services/` - Lógica de negocio
- `Controllers/` - Controladores REST
- `dto/` - Data Transfer Objects
- `security/` - Seguridad y JWT

---

**Autor:** [EderCuaresma]
