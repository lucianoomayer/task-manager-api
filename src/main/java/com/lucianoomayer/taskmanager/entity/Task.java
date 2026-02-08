package com.lucianoomayer.taskmanager.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private LocalDate date;

    protected Task(){}

    public Task(String name){
        this.name = name;
        this.date = LocalDate.now();
    }

    public String getName(){
        return name;
    }

    public LocalDate getDate(){
        return date;
    }

    public void setName(String newName){
        this.name = newName;
    }

    public Long getId() { return id; }
}
