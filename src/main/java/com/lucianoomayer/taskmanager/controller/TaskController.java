package com.lucianoomayer.taskmanager.controller;

import com.lucianoomayer.taskmanager.dto.TaskRequestDTO;
import com.lucianoomayer.taskmanager.dto.TaskResponseDTO;
import com.lucianoomayer.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> create(@Valid @RequestBody TaskRequestDTO request){
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.addTask(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> update(@PathVariable Long id, @Valid @RequestBody TaskRequestDTO request){
        return ResponseEntity.ok(taskService.updateTask(id, request));
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> findAll(){
        return ResponseEntity.ok(taskService.findAll());
    }
}
