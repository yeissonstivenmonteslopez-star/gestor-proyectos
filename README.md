# Gestor de Proyectos - Backend (Spring Boot)

Proyecto minimal que implementa las entidades Usuario, Proyecto y Trazabilidad,
con DAOs, controllers y repositorios. Basado en el enunciado entregado.

## Instrucciones rápidas

1. Ajustar `src/main/resources/application.properties` con la URL, usuario y contraseña de MySQL.
2. Ejecutar con Maven:
   ```
   mvn spring-boot:run
   ```
3. Endpoints disponibles:
   - `GET /api/usuarios` - listar usuarios
   - `POST /api/usuarios` - crear usuario
   - `GET /api/usuarios/{id}` - buscar usuario por id
   - `GET /api/proyectos` - listar proyectos
   - `POST /api/proyectos` - crear proyecto (en body, enviar gestorAsignado con idUsuario)
   - `GET /api/proyectos/{id}` - detalle proyecto
   - `POST /api/trazabilidad` - registrar trazabilidad (en body enviar proyecto.idProyecto, usuarioQueRealiza.idUsuario, nuevoEstado y observacion opcional)
   - `GET /api/trazabilidad/proyecto/{id}` - historial ordenado por fecha desc

## Notas
- La implementación es mínima y pensada para fines académicos.
- Se utiliza `spring.jpa.hibernate.ddl-auto=update` para crear tablas automáticamente.
