package com.proyect.proyect_uno.controller;

import com.proyect.proyect_uno.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import com.proyect.proyect_uno.modelo.task;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping
    public List<task> getAllTasks() {
        return taskRepository.findAll();
    }

    @PostMapping
    public task createTask(@RequestBody task task) {
        return taskRepository.save(task);
    }

}
