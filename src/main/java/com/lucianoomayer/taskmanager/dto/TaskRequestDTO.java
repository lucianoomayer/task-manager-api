package com.lucianoomayer.taskmanager.dto;

import com.lucianoomayer.taskmanager.entity.TaskPriority;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TaskRequestDTO(
        @Size(message = "Title must have at most 80 characters", max = 80)
        @NotBlank(message = "Task title must not be blank")
        String title,

        @Size(message = "Description must have at most 255 characters", max = 255)
        String description,

        @FutureOrPresent(message = "Due date must be today or in the future")
        LocalDate dueDate,

        @NotNull(message = "Priority must not be null")
        TaskPriority priority
) {}
