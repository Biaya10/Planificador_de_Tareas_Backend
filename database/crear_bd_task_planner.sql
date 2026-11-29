-- Base de datos del Planificador de Tareas (Sprint 4)
-- Hibernate crea la tabla sola al arrancar (spring.jpa.hibernate.ddl-auto=update).
-- Este script sirve para crearla a mano o para revisar su estructura.

CREATE DATABASE IF NOT EXISTS task_planner_db;

USE task_planner_db;

CREATE TABLE IF NOT EXISTS tasks (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    assigned_to VARCHAR(255) NOT NULL,
    due_date    DATE         NOT NULL,
    status      ENUM('PENDING', 'IN_PROGRESS', 'IN_REVIEW', 'DONE') NOT NULL,
    PRIMARY KEY (id)
);

-- Consultas útiles para verificar las pruebas
SELECT * FROM tasks;
SELECT * FROM tasks WHERE status = 'DONE';
