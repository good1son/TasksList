package com.example.TasksList.service.impl;

import com.example.TasksList.entity.Task;
import com.example.TasksList.exception.TaskNotFoundException;
import com.example.TasksList.repository.TaskRepository;
import com.example.TasksList.service.TaskService;

import com.example.TasksList.web.dto.TaskDto;
import com.example.TasksList.web.mapper.TaskMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    @Override
    @Transactional
    public TaskDto create(TaskDto taskDto) {
        Task task = taskMapper.toEntity(taskDto);
        task.setIsCompleted(false);
        taskRepository.save(task);
        return taskMapper.toDto(task);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskDto> getAllTasks() {
        List<Task> allTasks = taskRepository.findAll(Sort.by("isCompleted").ascending()
                .and(Sort.by("deadline").ascending()));
        return taskMapper.toDto(allTasks);
    }

    @Override
    @Transactional
    public TaskDto update(Long id) {
        Task task = getTaskById(id);
        task.setIsCompleted(!task.getIsCompleted());
        taskRepository.save(task);
        return taskMapper.toDto(task);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }

    private Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

}