package com.lucianoomayer.taskmanager.dto;

import com.lucianoomayer.taskmanager.entity.TaskPriority;
import com.lucianoomayer.taskmanager.entity.TaskStatus;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TaskFilterDTO(
        @Size(message = "title must have at most 80 characters", max = 80)
        String title,

        LocalDate dueDate,
        TaskStatus status,
        TaskPriority priority
) {}
