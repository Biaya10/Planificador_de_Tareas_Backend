package com.planificador.taskplannerapi.service;

import com.planificador.taskplannerapi.exception.TaskNotFoundException;
import com.planificador.taskplannerapi.model.Task;
import com.planificador.taskplannerapi.model.TaskStatus;
import com.planificador.taskplannerapi.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service //esto indica que es un servicio
public class TaskService {
    private final TaskRepository taskRepository; //esto indica que es un repositorio

    // Inyección por constructor: Spring pasa el repositorio automáticamente
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    // Filtro por estado: si no llega estado, devuelve todas las tareas
    public List<Task> findAll(TaskStatus status) {
        if (status == null) {
            return taskRepository.findAll();
        }
        return taskRepository.findByStatus(status);
    }

    public Task findById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task create(Task task) {
        task.setId(null); // ignoramos cualquier id que venga del cliente
        if (task.getStatus() == null) {
            task.setStatus(TaskStatus.PENDING);
        }
        return taskRepository.save(task);
    }

    public Task update(Long id, Task data) {
        Task existing = findById(id); // lanza 404 si no existe
        existing.setName(data.getName());
        existing.setDescription(data.getDescription());
        existing.setAssignedTo(data.getAssignedTo());
        existing.setDueDate(data.getDueDate());
        if (data.getStatus() != null) {
            existing.setStatus(data.getStatus());
        }
        return taskRepository.save(existing);
    }

    public void delete(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        taskRepository.deleteById(id);
    }
}

