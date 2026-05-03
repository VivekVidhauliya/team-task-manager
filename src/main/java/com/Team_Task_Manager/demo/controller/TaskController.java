package com.Team_Task_Manager.demo.controller;

import com.Team_Task_Manager.demo.entity.Task;
import com.Team_Task_Manager.demo.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskRepository repo;

    @PostMapping
    public Task create(@RequestBody Task task) {
        return repo.save(task);
    }

    @GetMapping
    public List<Task> getAll() {
        return repo.findAll();
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task t) {
        t.setId(id);
        return repo.save(t);
    }
}