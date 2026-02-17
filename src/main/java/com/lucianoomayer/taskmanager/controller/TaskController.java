package com.lucianoomayer.taskmanager.controller;

import com.lucianoomayer.taskmanager.dto.*;
import com.lucianoomayer.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> create(@Valid @RequestBody TaskRequestDTO request){
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createTask(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> update(@PathVariable Long id, @Valid @RequestBody TaskUpdateDTO dto){
        return ResponseEntity.ok(taskService.updateTask(id, dto));
    }

    @GetMapping
    public ResponseEntity<PageResponseDTO<TaskResponseDTO>> findAll(
            @Valid @ModelAttribute TaskFilterDTO filter,
            Pageable pageable
    ){
        return ResponseEntity.ok(taskService.getAllTasks(filter, pageable));
    }
}
