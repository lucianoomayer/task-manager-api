package com.lucianoomayer.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;

public record TaskRequestDTO(@NotBlank(message = "Task must not be blank") String name) {}
