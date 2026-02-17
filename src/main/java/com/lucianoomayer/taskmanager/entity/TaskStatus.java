package com.lucianoomayer.taskmanager.entity;

public enum TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE,
    CANCELED;

    public boolean isFinal() {
        return this == DONE || this == CANCELED;
    }
}
