package com.lucianoomayer.taskmanager.dto;

import com.lucianoomayer.taskmanager.entity.TaskPriority;
import com.lucianoomayer.taskmanager.entity.TaskStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TaskUpdateDTO(
        @Size(message = "Title must have at most 80 characters", max = 80)
        String title,

        @Size(message = "Description must have at most 255 characters", max = 255)
        String description,

        @FutureOrPresent(message = "Due date must be today or in the future")
        LocalDate dueDate,

        TaskStatus status,
        TaskPriority priority
) {}
