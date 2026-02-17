package com.lucianoomayer.taskmanager.dto;

import com.lucianoomayer.taskmanager.entity.Task;
import com.lucianoomayer.taskmanager.entity.TaskPriority;
import com.lucianoomayer.taskmanager.entity.TaskStatus;

import java.time.LocalDate;
import java.time.ZoneId;

public record TaskResponseDTO(
        Long id,
        String title,
        String description,
        LocalDate dueDate,
        TaskStatus status,
        TaskPriority priority,
        LocalDate createdAt
) {
    public static TaskResponseDTO fromEntity(Task task) {
        return new TaskResponseDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getStatus(),
                task.getPriority(),
                task.getCreatedAt()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate()
        );
    }
}
