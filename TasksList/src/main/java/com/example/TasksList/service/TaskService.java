package com.example.TasksList.service;

import com.example.TasksList.entity.Task;
import com.example.TasksList.web.dto.TaskDto;

import java.util.List;

public interface TaskService {

    TaskDto create(TaskDto taskDto);

    List<TaskDto> getAllTasks();

    TaskDto update(Long id);

    void delete(Long id);

}