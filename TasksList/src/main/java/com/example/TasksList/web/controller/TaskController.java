package com.example.TasksList.web.controller;

import com.example.TasksList.service.TaskService;
import com.example.TasksList.web.dto.TaskDto;
import com.example.TasksList.web.dto.validation.OnCreate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/tasks")
@Validated
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public String getAllTasks(Model model) {
        List<TaskDto> tasks = taskService.getAllTasks();
        model.addAttribute("tasks", tasks);
        model.addAttribute("newTask", new TaskDto());
        return "tasks";
    }

    @PostMapping
    public String createTask(@Validated(OnCreate.class) @ModelAttribute TaskDto newTask) {
        taskService.create(newTask);
        return "redirect:/tasks";
    }

    @PutMapping("/{id}/toggle")
    public String update(@PathVariable Long id) {
        taskService.update(id);
        return "redirect:/tasks";
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id) {
        taskService.delete(id);
        return "redirect:/tasks";
    }
}
