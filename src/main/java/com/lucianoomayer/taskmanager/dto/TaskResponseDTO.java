package com.lucianoomayer.taskmanager.dto;

import com.lucianoomayer.taskmanager.entity.Task;

import java.time.LocalDate;

public record TaskResponseDTO(Long id, String name, LocalDate date) {
    public static TaskResponseDTO from(Task task) {
        return new TaskResponseDTO(
                task.getId(),
                task.getName(),
                task.getDate()
        );
    }
}
