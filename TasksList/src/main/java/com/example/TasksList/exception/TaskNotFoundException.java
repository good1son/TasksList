package com.example.TasksList.exception;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(Long id) {
        super(String.format("Задача с указанным ID: %d не найдена", id));
    }
}