package com.lucianoomayer.taskmanager.entity;

import com.lucianoomayer.taskmanager.exception.BusinessException;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String title;

    @Column(length = 255)
    private String description;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TaskPriority priority;

    @Column(nullable = false, name = "created_at")
    @CreationTimestamp
    private Instant createdAt;

    protected Task(){}

    public Task(String title, String description, LocalDate dueDate, TaskPriority priority){
        if(title == null || title.isBlank()) throw new BusinessException("title", "Title must not be null or blank");
        if(priority == null) { throw new BusinessException("priority", "Priority must not be null"); }

        if (dueDate != null && dueDate.isBefore(LocalDate.now())) {
            throw new BusinessException("dueDate", "Due date must be today or in the future");
        }

        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.status = TaskStatus.TODO;
        this.priority = priority;
    }

    public String getTitle(){
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDueDate(){
        return dueDate;
    }

    public TaskStatus getStatus(){ return status; }

    public TaskPriority getPriority() { return priority; }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void changeTitle(String newTitle){
        if(newTitle == null || newTitle.isBlank()) throw new BusinessException("title", "Title must not be null or blank");
        this.title = newTitle;
    }

    public void changeDescription(String newDescription) {
        this.description = newDescription;
    }

    public void changeStatus(TaskStatus newStatus) {
        if(newStatus == null) throw new BusinessException("status", "Status must not be null");
        if(this.status.isFinal()) throw new BusinessException("status", "Cannot change status of a completed or canceled task");
        this.status = newStatus;
    }

    public void changePriority(TaskPriority newPriority) {
        if(newPriority == null) { throw new BusinessException("priority", "Priority must not be null"); }
        this.priority = newPriority;
    }

    public Long getId() { return id; }

    public void changeDueDate(LocalDate newDueDate) {
        if (newDueDate != null && newDueDate.isBefore(LocalDate.now())) {
            throw new BusinessException("dueDate", "Due date must be today or in the future");
        }
        this.dueDate = newDueDate;
    }
}
