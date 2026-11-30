# Planificador de Tareas - Backend

API REST del Planificador de Tareas (Sprint 4), hecha con Java 21, Spring Boot y MySQL.

- Frontend: https://github.com/Biaya10/Planificador_de_Tareas
- API publicada: https://planificador-de-tareas-backend-fde7d.containers.snapdeploy.app/api/tasks

## Endpoints

| Método | Ruta | Respuesta |
|---|---|---|
| GET | `/api/tasks` (opcional `?status=DONE`) | 200 con la lista de tareas |
| GET | `/api/tasks/{id}` | 200, o 404 si no existe |
| POST | `/api/tasks` | 201 con la tarea creada, o 400 si faltan datos |
| PUT | `/api/tasks/{id}` | 200, 400 o 404 |
| DELETE | `/api/tasks/{id}` | 204, o 404 si no existe |

## Cómo correrlo en local

1. Crear la base `task_planner_db` en MySQL (script en `database/crear_bd_task_planner.sql`).
2. Ejecutar `TaskPlannerApiApplication` en IntelliJ. Si MySQL tiene contraseña, ponerla en la variable de entorno `DB_PASSWORD`.
3. Probar `http://localhost:8080/api/tasks` o usar la colección de Postman de la carpeta `postman`.

## Variables de entorno (despliegue)

`PORT`, `DB_URL`, `DB_USER`, `DB_PASSWORD`, `CORS_ALLOWED_ORIGINS` y `SHOW_SQL`. Las contraseñas nunca se escriben en el código.
