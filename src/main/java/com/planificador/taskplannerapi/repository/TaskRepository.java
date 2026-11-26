package com.planificador.taskplannerapi.repository;

import com.planificador.taskplannerapi.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long>{
}
