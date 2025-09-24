# Desafío: Aplicación de Tareas (Angular + Spring Boot)

Este repositorio contiene **el código fuente listo para compilar** de un proyecto de ejemplo que cumple con los requisitos del PDF del desafío (frontend en Angular y backend en Spring Boot). El PDF original de requisitos fue provisto por el usuario. fileciteturn0file0

---

## Estructura del ZIP

- `backend/` - Proyecto Spring Boot (Java 11, Spring Boot 2.7.12) empaquetado como WAR (lista para Tomcat).
- `frontend/` - Proyecto Angular (versión objetivo: 15 compatible). Contiene el código fuente. Ejecuta `ng build --output-path=dist/frontend` para generar la build.
- `README.md` (esta archivo) - Instrucciones.

---

## Requisitos previos

- Java 11 (JDK 11)
- Maven 3.6+
- Node 18+ y npm
- Angular CLI (opcional, puede usar `npx @angular/cli`)

---

## Backend (Spring Boot) - Resumen

- Endpoints REST:
  - `GET  /api/tasks` - listar tareas
  - `POST /api/tasks` - crear tarea `{ "titulo": "...", "descripcion": "..." }`
  - `PUT  /api/tasks/{id}/completar` - marcar como completada
  - `DELETE /api/tasks/{id}` - eliminar tarea

- Persistencia via JPA/Hibernate.
- Archivo `application.properties` con plantilla para SQL Server.
- Logback configurado (logback-spring.xml).
- Empaquetado WAR (packaging = war). Clase principal extiende `SpringBootServletInitializer` para desplegar en Tomcat.

### Cómo compilar backend (generar `backend.war`)

1. Configure `backend/src/main/resources/application.properties` con los datos de su base de datos SQL Server.

2. El WAR se generará en `backend/target/backend.war`. Ese WAR está listo para desplegar en Tomcat.

Si deseas que la build del frontend se incluya dentro del WAR (para servir el frontend desde el mismo Tomcat), copia el contenido de `frontend/dist/frontend` dentro de `backend/src/main/webapp/` antes de ejecutar `mvn package`.

---

## Frontend (Angular) - Resumen

- Consume la API `http://<localhost>:<8080>/api/tasks`.
- Usa Angular Material (componentes de UI), HttpClient, manejo de estados con observables.
- Muestra spinner mientras se realizan peticiones y utiliza SweetAlert2 para notificaciones/errores.
