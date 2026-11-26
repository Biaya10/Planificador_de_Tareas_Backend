package com.planificador.taskplannerapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Entity //esto indica que es una entidad
@Table(name = "tasks") //esto indica que la tabla es tasks

public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  //esto indica que la llave primaria es autoincremental
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
    @Column(nullable = false, length = 100)  //esto indica que el titulo no puede estar vacio
    private String name;

    @Size(max = 500, message = "La descripción no puede superar 500 caracteres") //esto indica que la descripcion no puede superar 500 caracteres
    @Column(length = 500)
    private String description;

    @NotBlank(message = "El responsable es obligatorio") //esto indica que el responsable no puede estar vacio
    @Column(name = "assigned_to", nullable = false)
    private String assignedTo;

    @NotNull(message = "La fecha de entrega es obligatoria") //esto indica que la fecha de entrega no puede estar vacia
    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING) //esto indica que el estado es de tipo enumerado
    @Column(nullable = false)
    private TaskStatus status = TaskStatus.PENDING;

    public Task(){
        //constructor vacio(JPA necesita un constructor sin argumentos para crear instancias de la entidad)
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }
}
