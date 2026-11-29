package com.planificador.taskplannerapi.repository;

import com.planificador.taskplannerapi.model.Task;
import com.planificador.taskplannerapi.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long>{

    // Spring Data genera la consulta por el nombre del método:
    // SELECT * FROM tasks WHERE status = ?
    List<Task> findByStatus(TaskStatus status);
}
