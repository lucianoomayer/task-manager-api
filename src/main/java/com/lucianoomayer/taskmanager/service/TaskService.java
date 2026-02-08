package com.lucianoomayer.taskmanager.service;

import com.lucianoomayer.taskmanager.dto.TaskRequestDTO;
import com.lucianoomayer.taskmanager.dto.TaskResponseDTO;
import com.lucianoomayer.taskmanager.entity.Task;
import com.lucianoomayer.taskmanager.exception.TaskNotFoundException;
import com.lucianoomayer.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TaskService {
    private final TaskRepository taskRepo;

    public TaskService(TaskRepository taskRepo){
        this.taskRepo = taskRepo;
    }

    public TaskResponseDTO addTask(TaskRequestDTO request){
        Task task = new Task(request.name());
        return TaskResponseDTO.from(taskRepo.save(task));
    }

    public void deleteTask(Long id){
        Task task = taskRepo.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        taskRepo.delete(task);
    }

    public TaskResponseDTO updateTask(Long id, TaskRequestDTO request){
        Task task = taskRepo.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        task.setName(request.name());
        return TaskResponseDTO.from(taskRepo.save(task));
    }

    public List<TaskResponseDTO> findAll(){
        return taskRepo.findAll().stream().map(TaskResponseDTO::from).toList();
    }
}
