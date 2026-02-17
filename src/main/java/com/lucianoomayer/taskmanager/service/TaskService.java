package com.lucianoomayer.taskmanager.service;

import com.lucianoomayer.taskmanager.dto.*;
import com.lucianoomayer.taskmanager.entity.Task;
import com.lucianoomayer.taskmanager.exception.TaskNotFoundException;
import com.lucianoomayer.taskmanager.repository.TaskRepository;
import com.lucianoomayer.taskmanager.specification.SortValidator;
import com.lucianoomayer.taskmanager.specification.TaskSortSpecification;
import com.lucianoomayer.taskmanager.specification.TaskSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final TaskRepository taskRepo;

    public TaskService(TaskRepository taskRepo){
        this.taskRepo = taskRepo;
    }

    public TaskResponseDTO createTask(TaskRequestDTO request){
        Task task = new Task(request.title(), request.description(), request.dueDate(), request.priority());
        return TaskResponseDTO.fromEntity(taskRepo.save(task));
    }

    public void deleteTask(Long id){
        if (!taskRepo.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        taskRepo.deleteById(id);
    }

    public TaskResponseDTO updateTask(Long id, TaskUpdateDTO dto){
        Task task = taskRepo.findById(id).orElseThrow(() -> new TaskNotFoundException(id));

        if (dto.title() != null) task.changeTitle(dto.title());
        if (dto.description() != null) task.changeDescription(dto.description());
        if (dto.dueDate() != null) task.changeDueDate(dto.dueDate());
        if (dto.status() != null) task.changeStatus(dto.status());
        if (dto.priority() != null) task.changePriority(dto.priority());

        return TaskResponseDTO.fromEntity(taskRepo.save(task));
    }

    public PageResponseDTO<TaskResponseDTO> getAllTasks(TaskFilterDTO filter, Pageable pageable){
        SortValidator.validate(pageable.getSort());

        Specification<Task> spec = TaskSpecification.fromFilter(filter)
                .and(TaskSortSpecification.applySorting(pageable));

        Pageable finalPageable = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize()
        );

        Page<TaskResponseDTO> page = taskRepo
                .findAll(spec, finalPageable)
                .map(TaskResponseDTO::fromEntity);

        return PageResponseDTO.from(page);
    }

}
